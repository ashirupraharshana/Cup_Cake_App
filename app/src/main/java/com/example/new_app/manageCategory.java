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

public class manageCategory extends AppCompatActivity {
    ImageButton addcategory,deletecategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_category);


        deletecategory=findViewById(R.id.imageButton9);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        deletecategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(manageCategory.this, DeleteCategory.class);
                startActivity(tonewIceCategory);
            }
        });



    }

    public void edit(View view) {
        final EditText editText = new EditText(this);
        new AlertDialog.Builder(this)
                .setMessage("Enter the Cupcake Name that You Want To Edit")
                .setView(editText)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        startActivity(new Intent(manageCategory.this, editcupcake.class).putExtra("name", editText.getText().toString()));
                    }
                })
                .setNegativeButton("Cancel",null)
                .show();
    }
}