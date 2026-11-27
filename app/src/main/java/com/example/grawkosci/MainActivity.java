
package com.example.grawkosci;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends Activity {

    // Elementy interfejsu
    private Button btnRzuc;
    private Button btnReset;

    private TextView tvWynikLosowania;
    private TextView tvWynikGry;

    private ImageView[] kosci = new ImageView[5];

    // Grafiki kości
    private int[] grafikiKosci = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    // Generator liczb losowych
    private Random random = new Random();

    // Wynik całej gry
    private int wynikGry = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Pobranie przycisków
        btnRzuc = findViewById(R.id.btnRzuc);
        btnReset = findViewById(R.id.btnReset);

        // Pobranie pól tekstowych
        tvWynikLosowania = findViewById(R.id.tvWynikLosowania);
        tvWynikGry = findViewById(R.id.tvWynikGry);

        // Pobranie pięciu obrazów kości
        kosci[0] = findViewById(R.id.kosc1);
        kosci[1] = findViewById(R.id.kosc2);
        kosci[2] = findViewById(R.id.kosc3);
        kosci[3] = findViewById(R.id.kosc4);
        kosci[4] = findViewById(R.id.kosc5);

        // Obsługa przycisku rzucania kośćmi
        btnRzuc.setOnClickListener(v -> rzucKosci());

        // Obsługa przycisku resetowania
        btnReset.setOnClickListener(v -> resetujWynik());
    }

    // Metoda wykonująca losowanie pięciu kości
    private void rzucKosci() {

        int[] wyniki = new int[5];

        // Tablica przechowująca liczbę wystąpień
        int[] wystapienia = new int[7];

        // Losowanie pięciu wartości
        for (int i = 0; i < 5; i++) {

            // Losowanie liczby od 1 do 6
            int liczba = random.nextInt(6) + 1;

            wyniki[i] = liczba;

            // Zliczanie wystąpień danej liczby
            wystapienia[liczba]++;

            // Wyświetlenie odpowiedniej grafiki
            kosci[i].setImageResource(grafikiKosci[liczba - 1]);
        }

        // Obliczanie punktów za bieżący rzut
        int wynikLosowania = 0;

        for (int i = 1; i <= 6; i++) {

            // Punkty tylko za wartości występujące
            // co najmniej dwa razy
            if (wystapienia[i] >= 2) {

                wynikLosowania += i * wystapienia[i];
            }
        }

        // Dodanie punktów do wyniku całej gry
        wynikGry += wynikLosowania;

        // Aktualizacja wyników na ekranie
        tvWynikLosowania.setText(
                "Wynik tego losowania: " + wynikLosowania
        );

        tvWynikGry.setText(
                "Wynik gry: " + wynikGry
        );
    }

    // Metoda resetująca wyniki
    private void resetujWynik() {

        // Wyzerowanie wyników
        wynikGry = 0;

        tvWynikLosowania.setText(
                "Wynik tego losowania: 0"
        );

        tvWynikGry.setText(
                "Wynik gry: 0"
        );

        // Przywrócenie początkowych grafik
        for (int i = 0; i < 5; i++) {

            kosci[i].setImageResource(R.drawable.question);
        }
    }
}
