package edu.bpi.tahocafe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Menu extends AppCompatActivity {

    TextView itemsc;
    Button T, ST, CT, C, TS, TC, STS, STC, CTS, CTC, checkout;
    int menuitems = 0;
    int totalprice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tahomenu);


        itemsc = findViewById(R.id.itemsc);
        T = findViewById(R.id.T);
        ST = findViewById(R.id.ST);
        CT = findViewById(R.id.CT);
        C = findViewById(R.id.C);


        TS = findViewById(R.id.TS);
        TC = findViewById(R.id.TC);
        STS = findViewById(R.id.STS);
        STC = findViewById(R.id.STC);
        CTS = findViewById(R.id.CTS);
        CTC = findViewById(R.id.CTC);




        checkout = findViewById(R.id.checkout);


        T.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 6;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        TS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        TC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        ST.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 8;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        STS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        STC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        CT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 8;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        CTS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        CTC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 2;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        C.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menuitems += 1;
                totalprice += 5;

                itemsc.setText("Items: " + menuitems);
                Toast.makeText(Menu.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            }
        });

        checkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Menu.this, checkouts.class);

                intent.putExtra("TOTAL_PRICE_KEY", totalprice);
                startActivity(intent);

            }
        });
    }
}
