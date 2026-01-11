package com.example.new_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class addcustomers extends AppCompatActivity {

    database myDB;
    userCheck UCheck;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_addcustomers);

        myDB=new database(this);
        UCheck=new userCheck();

        EditText userInfoNametxt,userInfoAddresstxt,userInfocontacttxt,userLogintxt,userPasstxt;
        RadioButton adminchk,normalUserChk;
        Button createbtn;

        userInfoNametxt=findViewById(R.id.editTextText2);
        userInfoAddresstxt=findViewById(R.id.editTextText3);
        userInfocontacttxt=findViewById(R.id.editTextNumber);
        userLogintxt=findViewById(R.id.editTextText4);
        userPasstxt=findViewById(R.id.editTextText5);
        adminchk=findViewById(R.id.radioButton2);
        normalUserChk=findViewById(R.id.radioButton);
        createbtn=findViewById(R.id.button2);

        if(UCheck.uChk==1)
        {
            adminchk.setVisibility(View.VISIBLE);
            normalUserChk.setVisibility(View.VISIBLE);
        }
        else
        {
            adminchk.setVisibility(View.INVISIBLE);
            normalUserChk.setVisibility(View.INVISIBLE);
            UCheck.uChk=1;
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        createbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String uRole="";

                if(adminchk.isChecked()==true)
                {
                    uRole="Admin";
                }
                else if (normalUserChk.isChecked()==true)
                {
                    uRole="Normal";
                }
                Toast.makeText(addcustomers.this,userInfoNametxt.getText().toString()+userInfoAddresstxt.getText().toString()+userInfocontacttxt.getText().toString()+userLogintxt.getText().toString()+userPasstxt.getText().toString()+uRole, Toast.LENGTH_SHORT).show();

                boolean isInsert=myDB.newUserInfo(userInfoNametxt.getText().toString(),userInfoAddresstxt.getText().toString(),userInfocontacttxt.getText().toString(),userLogintxt.getText().toString(),userPasstxt.getText().toString(),uRole);

                if(isInsert)
                {
                    Toast.makeText(addcustomers.this, "New User Information Update", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(addcustomers.this, "Error in New User Add", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}