package com.example.geochallenge.services;

import com.example.geochallenge.services.impl.firestore.UserFirestoreServiceImpl;

/// Singleton implementation of {@link IDatabaseService} backed by Cloud Firestore.
/// @see IDatabaseService
public class DatabaseService implements IDatabaseService {

    private static DatabaseService instance;

    private final IUserService userService;

    /// Creates a new DatabaseService using the Cloud Firestore implementations.
    public DatabaseService() {
        this.userService = new UserFirestoreServiceImpl();
    }

    /// Returns the shared singleton instance of the database service.
    /// @return the shared {@link DatabaseService} instance
    public static synchronized DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    @Override
    public IUserService getUserService() { return userService; }

}