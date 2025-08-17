package com.example.lab03;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static void main(String[] args) {

        //User
        User User1 = new User();

        //User1
        User1.userName = "Cheninwza007x";
        User1.gender = "Male";
        User1.age = 18 ;
        User1.email = "Thanapol123@gmail.com";
        User1.passcode = "Thanap0l";
        User1.showPasscode();
        User1.showProfile();

        //Note
        Note note1 = new Note();

        //note1
        note1.title = "Photo diary";
        note1.context = "none";
        note1.dateCreated = "29/08/2005";

        note1.getSummary();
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