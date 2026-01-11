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

public class deleteCupcake extends AppCompatActivity {

    database myDB;

    Button catdel;
    EditText getcatname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete_cupcake);

        catdel=findViewById(R.id.button5);
        getcatname=findViewById(R.id.editTextText8);

        myDB = new database(this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        catdel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tblicecreamCAT = getcatname.getText().toString();
                Boolean checkeddeletecat=myDB.deletecat(tblicecreamCAT);
                if (checkeddeletecat==true){
                    Toast.makeText(deleteCupcake.this,"deleted", Toast.LENGTH_SHORT).show();

                }
                else Toast.makeText(deleteCupcake.this,"entry not Deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }
}