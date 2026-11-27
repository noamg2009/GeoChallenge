package com.example.geochallenge.screens.landing;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.geochallenge.R;
import com.example.geochallenge.core.BaseFragment;
import com.example.geochallenge.screens.login.LoginFragment;
import com.example.geochallenge.screens.register.RegisterFragment;
import com.example.geochallenge.screens.splash.SplashViewModel;

public class LandingFragment extends BaseFragment<LandingViewModel> {


    Button btnToLogin, btnToRegister;
    public static LandingFragment newInstance() {
        return new LandingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel=getViewModel(LandingViewModel.class);

        btnToLogin = view.findViewById(R.id.btn_landingto_login);
        btnToRegister = view.findViewById(R.id.btn_landingto_register);

        btnToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(LoginFragment.newInstance(),true);
            }
        });

        btnToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(RegisterFragment.newInstance(),true);
            }
        });
    }


    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    @Override
    protected boolean shouldShowBackButton() {
        return false;
    }

}