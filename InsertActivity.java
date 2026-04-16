package qmasha.almansoori.adu.ac.ae.com.candystore1099816;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InsertActivity extends AppCompatActivity {

    private EditText nameET, priceET;

    private DatabaseManager databaseManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_insert);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        databaseManager = new DatabaseManager(this);
        nameET = findViewById(R.id.nameET);
        priceET = findViewById(R.id.priceET);
    }

    public void backToMain (View view){

        this.finish();

    }

    public void insertData (View view){
        //retrieve the data
        String name = nameET.getText().toString();
        String pr = priceET.getText().toString();

        // We need to insert the data into the database

        try {
            float price = Float.parseFloat(pr);
            Candy candy = new Candy(0, name, price);
            Toast.makeText(this, "inserting " + name + "...   " + candy, Toast.LENGTH_SHORT).show();
            databaseManager.insert(candy);

        } catch (NumberFormatException nf){
            Toast.makeText(this, "Error with price ", Toast.LENGTH_SHORT).show();
        }
        // clear the data
        nameET.setText("");
        priceET.setText("");
    }
}