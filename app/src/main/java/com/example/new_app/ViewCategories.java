package com.example.new_app;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ViewCategories extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_categories);

        ListView listView = findViewById(R.id.listView);
        database db = new database(this);
        categories_adapter customAdapter = new categories_adapter(this, R.layout.category, db.getCatagory());
        listView.setAdapter(customAdapter);
    }

}