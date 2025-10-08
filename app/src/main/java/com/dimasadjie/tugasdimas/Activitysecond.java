package com.dimasadjie.tugasdimas;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class Activitysecond extends AppCompatActivity {

//    private TextView textWali;
//    private TextView textDeskripsi;
//    private ImageView imageWali;
      private  TextView textNama, textNamaLatin,textJumlahAyat, textTempatTurun, textArti, textDeskripsi;
      private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitysecond);

        requestQueue = Volley.newRequestQueue(getApplicationContext());
        textNama = findViewById(R.id.textNama);
        textNamaLatin = findViewById(R.id.textNamaLatin);
        textJumlahAyat = findViewById(R.id.textJumlahAyat);
        textTempatTurun = findViewById(R.id.textTempatTurun);
        textArti = findViewById(R.id.textArti);
        textDeskripsi = findViewById(R.id.textDeskripsi);

//        textWali= findViewById(R.id.);
//        textDeskripsi= (TextView) findViewById(R.id.textDesc);
//        imageWali =(ImageView) findViewById(R.id.imageWali);

        Intent intent = getIntent();
        String nama = intent.getStringExtra("nama");
        Log.e("DATAAAAA",nama);
        textNama.setText(nama);
        String nama_latin = intent.getStringExtra("nama_latin");
        textNamaLatin.setText(nama_latin);
        String jumlah_ayat = intent.getStringExtra("jumlah_ayat");
        textJumlahAyat.setText(jumlah_ayat);
        String tempat_turun = intent.getStringExtra("tempat_turun");
        textTempatTurun.setText(tempat_turun);
        String arti = intent.getStringExtra("arti");
        textArti.setText(arti);
        String deskripsi = intent.getStringExtra("deskripsi");
        textDeskripsi.setText(deskripsi);

//        String nama = intent.getStringExtra(WalisongoAdapter.WalisongoViewHolder.EXTRA_NAME);
//        textNama.setText(nama);
//        String deskripsi = intent.getStringExtra(WalisongoAdapter.WalisongoViewHolder.EXTRA_DETAIL);
//        int image = Integer.valueOf(intent.getStringExtra(WalisongoAdapter.WalisongoViewHolder.EXTRA_IMG));
//        textDeskripsi.setText(deskripsi);
//        imageWali.setImageResource(image);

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