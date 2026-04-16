package qmasha.almansoori.adu.ac.ae.com.candystore1099816;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class UpdateActivity extends AppCompatActivity {
    private DatabaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbManager = new DatabaseManager(this);
        updateView();
    }


    public void updateView() {
        ArrayList<Candy> candies = dbManager.selectAll();
        if (!candies.isEmpty()) {
            ScrollView scrollView = new ScrollView(this);

            GridLayout grid = new GridLayout(this);
            grid.setRowCount(candies.size());
            grid.setColumnCount(4);

            TextView[] ids = new TextView[candies.size()];

            EditText[][] namesAndPrices = new EditText[candies.size()][2];
            /*EditText[] name = new EditText[candies.size()];
            EditText[] price = new EditText[candies.size()];*/

            Button[] buttons = new Button[candies.size()];

            ButtonHandler bh = new ButtonHandler();

            Point size = new Point();
            getWindowManager().getDefaultDisplay().getSize(size);
            int width = size.x;

            int i = 0;

            for (Candy candy : candies) {
                ids[i] = new TextView(this);
                ids[i].setGravity(Gravity.CENTER);
                ids[i].setText("" + candy.getId());

                /*
                This is an alternative design
                name[i] = new EditText(this);
                name[i].setText(candy.getName());
                name[i].setGravity(Gravity.CENTER);

                price[i] = new EditText(this);
                price[i].setText(""+candy.getPrice());
                price[i].setInputType(InputType.TYPE_CLASS_NUMBER);
                */

                namesAndPrices[i][0] = new EditText(this);
                namesAndPrices[i][1] = new EditText(this);
                namesAndPrices[i][0].setText(candy.getName());
                namesAndPrices[i][1].setText("" + candy.getPrice());
                namesAndPrices[i][1].setInputType(InputType.TYPE_CLASS_NUMBER);
                namesAndPrices[i][0].setId(10 * candy.getId());
                namesAndPrices[i][1].setId(10 * candy.getId() + 1);

                buttons[i] = new Button(this);
                buttons[i].setText("Update");
                buttons[i].setId(candy.getId());
                buttons[i].setTextSize(15);
                buttons[i].setTypeface(Typeface.defaultFromStyle(Typeface.BOLD_ITALIC));

                buttons[i].setOnClickListener(bh);

                grid.addView(ids[i], (int)(width * 0.1), ViewGroup.LayoutParams.WRAP_CONTENT);
                grid.addView(namesAndPrices[i][0], (int)(width * 0.4), ViewGroup.LayoutParams.WRAP_CONTENT);
                grid.addView(namesAndPrices[i][1], (int)(width * 0.15), ViewGroup.LayoutParams.WRAP_CONTENT);
                grid.addView(buttons[i], (int)(width * 0.35), ViewGroup.LayoutParams.WRAP_CONTENT);


                i++;
            }
            scrollView.addView(grid);
            setContentView(scrollView);

        }
    }
    private class ButtonHandler implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            int candyID = v.getId();
            EditText nameTxt = findViewById(10 * candyID);
            EditText priceTxt = findViewById(10 * candyID + 1);
            String name = nameTxt.getText().toString();
            String priceString = priceTxt.getText().toString();


            try {
                float price = Float.parseFloat(priceString);
                dbManager.updateById(candyID, name, price);
                Toast.makeText(UpdateActivity.this, "Candy updated", Toast.LENGTH_SHORT).show();

                updateView();
            }
            catch (NumberFormatException nfe) {
                Toast.makeText(UpdateActivity.this , "Price error", Toast.LENGTH_LONG).show();
            }
        }
    }
}