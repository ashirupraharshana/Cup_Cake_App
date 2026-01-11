package com.example.new_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class admin extends AppCompatActivity {

    ImageButton newUserbtn;
    ImageButton newcupcakebtn;
    ImageButton createcat;
    ImageButton vieworder;
    ImageButton managecup;
    ImageButton managecat;

    ImageButton manageuser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);

        newUserbtn=findViewById(R.id.imageButton);
        newcupcakebtn=findViewById(R.id.imageButton2);
        createcat=findViewById(R.id.imageButton3);
        managecup=findViewById(R.id.imageButton4);
        managecat=findViewById(R.id.imageButton6);
        manageuser=findViewById(R.id.imageButton12);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        newUserbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewUser=new Intent(admin.this,addcustomers.class);
                startActivity(tonewUser);
            }
        });

        newcupcakebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIcecream=new Intent(admin.this,addcupcake.class);
                startActivity(tonewIcecream);
            }
        });

        createcat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(admin.this, addcategory.class);
                startActivity(tonewIceCategory);
            }
        });

        managecup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(admin.this, manageCategory.class);
                startActivity(tonewIceCategory);
            }
        });

        managecat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(admin.this, ManageCupcake.class);
                startActivity(tonewIceCategory);
            }
        });

        manageuser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIceCategory=new Intent(admin.this, ManageUser.class);
                startActivity(tonewIceCategory);
            }
        });





    }

    public void viewOrders(View view) {
        startActivity(new Intent(this, ViewOrders.class));
    }
}