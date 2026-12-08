package com.example.firebasedemony;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {



    TextView messageTV;
    Button sendBTN, retrieveBTN;

    FirebaseDatabase database;
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        messageTV = (TextView) findViewById(R.id.messageTV);
        sendBTN = (Button) findViewById(R.id.sendBTN);
        retrieveBTN = (Button) findViewById(R.id.retrieveBTN);




        sendBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Write a message to the database
                database = FirebaseDatabase.getInstance();
                myRef = database.getReference("message");

                myRef.setValue("Hello, World!");



            }
        });














    }
}