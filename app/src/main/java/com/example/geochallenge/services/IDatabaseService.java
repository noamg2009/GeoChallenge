package com.example.geochallenge.services;

/// Root interface for the database service layer.
/// Provides access to domain-specific services.
/// @see DatabaseService
/// @see IUserService
public interface IDatabaseService {

    /// Returns the user service for user-related database operations.
    /// @return the user service instance
    IUserService getUserService();
}