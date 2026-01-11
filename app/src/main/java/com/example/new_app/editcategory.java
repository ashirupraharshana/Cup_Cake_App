package com.example.new_app;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class editcategory extends AppCompatActivity {

    database myDB;
    EditText categoryNametxt;
    Button addCategorybtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editcategory);

        myDB=new database(this);

        categoryNametxt=findViewById(R.id.editTextText11);
        addCategorybtn=findViewById(R.id.button4);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addCategorybtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean edit=myDB.editCategory(getIntent().getStringExtra("name"),categoryNametxt.getText().toString());

                if (edit) {
                    Toast.makeText(editcategory.this, "Edited", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(editcategory.this, "Not found", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}