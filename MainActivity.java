package qmasha.almansoori.adu.ac.ae.com.candystore1099816;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.ui.AppBarConfiguration;

import org.w3c.dom.CDATASection;

import java.util.ArrayList;

import qmasha.almansoori.adu.ac.ae.com.candystore1099816.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        // No inspection SimplifiableIfStatement
        if (id == R.id.action_insert) {
            Toast.makeText(this,"Inserting Candies", Toast.LENGTH_SHORT).show();
            // Create an Intent object
            Intent insertIntent = new Intent(this, InsertActivity.class);
            this.startActivity(insertIntent);
            return true;
        } else if (id == R.id.action_delete) {
            Toast.makeText(this,"Deleting Candies", Toast.LENGTH_SHORT).show();
            // Create an Intent object
            Intent deleteIntent = new Intent(this, DeleteActivity.class);
            this.startActivity(deleteIntent);
            return true;
        } else if (id == R.id.action_update){
            Toast.makeText(this,"Updating Candies", Toast.LENGTH_SHORT).show();
            // Create an Intent object
            Intent updateIntent = new Intent(this, UpdateActivity.class);
            this.startActivity(updateIntent);
            return true;
        } else if (id == R.id.action_shop) {
            Toast.makeText(this,"Entering Shop", Toast.LENGTH_SHORT).show();
            // Create an Intent object
            Intent shopIntent = new Intent(this, Shopping.class);
            this.startActivity(shopIntent);
            return true;
        } else if (id == R.id.action_exit) {
            finishAffinity();
            return true;
        }


        return super.onOptionsItemSelected(item);
    }


}