package qmasha.almansoori.adu.ac.ae.com.candystore1099816;

import android.content.Context;
import android.widget.Button;


public class CandyButton extends Button {
    private final Candy candy;
    public CandyButton(Context context, Candy newCandy) {
        super(context);
        candy = newCandy;
    }

    public double getPrice() {
        return candy.getPrice();
    }
}

