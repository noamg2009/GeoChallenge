package com.example.geochallenge.screens.login;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.example.geochallenge.R;
import com.example.geochallenge.core.BaseFragment;
import com.example.geochallenge.models.User;
import com.example.geochallenge.screens.home.HomeFragment;
import com.example.geochallenge.screens.register.RegisterViewModel;
import com.example.geochallenge.utils.SharedPreferencesUtil;
import com.example.geochallenge.utils.Validator;

public class LoginFragment extends BaseFragment<LoginViewModel> {
    EditText etEmail, etPassword;

    Button btnLogin;


    public static LoginFragment newInstance() {
        return new LoginFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel=getViewModel(LoginViewModel.class);

        etEmail = view.findViewById(R.id.etLoginEmail);
        etPassword = view.findViewById(R.id.etloginPassword);
        btnLogin = view.findViewById(R.id.btnLoginSubmit);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginUser();

            }
        });

        viewModel.getLoginSuccess().observe(getViewLifecycleOwner(), new Observer<User>() {
            @Override
            public void onChanged(User user) {
                SharedPreferencesUtil.saveUser(requireContext(), user);
                navigationHost.navigateTo(HomeFragment.newInstance(), false);
            }
        });
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    private void loginUser() {
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();
        if (!checkInput(email, password)) {
            Log.w(TAG, "Login input invalid");
            return;
        }
        Log.d(TAG, "Logging in");
        viewModel.loginUser(email, password);
    }

    /**
     * Validates the email and password input fields.
     *
     * @param email    The email string to validate.
     * @param password The password string to validate.
     * @return true if both email and password are valid, false otherwise.
     */
    private boolean checkInput(String email, String password) {
        if (!Validator.isEmailValid(email)) {
            etEmail.setError("Invalid email address");
            etEmail.requestFocus();
            return false;
        }
        if (!Validator.isPasswordValid(password)) {
            etPassword.setError("Password must be at least 6 characters long");
            etPassword.requestFocus();
            return false;
        }
        return true;
    }
}