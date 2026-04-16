package qmasha.almansoori.adu.ac.ae.com.candystore1099816;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import qmasha.almansoori.adu.ac.ae.com.candystore1099816.databinding.ActivityShoppingBinding;

public class Shopping extends AppCompatActivity {

    private ActivityShoppingBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityShoppingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Only keep this if toolbar exists in XML
        // setSupportActionBar(binding.toolbar);
    }
}

