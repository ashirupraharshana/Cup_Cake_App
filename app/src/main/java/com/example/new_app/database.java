package com.example.new_app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.util.Log;

import androidx.annotation.Nullable;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Objects;

public class database extends SQLiteOpenHelper {
    public static final String DBName = "cupcake";
    public static final String tblUser = "cupcakeUser";
    public static final String tblUserInfo = "iceKoolUserInfo";
    public static final String tblIcecreamInfo = "cupcakeInfo";
    public static final String tblCupcakeCAT = "icecreamCAT";
    public static final String tblOrders = "orders";

    //userlogin TBL
    public static final String tblUsername = "UserName";
    public static final String tblUserpassword = "password";
    public static final String tblUserRole = "UserRole";

    //userInfo TBL
    public static final String tblinfoUsername = "UserinfoName";
    public static final String tblinfoUseraddress = "userAddress";
    public static final String tblinfoUserContact = "Contactnumber";

    //Icecream TBL
    public static final String tblCupcakeID = "CupcakeID";
    public static final String tblCupcakeName = "CupcakeName";
    public static final String tblCupcakeFlavour = "CupcakeFlavour";
    public static final String tblCupcakeCategory = "Cupcakecategory";
    public static final String tblCupcakeqty = "Cupcakeqty";
    public static final String tblCupcakeprice = "Cupcakeprice";
    public static final String tblCupcakeimage = "Cupcakeimage";

    public static final String tblicecreamCATID = "icecreamCATID";
    public static final String tblicecreamCAT = "icecreamCategory";


    public database(@Nullable Context context) {
        super(context, DBName, null, 5);
    }

    @Override
    public void onCreate(SQLiteDatabase sqlDB) {
        sqlDB.execSQL("CREATE TABLE " + tblUser + "(" + tblUsername + " TEXT PRIMARY KEY," + tblUserpassword + " TEXT," + tblUserRole + " TEXT)");

        sqlDB.execSQL("CREATE TABLE " + tblUserInfo + "(" + tblUsername + " TEXT PRIMARY KEY," + tblinfoUsername + " TEXT," + tblinfoUseraddress + " TEXT," + tblinfoUserContact + " TEXT)");

        sqlDB.execSQL("CREATE TABLE " + tblIcecreamInfo + "(" + tblCupcakeID + " TEXT PRIMARY KEY," + tblCupcakeName + " TEXT," + tblCupcakeFlavour + " TEXT," + tblCupcakeCategory + " TEXT," + tblCupcakeqty + " TEXT," + tblCupcakeprice + " Text," + tblCupcakeimage + " BLOB)");

        sqlDB.execSQL("CREATE TABLE " + tblCupcakeCAT + "(" + tblicecreamCATID + " TEXT PRIMARY KEY," + tblicecreamCAT + " TEXT)");

        sqlDB.execSQL("CREATE TABLE " + tblOrders + "(" + "_id" + " INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," + "username TEXT, itemId TEXT, itemName TEXT, status TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblUser);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblUserInfo);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblIcecreamInfo);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblCupcakeCAT);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblOrders);
        onCreate(sqLiteDatabase);
    }

    public boolean addnewOrder(String username, String itemId, String itemName) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues tblicecreamAdd = new ContentValues();
        tblicecreamAdd.put("username", username);
        tblicecreamAdd.put("itemId", itemId);
        tblicecreamAdd.put("itemName", itemName);
        tblicecreamAdd.put("status", "Processing");

        long cupcakeConfirm = db.insert(tblOrders, null, tblicecreamAdd);

        if (cupcakeConfirm == -1) {
            return false;
        } else {
            return true;
        }

    }

    public ArrayList<String[]> getOrders(String username)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ArrayList<String[]> list=new ArrayList<String[]>();

        Cursor orders=db.rawQuery("SELECT * FROM orders",null);

        if(orders.getCount()>0)
        {
            while(orders.moveToNext())
            {
                String u = orders.getString(1);
                if (username != null && !u.equals(username)) {
                    continue;
                }
                list.add(new String[] {String.valueOf(orders.getInt(0)), u, orders.getString(2), orders.getString(3), orders.getString(4)});
            }
        }
        return list;
    }

    public void setOrderComplete(String orderId)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues contVal=new ContentValues();
        contVal.put("status", "Completed");
        db.update("orders",contVal,"_id=?",new String[]{orderId});
    }

    public boolean newUserInfo(String username, String userAddress, String userContact, String userLoginName, String userPassword, String urole)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues tbluserData = new ContentValues();
        ContentValues tbluserInfoData = new ContentValues();

        //userInfo
        tbluserInfoData.put(tblUsername, userLoginName);
        tbluserInfoData.put(tblinfoUsername, username);
        tbluserInfoData.put(tblinfoUseraddress, userAddress);
        tbluserInfoData.put(tblinfoUserContact, userContact);

        long userConfirm = db.insert(tblUserInfo, null, tbluserInfoData);

        if (userConfirm == -1)
        {
            return false;
        }
        else
        {
            //userlogin
            tbluserData.put(tblUsername, userLoginName);
            tbluserData.put(tblUserpassword, userPassword);
            tbluserData.put(tblUserRole, urole);
            long loginConfirm = db.insert(tblUser, null, tbluserData);
            db.close(); // Close the database connection
            return true;
        }
    }

    public String[] getUserInfo(String username)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        String[] strings = null;

        Cursor users=db.rawQuery("SELECT * FROM iceKoolUserInfo",null);

        if(users.getCount()>0)
        {
            while(users.moveToNext())
            {
                String u = users.getString(0);
                if (!u.equals(username)) {
                    continue;
                }
                strings = new String[] {users.getString(1), users.getString(3), users.getString(2)};
            }
        }
        return strings;
    }


    public Cursor userCheckForLogin(String Lemail, String Lpassword)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        Cursor loginSerach=db.rawQuery("SELECT * FROM "+tblUser+" WHERE "+tblUsername+"='"+Lemail.toLowerCase()+"' AND "+tblUserpassword+"='"+Lpassword+"'",null);
        return loginSerach;

    }

    public boolean addnewIcecream(String IID, String IName, String IFlavour, String ICategory, String IQTY, String IPrice, Bitmap image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues tblicecreamAdd = new ContentValues();

        //userInfo
        tblicecreamAdd.put(tblCupcakeID, IID);
        tblicecreamAdd.put(tblCupcakeName, IName);
        tblicecreamAdd.put(tblCupcakeFlavour, IFlavour);
        tblicecreamAdd.put(tblCupcakeCategory, ICategory);
        tblicecreamAdd.put(tblCupcakeqty, IQTY);
        tblicecreamAdd.put(tblCupcakeprice, IPrice);

        if (image == null) {
            tblicecreamAdd.put(tblCupcakeimage, new byte[] {});
        } else {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            image.compress(Bitmap.CompressFormat.PNG, 100, baos);
            byte[] buffer = baos.toByteArray();
            tblicecreamAdd.put(tblCupcakeimage, buffer);
        }


        long cupcakeConfirm = db.insert(tblIcecreamInfo, null, tblicecreamAdd);

        if (cupcakeConfirm == -1) {
            return false;
        } else {
            return true;
        }

    }

    public boolean editCupcake(String n, String IName, String IFlavour, String ICategory, String IQTY, String IPrice, Bitmap image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cupcake = new ContentValues();

        cupcake.put(tblCupcakeName, IName);
        cupcake.put(tblCupcakeFlavour, IFlavour);
        cupcake.put(tblCupcakeCategory, ICategory);
        cupcake.put(tblCupcakeqty, IQTY);
        cupcake.put(tblCupcakeprice, IPrice);

        if (image == null) {
            cupcake.put(tblCupcakeimage, new byte[] {});
        } else {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            image.compress(Bitmap.CompressFormat.PNG, 100, baos);
            byte[] buffer = baos.toByteArray();
            cupcake.put(tblCupcakeimage, buffer);
        }

        long cupcakeConfirm = db.update(tblIcecreamInfo, cupcake, tblCupcakeName + "=?",new String[]{n});

        if (cupcakeConfirm == 0) {
            return false;
        } else {
            return true;
        }
    }

    public boolean addnewIcecreamCategory(String IID,String ICategory)
    {
        try
        {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues IceCATAdd= new ContentValues();

            //userInfo
            IceCATAdd.put(tblicecreamCATID, IID);
            IceCATAdd.put(tblicecreamCAT, ICategory);
            long icecreamConfirm = db.insert(tblCupcakeCAT, null, IceCATAdd);

            if (icecreamConfirm == -1)
            {
                return false;
            }
            else
            {
                return true;
            }
        }
        catch(Exception ex)
        {
            return false;
        }

    }

    public boolean editCategory(String n,String ICategory)
    {
        try
        {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues category= new ContentValues();
            category.put(tblicecreamCAT, ICategory);
            long update = db.update(tblCupcakeCAT, category, tblicecreamCAT + "=?",new String[]{n});

            if (update == 0)
            {
                return false;
            }
            else
            {
                return true;
            }
        }
        catch(Exception ex)
        {
            return false;
        }

    }

    public ArrayList<String> getCatagory()
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ArrayList<String> list=new ArrayList<String>();

        Cursor allCategories=db.rawQuery("SELECT * FROM icecreamCAT",null);

        if(allCategories.getCount()>0)
        {
            while(allCategories.moveToNext())
            {
                String CAT=allCategories.getString(1);
                list.add(CAT);
            }
        }
        return list;
    }


    public ArrayList<Object[]> getCupcakes(String category)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ArrayList<Object[]> list=new ArrayList<Object[]>();

        Cursor cupcakes=db.rawQuery("SELECT * FROM cupcakeInfo",null);

        if(cupcakes.getCount()>0)
        {
            while(cupcakes.moveToNext())
            {
                String CAT=cupcakes.getString(3);
                if (CAT.equals(category)) {
                    list.add(new Object[] {cupcakes.getString(0), cupcakes.getString(1), cupcakes.getString(2), cupcakes.getString(5), cupcakes.getBlob(6)});
                }
            }
        }
        return list;
    }




    public Cursor GetCATName(String CATID)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        Cursor selectedCAT=db.rawQuery("SELECT tblicecreamCAT FROM "+tblCupcakeCAT,null);
        return selectedCAT;
    }


    public boolean upadateInfo(String iceFlav,String iceCat,String iceQty,String IcePrice)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues contVal=new ContentValues();
        contVal.put(tblCupcakeFlavour,iceFlav);
        contVal.put(tblCupcakeCategory,iceCat);
        contVal.put(tblCupcakeqty,iceQty);
        contVal.put(tblCupcakeprice,IcePrice);
        db.update(tblIcecreamInfo,contVal,"CupcakeName=?",new String[]{iceFlav});

        return true;

    }

    public boolean deletedata(String cupcakeName) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(tblIcecreamInfo, tblCupcakeName + "=?", new String[]{cupcakeName}) > 0;

    }

    public boolean deletecat(String icecreamCategory) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(tblCupcakeCAT, tblicecreamCAT + "=?", new String[]{icecreamCategory}) > 0;
    }

    public boolean deleteinfo(String UserinfoName) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(tblUserInfo, tblinfoUsername + "=?", new String[]{UserinfoName}) > 0;
    }

    public boolean deleteUserLogIninfo(String UserName) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(tblUser, tblUsername + "=?", new String[]{UserName}) > 0;
    }



}





















