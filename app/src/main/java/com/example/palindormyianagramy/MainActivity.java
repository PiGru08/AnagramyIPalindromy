package com.example.palindormyianagramy;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText editTextSlowo1;
    private EditText editTextSlowo2;
    private Button buttonPalindrom;
    private Button buttonAnagram;
    private TextView textViewWynik;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextSlowo1 = findViewById(R.id.editTextSlowo1);
        editTextSlowo2 = findViewById(R.id.editTextSlowo2);
        buttonPalindrom = findViewById(R.id.buttonPalindrom);
        buttonAnagram = findViewById(R.id.buttonAnagram);
        textViewWynik = findViewById(R.id.textViewWynik);
        buttonAnagram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
        buttonPalindrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
        String slowo = editTextSlowo1.getText().toString();
        if(czyPalindromPierwszy(slowo)==true){
            textViewWynik.setText("Słowo to palindrom");
        }else{
            textViewWynik.setText("Słowo to nie palindrom");
        }
            }
        });

    }
    private boolean czyPalindrom(String slowo){
        String slowoOdwrocone = "";
        boolean wynik;
        for (int i = slowo.length()-1; i >= 0 ; i--) {
            slowoOdwrocone = slowoOdwrocone + slowo.charAt(i);

        }
        if(slowo.equals(slowoOdwrocone)){
            wynik = true;
        }else{
            wynik = false;
        }

        return wynik;

    }

    /**
     * Nazwa: czyPalindromPierwszy
     * Opis: Metoda sprawdza czy słowo będące argumentem metody jest palindromem
     * Parametry:
     * slowo - zmienna typu string dla której będzie sprawdzane czy słowo jest palindromem
     * Zwracana wartość: funkcja zwaraca wartość logiczną, true jeśli słowo jest palindroemem i false jeżeli słowo nie jest palindromem
     */
    private boolean czyPalindromPierwszy(String slowo){
        int k = slowo.length();
        for (int i = 0; i < slowo.length()/2; i++) {
            k--;
            if(slowo.charAt(i)==slowo.charAt(k)){
                continue;
            }else{
                return false;
            }

        }
        return true;

    }

}