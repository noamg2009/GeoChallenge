package com.example.geochallenge.screens.login;

import androidx.lifecycle.ViewModel;

import com.example.geochallenge.core.BaseViewModel;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.geochallenge.core.BaseViewModel;
import com.example.geochallenge.models.User;
import com.example.geochallenge.services.ICrudService.DatabaseCallback;

/**
 * ViewModel for handling user login.
 */
public class LoginViewModel extends BaseViewModel {
    private final MutableLiveData<User> _loginSuccess = new MutableLiveData<>();

    /**
     * Gets the LiveData for successful login events.
     *
     * @return the LiveData containing the logged-in user
     */
    public LiveData<User> getLoginSuccess() {
        return _loginSuccess;
    }

    /**
     * Attempts to log in a user with the provided email and password.
     *
     * @param email    the user's email address
     * @param password the user's password
     */
    public void loginUser(String email, String password) {
        databaseService.getUserService().getUserByEmailAndPassword(email, password, new DatabaseCallback<User>() {
            @Override
            public void onCompleted(@Nullable User user) {
                if (user == null) {
                    postError("Invalid email or password");
                    return;
                }
                _loginSuccess.postValue(user);
            }

            @Override
            public void onFailed(Exception e) {
                postError("Invalid email or password");
            }
        });
    }
}