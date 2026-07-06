package com.example.vega.elearning;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(android.R.layout);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.optionmenu, menu);
        //getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    //membuat aksi ketika sebuah item di pilih
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId()==R.id.materi){
            startActivity(new Intent(this, PilihanMateri.class));
        } else if (item.getItemId() == R.id.quiz) {
            startActivity(new Intent(this, QuizActivity.class));
        }else if (item.getItemId() == R.id.help) {
            startActivity(new Intent(this, HelpActivity.class));
        } else if (item.getItemId() == R.id.info) {
            startActivity(new Intent(this, InfoActivity.class));
        }

        return true;
    }
}
