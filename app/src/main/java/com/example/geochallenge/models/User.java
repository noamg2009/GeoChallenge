package com.example.geochallenge.models;

import java.io.Serializable;

/// A user of the app.
/// Stored in the database; the logged-in user is also saved on the device.
/// Two users are equal if they have the same ID.
public class User implements Serializable, Identifiable {

    /// unique ID of the user
    private String id;

    /// email, used to log in
    private String email;

    /// password, used to log in (stored as plain text)
    private String password;

    ///  username
    private String username;


    /// true if the user can see the Admin screens
    private boolean isAdmin;

    /// profile picture as a WebP base64 string, or null if the user has none
    private String imageBase64;

    /// Empty constructor, required by Firebase to convert documents to objects.
    public User(String uid, String email, String password, boolean b) {
    }

    /// Creates a user without a profile picture.
    /// @param id        unique ID of the user
    /// @param email     email, used to log in
    /// @param password  password, used to log in
    /// @param username  username
    /// @param isAdmin   true if the user is an admin
    public User(String id, String email, String password, String username, boolean isAdmin) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.username = username;
        this.isAdmin = isAdmin;
    }

    /// @return unique ID of the user
    public String getId() {
        return id;
    }

    /// @param id unique ID of the user
    public void setId(String id) {
        this.id = id;
    }

    /// @return email, used to log in
    public String getEmail() {
        return email;
    }

    /// @param email email, used to log in
    public void setEmail(String email) {
        this.email = email;
    }

    /// @return password, used to log in
    public String getPassword() {
        return password;
    }

    /// @param password password, used to log in
    public void setPassword(String password) {
        this.password = password;
    }

    /// @return username
    public String getFirstName() {
        return username;
    }

    /// @return true if the user is an admin
    public boolean isAdmin() {
        return isAdmin;
    }

    /// @param admin true to make the user an admin
    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    /// @return profile picture as a WebP base64 string, or null if the user has none
    public String getImageBase64() {
        return imageBase64;
    }

    /// @param imageBase64 profile picture as a WebP base64 string, or null for none
    public void setImageBase64(String imageBase64) {
        this.imageBase64 = imageBase64;
    }

    /// @return the user's fields, without the picture (too long to log)
    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", username='" + username + '\'' +
                ", isAdmin=" + isAdmin +
                '}';
    }

    /// Two users are equal if they have the same ID.
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;

        User user = (User) object;
        return id.equals(user.id);
    }

    /// @return hash of the ID, matching {@link #equals(Object)}
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}