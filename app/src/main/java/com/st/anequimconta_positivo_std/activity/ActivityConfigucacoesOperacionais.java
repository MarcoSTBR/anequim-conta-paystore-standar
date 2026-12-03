package com.st.anequimconta_positivo_std.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.st.anequimconta_positivo_std.adapter.AdapterOperacional;
import com.st.anequimconta_positivo_std.databinding.ActivityConfigucacoesOperacionaisBinding;

public class ActivityConfigucacoesOperacionais extends AppCompatActivity {

    private ActivityConfigucacoesOperacionaisBinding binding ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityConfigucacoesOperacionaisBinding.inflate(getLayoutInflater()) ;
        setContentView(binding.getRoot());
    }

    @Override
    protected void onResume() {
        super.onResume();
        setParamentros() ;
    }

    private void setParamentros() {
        binding.gradeOperacionais.setAdapter(new AdapterOperacional(this));
    }


}