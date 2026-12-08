package edu.bpi.tahocafe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class checkouts extends AppCompatActivity {

    TextView amountTextView;
    Button returnButton, purchaseButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkoutscreen);

        amountTextView = findViewById(R.id.amountTextView);
        purchaseButton = findViewById(R.id.purchaseButton);
        returnButton = findViewById(R.id.returnButton);

        Intent intent = getIntent();
        int finalPrice = intent.getIntExtra("TOTAL_PRICE_KEY", 0);
        amountTextView.setText("Total Price: $" + finalPrice);

        purchaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:")); // Only email apps handle this
                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"orders@tahocafe.com"}); // Replace with target email
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Taho Cafe Order Receipt");
                emailIntent.putExtra(Intent.EXTRA_TEXT, "Thank you for your order!\nTotal Price: $" + finalPrice);

                if (emailIntent.resolveActivity(getPackageManager()) != null) {
                    Toast.makeText(checkouts.this, "Opening email to send receipt...", Toast.LENGTH_SHORT).show();
                    startActivity(emailIntent);
                } else {
                    Toast.makeText(checkouts.this, "Purchased! (No email app installed)", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Moved outside purchaseButton so it works immediately
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent homeIntent = new Intent(checkouts.this, MainActivity.class);
                homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(homeIntent);
                finish();
            }
        });
    }
}
