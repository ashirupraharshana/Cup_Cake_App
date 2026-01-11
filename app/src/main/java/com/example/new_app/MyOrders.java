package com.example.new_app;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

public class MyOrders extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        ListView listView = findViewById(R.id.listView);
        database db = new database(this);
        my_orders_adapter customAdapter = new my_orders_adapter(this, R.layout.my_order, db.getOrders(userCheck.username));
        listView.setAdapter(customAdapter);
    }
}