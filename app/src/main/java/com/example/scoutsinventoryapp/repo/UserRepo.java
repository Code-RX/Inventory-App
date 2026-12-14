package com.example.scoutsinventoryapp.repo;

import android.content.Context;

import com.example.scoutsinventoryapp.repo.AppDatabase;
import com.example.scoutsinventoryapp.repo.UserDao;
import com.example.scoutsinventoryapp.model.User;
import com.example.scoutsinventoryapp.utils.PasswordUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepo {
    private final UserDao userDao;
    private final ExecutorService executor;

    public interface AuthCallback {
        void onSuccess(User user);
        void onError(String message);
    }

    public interface RegisterCallback {
        void onSuccess(User user);
        void onError(String message);
    }

    public UserRepo(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        userDao = db.userDao();
        executor = Executors.newSingleThreadExecutor();
    }

    /**
     * Authenticate a user with the given username and password.
     * @param username The username of the user.
     * @param password The password of the user.
     * @param callback The callback to notify when the authentication is complete.
     */
    public void authenticate(String username, String password, AuthCallback callback) {
        // Set up the executor to run the database operation on a background thread
        executor.execute(() -> {
            String hash = PasswordUtil.hashPassword(password);
            User user = userDao.authenticate(username, hash);
            if (user != null) {
                callback.onSuccess(user);
            } else {
                callback.onError("Invalid username or password.");
            }
        });
    }

    /**
     * Register a new user account.
     * @param user The user object to register.
     * @param userPassword The password of the user.
     * @param callback The callback to notify when the registration is complete.
     */
    public void register(User user, String userPassword, RegisterCallback callback) {
        executor.execute(() -> {
            // Check if the username already exists
            User existing = userDao.getByUsername(user.getUsername());
            if (existing != null) {
                callback.onError("Username already exists.");
                return;
            }
            // If the username doesn't exist, hash the password and insert the user
            user.setPasswordHash(PasswordUtil.hashPassword(userPassword));
            long id = userDao.insertUser(user);
            if (id > 0) {
                // Set the ID of the inserted user
                user.setId((int) id);
                callback.onSuccess(user);
            } else {
                callback.onError("Failed to register user account.");
            }
        });
    }
}
