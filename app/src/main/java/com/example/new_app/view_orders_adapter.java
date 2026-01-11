package com.example.new_app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class view_orders_adapter extends ArrayAdapter<String[]> {

    private int resourceLayout;
    private Context mContext;
    private database database;

    public view_orders_adapter(Context context, int resource, ArrayList<String[]> items) {
        super(context, resource, items);
        this.resourceLayout = resource;
        this.mContext = context;
        database = new database(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v =  LayoutInflater.from(mContext).inflate(resourceLayout, null);
        if (getItem(position)[4].equals("Completed")) {
            ((TextView) v.findViewById(R.id.mark_as_complete)).setEnabled(false);
        }
        String[] strings = database.getUserInfo(getItem(position)[1]);
        ((TextView) v.findViewById(R.id.name)).setText(getItem(position)[3]);
        ((TextView) v.findViewById(R.id.customer_name)).setText("Customer Name : " + strings[0]);
        ((TextView) v.findViewById(R.id.customer_phone_number)).setText("Customer Phone Number : " + strings[1]);
        ((TextView) v.findViewById(R.id.customer_address)).setText("Customer Address : " + strings[2]);
        v.findViewById(R.id.mark_as_complete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                database.setOrderComplete(getItem(position)[0]);
                ((TextView) v.findViewById(R.id.mark_as_complete)).setEnabled(false);
            }
        });
        return v;
    }

}