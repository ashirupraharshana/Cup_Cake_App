package com.example.new_app;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ViewCupcakes extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_cupcakes);

        ListView listView = findViewById(R.id.listView);
        database db = new database(this);
        cupcakes_adapter customAdapter = new cupcakes_adapter(this, R.layout.cupcake, db.getCupcakes(getIntent().getStringExtra("category")));
        listView.setAdapter(customAdapter);
    }

}