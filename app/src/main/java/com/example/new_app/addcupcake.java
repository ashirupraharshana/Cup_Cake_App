package com.example.new_app;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class addcupcake extends AppCompatActivity {

    // Database instance
    database myDB;
    // UI elements
    EditText cupIDtxt, nametxt, flavourtxt, categorytxt, qtytxt, pricetxt;
    Button addnewcupcakebtn;
    Spinner iceIDspn;
    Bitmap bImg;
    private ImageView select;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_addcupcake);

        // Initialize UI elements
        cupIDtxt = findViewById(R.id.editTextNumber2);
        nametxt = findViewById(R.id.editTextText6);
        flavourtxt = findViewById(R.id.editTextText7);
        qtytxt = findViewById(R.id.editTextText9);
        pricetxt = findViewById(R.id.editTextNumber3);
        addnewcupcakebtn = findViewById(R.id.button3);
        iceIDspn = findViewById(R.id.spnIceCAT);
        select = findViewById(R.id.imageView8);

        // Database initialization
        myDB = new database(this);

        // Populate Spinner
        ArrayList<String> allIDs = myDB.getCatagory();
        ArrayAdapter<String> IDApaptor = new ArrayAdapter<>(this, com.google.android.material.R.layout.support_simple_spinner_dropdown_item, allIDs);
        iceIDspn.setAdapter(IDApaptor);

        // Adjust layout insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set button click listener
        addnewcupcakebtn.setOnClickListener(view -> {
            boolean isIcecreamInsert = myDB.addnewIcecream(
                    cupIDtxt.getText().toString(),
                    nametxt.getText().toString(),
                    flavourtxt.getText().toString(),
                    iceIDspn.getSelectedItem().toString(), // Fixed: getSelectedItem() instead of getText()
                    qtytxt.getText().toString(),
                    pricetxt.getText().toString(),
                    bImg
            );

            if (isIcecreamInsert) {
                Toast.makeText(this, "New Cupcake Update", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error in New Cupcake Add", Toast.LENGTH_SHORT).show();
            }
        });

        select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent photoPickerIntent=new Intent(Intent.ACTION_PICK);
                photoPickerIntent.setType("image/*");
                startActivityForResult(photoPickerIntent,2);
            }
        });

    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 2:
                if (resultCode == RESULT_OK) {
                    Uri choosenImage = data.getData();
                    if (choosenImage != null) {
                        bImg = decodeUri(choosenImage, 400);
                        select.setImageBitmap(bImg);
                    }
                }
        }
    }


    protected Bitmap decodeUri(Uri selectedImage, int REQUIRED_SIZE) {
        try {
            // Decode image size
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(getContentResolver().openInputStream(selectedImage), null, o);
            // The new size we want to scale to
            // final int REQUIRED_SIZE =  size;
            // Find the correct scale value. It should be the power of 2.
            int width_tmp = o.outWidth, height_tmp = o.outHeight;
            int scale = 1;
            while (true) {
                if (width_tmp / 2 < REQUIRED_SIZE
                        || height_tmp / 2 < REQUIRED_SIZE) {
                    break;
                }
                width_tmp /= 2;
                height_tmp /= 2;
                scale *= 2;
            }
            // Decode with inSampleSize
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = scale;
            return BitmapFactory.decodeStream(getContentResolver().openInputStream(selectedImage), null, o2);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
