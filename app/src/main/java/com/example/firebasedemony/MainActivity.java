package com.example.firebasedemony;

import static android.content.ContentValues.TAG;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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

                if (userInput.isEmpty()) {
                    nameET.setError("This field cannot be empty");
                    Toast.makeText(MainActivity.this, "This field cannot be empty", Toast.LENGTH_SHORT).show();
                } else {

                    myRef.setValue(userInput)
                            .addOnSuccessListener(aVoid -> {
                                Toast.makeText(MainActivity.this, "Sent to Firebase!", Toast.LENGTH_SHORT).show();
                                nameET.setText("");
                            })
                            .addOnFailureListener(e -> {
                                Toast.makeText(MainActivity.this, "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            });
                }
            }
        });

        // Read from the database
        retrieveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myRef.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        String value = dataSnapshot.getValue(String.class);
                        Log.d(TAG, "Value is: " + value);


                        if (value != null) {
                            messageTV.setText(value);
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Log.w(TAG, "Failed to read value.", error.toException());
                    }
                });
            }
        });
    }
}
