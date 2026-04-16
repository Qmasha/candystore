package qmasha.almansoori.adu.ac.ae.com.candystore1099816;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;


public class DatabaseManager extends SQLiteOpenHelper {

    private static final String DBNAME = "candy cane";
    private static final String CANDY_TABLE = "Candy";
    private static final String ID = "id";
    private static final String NAME = "name";
    private static final String PRICE = "price";
    public DatabaseManager(@Nullable Context context) {
        super(context, DBNAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sqlcreate = "Create table " + CANDY_TABLE;

        sqlcreate += "( " + ID + " integer primary key autoincrement, ";
        sqlcreate += NAME + " text, " + PRICE + " real " + " )";

        db.execSQL(sqlcreate);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String dropTable = "Drop table if exists " + CANDY_TABLE;
        db.execSQL(dropTable);

        // 2. Recreate the table again
        onCreate(db);

        //

    }

    public void insert(Candy candy) {
        SQLiteDatabase db = this.getWritableDatabase();

        String sqlInsert = "insert into " + CANDY_TABLE;
        sqlInsert += " VALUES ( null, '" + candy.getName();
        sqlInsert += "' , '" + candy.getPrice() + "' )";

        db.execSQL(sqlInsert);

        db.close();
    }

    public void deleteById(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        String sqlDelete = "delete from " + CANDY_TABLE;
        sqlDelete += " where " + ID + " = " + id;

        db.execSQL(sqlDelete);
        db.close();
    }

    public void updateById(int id, String name, double price) {
        SQLiteDatabase db = this.getWritableDatabase();

        String sqlUpdate = "update " + CANDY_TABLE;
        sqlUpdate += " set " + NAME + " = '" + name + "', ";
        sqlUpdate += PRICE + " = '" + price + "'";
        sqlUpdate += " where " + ID + " = " + id;

        db.execSQL(sqlUpdate);
        db.close();
    }


    public ArrayList<Candy> selectAll() {
        //prepare the database
        SQLiteDatabase db = this.getWritableDatabase();
        //write the SQL query
        String sqlQuery = "select * from " + CANDY_TABLE;
        //create the Cursor object to see row available
        Cursor cursor = db.rawQuery(sqlQuery, null);
        //create a dynamic array of Candy objects
        ArrayList<Candy> candies = new ArrayList<>();
        // now iterate over the rows
        while (cursor.moveToNext()) {
            Candy currentCandy
                    = new Candy(Integer.parseInt(cursor.getString(0)),
                    cursor.getString(1), cursor.getFloat(2));
            //now add the object to the ArrayList
            candies.add(currentCandy);
        }
        cursor.close();
        db.close();
        return candies;
    }

    public Candy selectById(int id) {
        String sqlQuery = "select * from " + CANDY_TABLE;
        sqlQuery += " where " + ID + " = " + id;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(sqlQuery, null);

        Candy candy = null;
        if(cursor.moveToFirst() )
            candy = new Candy(Integer.parseInt(cursor.getString(0)),
                    cursor.getString(1), cursor.getFloat(2));
        cursor.close();
        db.close();
        return candy;
    }
}
