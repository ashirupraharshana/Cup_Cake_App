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

public class Remove_userInformation extends AppCompatActivity {

    Button deleteuserinfo;

    EditText getuserinfoname;

    database myDB;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_remove_user_information);

        deleteuserinfo=findViewById(R.id.button6);
        getuserinfoname=findViewById(R.id.editTextText10);

        myDB = new database(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        deleteuserinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tblinfoUsername = getuserinfoname.getText().toString();
                Boolean checkdeleteinfo=myDB.deleteinfo(tblinfoUsername);
                if (checkdeleteinfo==true){
                    Toast.makeText(Remove_userInformation.this,"deleted", Toast.LENGTH_SHORT).show();

                }
                else Toast.makeText(Remove_userInformation.this,"entry not Deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }
}