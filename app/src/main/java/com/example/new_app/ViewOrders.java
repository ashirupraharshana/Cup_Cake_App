package com.example.new_app;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

public class ViewOrders extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_orders);


        ListView listView = findViewById(R.id.listView);
        database db = new database(this);
        view_orders_adapter customAdapter = new view_orders_adapter(this, R.layout.view_order, db.getOrders(null));
        listView.setAdapter(customAdapter);
    }
}