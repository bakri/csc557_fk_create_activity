package com.example.retrieve_create_demo;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private ListView listPost;

    @Override
    protected void onResume() {
        super.onResume();

        // prepare retrofit object with base URL
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://aptitude.my/testing/api/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        // create object of service class
        PrivateMessageService pms = retrofit.create(PrivateMessageService.class);
        UserService userService = retrofit.create(UserService.class);


    }

    private void displayDialog(String message) {
        new AlertDialog.Builder(this)
                .setTitle("Notification")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> {
                    // Code to execute when user clicks OK
                    dialog.dismiss();
                })
                .setCancelable(false) // Prevents closing when clicking outside
                .show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
}