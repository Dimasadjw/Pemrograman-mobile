package com.dimasadjie.tugasdimas;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;

public class About extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_about, menu);
        return true;
    }

    public boolean onOptionsItemSelected( MenuItem item) {
        switch (item.getItemId()){
            case R.id.about:
                startActivity(new Intent(this,About.class));
                break;
            case R.id.Help:
                Toast toast = Toast.makeText(getApplicationContext(),"HUBUNGI KAMI" , Toast.LENGTH_SHORT);
                toast.show();
                break;
            case R.id.Share:
                Intent intent= new Intent(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_TEXT,"https://developer.android.com/?hl=id" );
                intent.setType("text/plain");
                startActivity(Intent.createChooser(intent,"SHARE"));
            default:
                return super.onOptionsItemSelected(item);
        }
        return true;
    }
}