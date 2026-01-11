package com.example.new_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RemoveUserLoginDetails extends AppCompatActivity {

    Button deletebtn;
    EditText getuserloginNmae;

    database myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_remove_user_login_details);

        deletebtn=findViewById(R.id.button7);
        getuserloginNmae=findViewById(R.id.editTextText12);

        myDB = new database(this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        deletebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tblUsername = getuserloginNmae.getText().toString();
                Boolean checkdeleteUserLogIninfo=myDB.deleteUserLogIninfo(tblUsername);
                if (checkdeleteUserLogIninfo==true){
                    Toast.makeText(RemoveUserLoginDetails.this,"deleted", Toast.LENGTH_SHORT).show();

                }
                else Toast.makeText(RemoveUserLoginDetails.this,"entry not Deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }
}