package com.example.new_app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class DeleteCategory extends AppCompatActivity {





    database myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete_category);


        EditText IceupIDtxt,falvourtxt,IceupCattxt,iceupqtytxt;
        Button Icedelbtn,IceUpbtn;


        falvourtxt=findViewById(R.id.txtIceupfalvour);





        Icedelbtn=findViewById(R.id.btnIceDelete);


        myDB = new database(this);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Icedelbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tblCupcakeName = falvourtxt.getText().toString();
                Boolean checkeddeletedata=myDB.deletedata(tblCupcakeName);
                if (checkeddeletedata==true){
                    Toast.makeText(DeleteCategory.this,"deleted", Toast.LENGTH_SHORT).show();

                }
                else Toast.makeText(DeleteCategory.this,"entry not Deleted", Toast.LENGTH_SHORT).show();
            }
        });


    }

}
