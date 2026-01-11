package com.example.new_app;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class categories_adapter extends ArrayAdapter<String> {

    private int resourceLayout;
    private Context mContext;

    public categories_adapter(Context context, int resource, ArrayList<String> items) {
        super(context, resource, items);
        this.resourceLayout = resource;
        this.mContext = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v =  LayoutInflater.from(mContext).inflate(resourceLayout, null);
        String name = getItem(position);
        ((TextView) v.findViewById(R.id.name)).setText(name);
        v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mContext.startActivity(new Intent(mContext, ViewCupcakes.class).putExtra("category", name));
            }
        });
        return v;
    }

}