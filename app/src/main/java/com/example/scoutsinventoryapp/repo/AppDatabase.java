package com.example.scoutsinventoryapp.repo;

import android.content.Context;

import com.example.scoutsinventoryapp.model.Item;
import com.example.scoutsinventoryapp.model.User;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.Executors;

@Database(entities = {User.class, Item.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;
    public abstract ItemDao itemDao();
    public abstract UserDao userDao();

    /** Get the singleton instance of the database.
     *
     * @param context The application context.
     * @return The singleton instance of the database.
     */
    public static AppDatabase getInstance(Context context) {
        // If the database instance already exists, return it.
        if (INSTANCE == null) {
            // If the database instance doesn't exist, create it.
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    // Create the database instance.
                    String DATABASE_NAME = "scouts_inventory_db";
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                                    DATABASE_NAME
                    )
                    .addCallback(new Callback() { // Add a callback to seed the database
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            // Seed the database with initial data on creation
                            Executors.newSingleThreadExecutor().execute(() -> {
                                seedInitialData(getInstance(context));
                            });
                        }
                    })
                    .build();
                }
            }
        }
        return INSTANCE;
    }

    /** Seed the database with initial data.
     *
     * @param database The database to seed.
     */
    private static void seedInitialData(AppDatabase database) {
        ItemDao itemDao = database.itemDao();

        // Seed demo Inventory Items per SPD

        itemDao.insertItem(new Item(
                "SKU-1001",
                "Heavy Duty Drill",
                "Professional grade cordless hammer drill",
                "Hardware",
                15,
                5,
                89.99
        ));

        itemDao.insertItem(new Item(
                "SKU-1002",
                "Safety Goggles",
                "Anti-fog protective eyewear with UV protection",
                "Hardware",
                50,
                10,
                12.50
        ));

        itemDao.insertItem(new Item(
                "SKU-2001",
                "Printer Paper Case",
                "Case of 10 reams 20lb white copy paper",
                "Office Supplies",
                0,
                5,
                35.00
        ));
    }
}
