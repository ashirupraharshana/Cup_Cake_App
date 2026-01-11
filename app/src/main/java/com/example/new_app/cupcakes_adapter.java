package com.example.new_app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class cupcakes_adapter extends ArrayAdapter<Object[]> {

    private int resourceLayout;
    private Context mContext;

    public cupcakes_adapter(Context context, int resource, ArrayList<Object[]> items) {
        super(context, resource, items);
        this.resourceLayout = resource;
        this.mContext = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v =  LayoutInflater.from(mContext).inflate(resourceLayout, null);
        ((TextView) v.findViewById(R.id.name)).setText((String) getItem(position)[1]);
        ((TextView) v.findViewById(R.id.flavor)).setText("Flavor : " + getItem(position)[2]);
        ((TextView) v.findViewById(R.id.price)).setText("Rs." + getItem(position)[3]);

        byte[] image = (byte[]) getItem(position)[4];
        if (image != null  && image.length > 0) {
            Bitmap bmp= BitmapFactory.decodeByteArray(image, 0 , image.length);
            ((ImageView) v.findViewById(R.id.image)).setImageBitmap(bmp);
        }

        v.findViewById(R.id.order).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new database(mContext).addnewOrder(userCheck.username, (String) getItem(position)[0], (String) getItem(position)[1]);
                Toast.makeText(mContext, "Order Placed", Toast.LENGTH_SHORT).show();
            }
        });
        return v;
    }

}