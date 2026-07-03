package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();

        note1.title = "Lab3";
        note1.content = "Class";
        note1.createdData = "03/07/2569";
        note1.getSummary();

        note2.title = "Math";
        note2.content = "class2";
        note2.createdData = "07/05/2565";

        user1.userName = "Pan";
        user1.password = "1234";
        user1.email = "Pan@Psru";
        user1.loginAccount();
    }
}