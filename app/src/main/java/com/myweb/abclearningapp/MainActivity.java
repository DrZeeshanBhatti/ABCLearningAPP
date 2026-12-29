package com.myweb.abclearningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnHome = findViewById(R.id.btnHome);
        Button btnA = findViewById(R.id.btnA);
        Button btnB = findViewById(R.id.btnB);
        Button btnC = findViewById(R.id.btnC);

        Button btnD = findViewById(R.id.btnD);
        Button btnE = findViewById(R.id.btnE);
        Button btnF = findViewById(R.id.btnF);
        Button btnG = findViewById(R.id.btnG);
        Button btnH = findViewById(R.id.btnH);



        //Home Button Code
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manger = getSupportFragmentManager();
                manger.beginTransaction()
                        .replace(R.id.fragmentContainerView, HomeFragment.class, null)
                        .addToBackStack("name")
                        .setReorderingAllowed(true)
                        .commit();
            }
        });
        //A button Code
        btnA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manger = getSupportFragmentManager();
                manger.beginTransaction()
                        .replace(R.id.fragmentContainerView, AFragment.class, null)
                        .addToBackStack("name")
                        .setReorderingAllowed(true)
                        .commit();
            }
        });
        //B button Code
        btnB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manger = getSupportFragmentManager();
                manger.beginTransaction()
                        .replace(R.id.fragmentContainerView, BFragment.class, null)
                        .addToBackStack("name")
                        .setReorderingAllowed(true)
                        .commit();
            }
        });
        //C button Code
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manger = getSupportFragmentManager();
                manger.beginTransaction()
                        .replace(R.id.fragmentContainerView, CFragment.class, null)
                        .addToBackStack("name")
                        .setReorderingAllowed(true)
                        .commit();
            }
        });
    }
}