package com.example.new_app;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ManageCupcake extends AppCompatActivity {

    ImageButton delcat;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_cupcake);

        delcat=findViewById(R.id.imageButton11);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        delcat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(ManageCupcake.this, deleteCupcake.class);
                startActivity(tonewIceCategory);
            }
        });
    }

    public void edit(View view) {
        final EditText editText = new EditText(this);
        new AlertDialog.Builder(this)
                .setMessage("Enter the Category Name that You Want To Edit")
                .setView(editText)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        startActivity(new Intent(ManageCupcake.this, editcategory.class).putExtra("name", editText.getText().toString()));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}