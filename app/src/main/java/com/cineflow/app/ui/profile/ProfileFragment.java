package com.cineflow.app.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.cineflow.app.R;
import com.cineflow.app.databinding.FragmentProfileBinding;
import com.cineflow.app.utils.SessionManager;

public class ProfileFragment extends Fragment {
    
    private FragmentProfileBinding binding;
    private SessionManager sessionManager;
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        
        sessionManager = new SessionManager(requireContext());
        
        if (sessionManager.isLoggedIn()) {
            showProfile();
        } else {
            showAuth();
        }
        
        return binding.getRoot();
    }
    
    private void showProfile() {
    }
    
    private void showAuth() {
    }
}