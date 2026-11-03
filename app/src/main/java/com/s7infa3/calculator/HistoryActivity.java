package com.s7infa3.calculator;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;


public class HistoryActivity extends AppCompatActivity {

    public static final String EXTRA_HISTORY = "extra_history";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // On récupère la liste passée par l'activité précédente
        ArrayList<String> history = getIntent().getStringArrayListExtra(EXTRA_HISTORY);
        if (history == null) {
            history = new ArrayList<>();
        }

        // On relie la ListView avec l'ArrayAdapter
        ListView listView = findViewById(R.id.historyList);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                history
        );
        listView.setAdapter(adapter);
    }
}