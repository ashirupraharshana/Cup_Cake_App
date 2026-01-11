package com.example.new_app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class my_orders_adapter extends ArrayAdapter<String[]> {

    private int resourceLayout;
    private Context mContext;

    public my_orders_adapter(Context context, int resource, ArrayList<String[]> items) {
        super(context, resource, items);
        this.resourceLayout = resource;
        this.mContext = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v =  LayoutInflater.from(mContext).inflate(resourceLayout, null);
        ((TextView) v.findViewById(R.id.name)).setText(getItem(position)[3]);
        ((TextView) v.findViewById(R.id.status)).setText(getItem(position)[4]);
        return v;
    }

}