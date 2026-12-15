package com.example.firebasedemony;

import static android.content.ContentValues.TAG;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {
    TextView messageTV;
    Button sendBTN, retrieveBTN;
    EditText nameET;
    FirebaseDatabase database;
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        messageTV = findViewById(R.id.messageTV);
        sendBTN = findViewById(R.id.sendBTN);
        retrieveBTN = findViewById(R.id.retrieveBTN);
        nameET = findViewById(R.id.nameET);

        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("message");

        sendBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userInput = nameET.getText().toString().trim();
                myRef.setValue(userInput);
            }
        });

        retrieveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Use addListenerForSingleValueEvent for a one-time read on button click
                myRef.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        // This method is called once with the initial value and again
                        // whenever data at this location is updated.
                        String value = dataSnapshot.getValue(String.class);

                        if (value != null) {
                            messageTV.setText(value);
                        }

                        Log.d(TAG, "Value is: " + value);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.w(TAG, "Failed to read value.", error.toException());
                        // Failed to read value
                        Toast.makeText(MainActivity.this, "Failed to load data", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}
