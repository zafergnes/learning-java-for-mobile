package com.example.toplu_kullanim;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ToggleButton tg1;
    TextView tv1,tv2,tv3;
    EditText et1,et2;
    CheckBox chb;
    Button btn1,btn2,btn3,btn4,btn5;
    Double sayi1,sayi2;
    ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        chb = findViewById(R.id.chb1);
        tg1 = findViewById(R.id.tgbtn1);
        tv1 = findViewById(R.id.tv1);
        tv2 = findViewById(R.id.tv2);
        tv3 = findViewById(R.id.tv3);
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        btn1 = findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        btn4=findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        img = findViewById(R.id.imageView);

       tg1.setOnCheckedChangeListener((buttonView, isChecked) -> {
           if(tg1.isChecked())
           {
               tv1.setText("Toggle button açık");
               Toast.makeText(MainActivity.this, "Toggle button açık", Toast.LENGTH_SHORT).show();
           }
           else
           {
               tv1.setText("Toggle Button Kapalı");
               Toast.makeText(MainActivity.this, "Toggle button kapalı", Toast.LENGTH_SHORT).show();
           }
       });
       chb.setOnCheckedChangeListener((buttonView, isChecked) -> {
           if(chb.isChecked())
           {
               tv2.setText("Tıklandı");
               Toast.makeText(MainActivity.this, "ChechBox İşaretlendi", Toast.LENGTH_SHORT).show();
           }
           else
           {
               tv2.setText("Tıklanmamış");
               Toast.makeText(MainActivity.this, "ChechBox İşaretlenmedi", Toast.LENGTH_SHORT).show();
           }
       });

       btn1.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                   sayi1 = Double.parseDouble(et1.getText().toString());
                   sayi2 = Double.parseDouble(et2.getText().toString());

                  tv3.setText("Sonuç :" + String.valueOf(sayi1+sayi2));
             }
       });
       btn2.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               sayi1 = Double.parseDouble(et1.getText().toString());
               sayi2 = Double.parseDouble(et2.getText().toString());

               tv3.setText("Sonuç :" + String.valueOf(sayi1-sayi2));
           }
       });
        
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sayi1 = Double.parseDouble(et1.getText().toString());
                sayi2 = Double.parseDouble(et2.getText().toString());

                tv3.setText("Sonuç :" + String.valueOf(sayi1*sayi2));
            }
        });
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sayi1 = Double.parseDouble(et1.getText().toString());
                sayi2 = Double.parseDouble(et2.getText().toString());

                tv3.setText("Sonuç :" + (sayi1/sayi2));
            }
        });
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setImageResource(R.drawable.walpaper3);
                Toast.makeText(MainActivity.this,"Fotoğraf Değiştirildi",Toast.LENGTH_SHORT).show();
            }
        });


               ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                   Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                   v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                   return insets;
               });
    }
}