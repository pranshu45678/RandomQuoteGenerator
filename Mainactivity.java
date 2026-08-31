package com.example.randomquotegenerator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView quoteText, authorText;
    Button newQuoteButton;

    String[] quotes = {
            "Believe you can and you're halfway there.",
            "The only way to do great work is to love what you do.",
            "Success is the sum of small efforts, repeated day in and day out.",
            "It always seems impossible until it's done.",
            "Don't watch the clock; do what it does. Keep going."
    };

    String[] authors = {
            "Theodore Roosevelt",
            "Steve Jobs",
            "Robert Collier",
            "Nelson Mandela",
            "Sam Levenson"
    };

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteText = findViewById(R.id.quoteText);
        authorText = findViewById(R.id.authorText);
        newQuoteButton = findViewById(R.id.newQuoteButton);

        showRandomQuote();

        newQuoteButton.setOnClickListener(v -> {
            showRandomQuote();
        });
    }

    private void showRandomQuote() {

        int index = random.nextInt(quotes.length);

        quoteText.setText("\"" + quotes[index] + "\"");
        authorText.setText("— " + authors[index]);
    }
}
