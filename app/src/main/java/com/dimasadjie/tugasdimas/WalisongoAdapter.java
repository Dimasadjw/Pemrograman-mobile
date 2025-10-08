package com.dimasadjie.tugasdimas;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WalisongoAdapter extends RecyclerView.Adapter<WalisongoAdapter.WalisongoViewHolder>{
    public class WalisongoViewHolder extends RecyclerView.ViewHolder {

        private TextView nama;
        private ImageView gambarWali;
        private LinearLayout containerView;

        public static final String EXTRA_NAME = "com.dimasadjie.tugasdimas.extra.NAME";
//        public static final String EXTRA_DETAIL = "com.dimasadjie.tugasdimas.extra.DETAIL";
//        public static final String EXTRA_IMG = "com.dimasadjie.tugasdimas.extra.IMG";

        public WalisongoViewHolder(@NonNull View view) {
            super(view);

            nama = view.findViewById(R.id.nama);
            gambarWali = view.findViewById(R.id.image_view);
            containerView = view.findViewById(R.id.list_wali);
            containerView.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View view) {
                    WaliSongo current = (WaliSongo) containerView.getTag();
                    Intent intent = new Intent(view.getContext(), Activitysecond.class);

//                    intent.putExtra(EXTRA_NAME,current.getNamaWali());
//                    intent.putExtra(EXTRA_DETAIL,current.getDeskripsi());
//                    intent.putExtra(EXTRA_IMG, String.valueOf(current.getGambarWali()));

                    intent.putExtra("nama",current.getNama());
                    intent.putExtra("nama_latin", current.getNama_latin());
                    intent.putExtra("jumlah_ayat", current.getJumlah_ayat());
                    intent.putExtra("tempat_turun", current.getTempat_turun());
                    intent.putExtra("arti", current.getArti());
                    intent.putExtra("deskripsi", current.getDeskripsi());

                    view.getContext().startActivity(intent);
                }
            });
        }
    }

    private List<WaliSongo>waliSongos = new ArrayList<>();
    private RequestQueue requestQueue;

    WalisongoAdapter(Context context) {
        requestQueue = Volley.newRequestQueue(context);
        loadAlquran();
    }

    public void loadAlquran(){
        String url = "https://quran-api.santrikoding.com/api/surah";
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {

            @Override
            public void onResponse(JSONArray response) {
                try {
//                    JSONObject results = response.getJSONObject(1);
                    for (int i = 0; i < response.length(); i++) {
                        JSONObject result = response.getJSONObject(i);
                        waliSongos.add(new WaliSongo(
                                result.getString("nama"),
                                result.getString("nama_latin"),
                                result.getString("jumlah_ayat"),
                                result.getString("tempat_turun"),
                                result.getString("arti"),
                                result.getString("deskripsi")));
                        notifyDataSetChanged();
                    }
                } catch (JSONException e) {
                    Log.e("cs50", "json error", e);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("cs50", "list error");
            }
        });
        requestQueue.add(request);
    }

//    private List<WaliSongo> walisongo = Arrays.asList(
//            new WaliSongo("Sunan Ampel\n", "Sunan Ampel atau Raden Rahmat adalah seorang putra paling tua dari Maulana Malik Ibrahim. Pada masa kecilnya Sunan Ampel lebih banyak dikenal sebagai Raden Rahmat.\n" +
//                    "\n" +
//                    "Lalu Sunan Ampel lahir pada tahun 1401 M di Campa serta diperkirakan tutup usia pada tahun 1841 di Demak. Sedangkan makam dari Sunan Ampel adalah di bagian barat Masjid Ampel yang terletak di Kota Surabaya.\n" +
//                    "\n" +
//                    "Seperti yang dijelaskan sebelumnya jika, Sunan Ampel pada masa kecil lebih banyak dikenal sebagai Raden Rahmat. Lalu untuk penggunaan nama Ampel sendiri lebih banyak diidentikkan dengan nama tempat dimana beliau tinggal yaitu daerah Ampel atau Ampel Denta. Wilayah tersebut saat ini menjadi bagian dari Kota Surabaya.\n" +
//                    "\n" +
//                    "Beberapa sumber menjelaskan jika Sunan Ampel awal masuk ke pulau Jawa adalah pada tahun 1443 M bersama dengan Sayid Ali Murtadho yang sejatinya adalah adik dari Sunan Ampel. Sebelum masuk ke Pulau Jawa, Sunan Ampel dengan Sayid Ali Murtadho berada di Palembng sekitar tahun 1440.\n" +
//                    "\n" +
//                    "Setelah berada di Palembang sekitar tiga tahun, mereka selanjutnya berada di daerah gresik. Lalu pergi kembali ke wilayah Majapahit untuk menemui bibinya. Bibi dari Sunan Ampel adalah seorang putri dari Camp bermana Dwarawati.\n" +
//                    "\n" +
//                    "Dwarawati sendiri menikah dengan seorang raja dari Majapahit bergelar Prabu Sri Kertawijaya serta pemeluk agama Hindu.\n" +
//                    "\n" +
//                    "Perjalanan Hidup Milik Sunan Ampel\n" +
//                    "Sunan Ampel atau Raden Rahmat adalah salah satu anggota dari sembilan wali atau lebih banyak dikenal sebagai Wali Songo. Wali Songo sendiri adalah beberapa orang yang melakukan penyebaran ajaran agama Islam di wilayah tanah Jawa.\n" +
//                    "\n" +
//                    "Sama seperti Sunan Maulana Malik Ibrahim, Sunan Ampel juga memiliki jasa yang begitu besar terhadap perkembangan ajaran Islam, khususnya di wilayah tanah Jawa.\n" +
//                    "\n" +
//                    "Beberapa kalangan juga memiliki pendapat jika Sunan Ampel adalah bapak dari para wali. Hal ini tak lain karena Sunan Ampel mampu melahirkan para pendakwah nomor satu di wilayah tanah Jawa.", R.drawable.sunanampel),
//            new WaliSongo("Sunan Muria\n","Mengenal Sunan Muria\n" +
//                    "\n" +
//                    "\tRaden Umar Said atau yang lebih dikenal dengan nama Sunan Muria adalah salah satu Wali Songo yang tinggal di wilayah Gunung Muria. Nama Muria ini diambil dari tempat tinggal terakhirnya, yakni di lereng Gunung Muria, tepatnya 18 kilometer ke utara dari Kota Kudus. Selain memiliki akhlak yang sholeh, ia juga dikenal mempunyai kesaktian dalam pertarungan.\n" +
//                    "\n" +
//                    "\tTerdapat satu versi yang menyebutkan bahwa Sunan Muria merupakan putra dari Sunan Kalijaga. Ahli sejarah yang bernama A.M Noertjahjo dan Solihin Salam yakin dengan versi ini. Berdasarkan penelusurannya, pernikahan antara Sunan Kalijaga dan Dewi Saroh binti Maulana Ishaq mendapatkan tiga anak, yaitu Sunan Muria, Dewi Rukayah, dan juga Dewi Sofiah. Adapun versi lain yang mengungkapkan bahwa Sunan Muria merupakan putra dari Raden Usman Haji atau Sunan Ngudung. Karya R. Darmowasito, Pustoko Darah Agung, yang berisikan sejarah dan juga silsilah wali dan raja-raja Jawa, mengungkapkan bahwa Sunan Muria adalah putra dari Raden Usman Haji. Bahkan, ada pula yang menyebutkan bahwa Beliau adalah keturunan Tionghoa.\n" +
//                    "\n" +
//                    "\tDi dalam buku yang berjudul Runtuhnya Kerajaan Hindu-Jawa dan Timbulnya Negara-negara Islam di Nusantara (1968), Prof Dr. Slamet Muljana mengungkapkan bahwa ayah dari Sunan Muria, Sunan Kalijaga, tidak lain adalah seorang kapiten Tionghoa bernama Gan Sie. Sunan Muria ini disebut tidak pandai berbahasa Tionghoa karena telah berbaur dengan suku Jawa. Slamet sendiri mengacu pada naskah kuno yang ditemukan di Klenteng Sam Po Kong, Semarang pada 1928. Pemerintah Orde Baru saat itu khawatir terkait penemuan Slamet ini dapat mengundang heboh masyarakat. Akibatnya, karya Slamet tersebut masuk ke dalam daftar buku yang dilarang Kejaksaan Agung pada tahun 1971. Sayangnya, belum ada telaah lebih lanjut mengenai berbagai macam versi itu. Sejauh ini, karya Usman Hasyim yang berjudul Sunan Muria: Antara Fakta dan Legenda (1983), bisa digolongkan penelitian awal yang mencoba untuk menelusuri silsilah Sunan Muria secara lebih ilmiah. Ia juga berupaya untuk membedakan cerita rakyat dengan fakta. Misalnya saja tentang Sunan Muria sebagai keturunan Tionghoa. Umar mencoba untuk mengumpulkan sejumlah pendapat ahli sejarah. Ternyata, keabsahan naskah kuno tadi masih meragukan, karena sudah bercampur dengan dongeng rakyat. Meski demikian, Umar mengaku terkadang terpaksa mengandalkan penafsirannya dalam menelusuri jejak Sunan Muria. Hasilnya, Umar cenderung lebih percaya dengan versi bahwa Sunan Muria adalah putra Sunan Kalijaga.\n" +
//                    "\n" +
//                    "Cara Berdakwah Sunan Muria\n" +
//                    "\tDari berbagai macam versi tersebut, tidak ada yang meragukan reputasi Sunan Muria dalam melakukan dakwahnya. Gayanya yang moderat, mengikuti Sunan Kalijaga, yakni menyusup melalui berbagai tradisi kebudayaan Jawa. Misalnya saja, adat kenduri yang dilakukan di hari-hari tertentu setelah kematian seseorang, seperti nelung dino hingga nyewu, yang tidak diharamkannya. Hanya saja, tradisi yang berbau klenik seperti membakar kemenyan atau menyuguhkan sesaji diganti dengan berdoa ataupun shalawat.Selain itu, Sunan Muria juga berdakwah melalui berbagai macam kesenian Jawa. Misalnya, saja menciptakan macapat, lagu Jawa, lagu sinom dan juga kinanti yang dipercaya sebagai karya Sunan Muria, yang hingga kini masih lestari. Melalui tembang-tembang tersebut, Ia mengajak umatnya untuk mengamalkan ajaran Islam. Oleh karena itu, Sunan Muria lebih senang untuk berdakwah pada rakyat jelata dibandingkan dengan kaum bangsawan. Itulah mengapa daerah dakwahnya cukup luas dan tersebar ke berbagai wilayah. Mulai dari lereng-lereng Gunung Muria, Kudus, pelosok Pati, Juana, hingga ke pesisir utara.\n" +
//                    "\n" +
//                    "\tCara dakwah itulah yang menyebabkan Sunan Muria dikenal sebagai sunan yang suka berdakwah topo ngeli. Itu artinya, dengan “menghanyutkan diri” dalam masyarakat. Sasaran dakwah dari Sunan Muria adalah para nelayan, pedagang, pelaut, dan juga rakyat jelata lain. Ia merupakan satu-satunya wali yang tetap mempertahankan gamelan dan juga wayang sebagai alat dakwah untuk menyampaikan ajaran Islam. Keterampilan-keterampilan bercocok tanam, berdagang, dan juga malut merupakan kesukaannya. Sunan Muria dijadikan sebagai penengah dalam konflik internal yang ada di Kesultanan Demak (1518-1530). Ia dikenal sebagai seseorang yang bisa memecahkan berbagai macam masalah betapapun rumitnya masalah tersebut. Solusi pemecahannya juga selalu bisa diterima oleh semua pihak yang berseteru. Sunan Muria berdakwah dari Tayu, Jepara, Juana, sampai sekitar Kudus dan Pati. Salah satu hasil dari dakwahnya melalui media seni adalah lagu Sinom dan Kinanti.\n" +
//                    "\n" +
//                    "\tTempat dakwah sendiri ada di sekitar Gunung Muria, lalu diperluas lagi hingga ke Tayu, Kudus, Juana, dan lereng Gunung Muria. Ia dikenal dengan sebutan Sunan Muria karena memang tinggal di Gunung Muria. Hingga saat ini, kompleks makam Sunan Muria yang berada di Desa Colo, tidak pernah sepi dari para peziarah. Dalam seharinya, tempat tersebut bisa dikunjungi oleh 15.000 peziarah yang datang dari berbagai daerah.\n" +
//                    "\n" +
//                    "Fakta Menarik tentang Sunan Muria\n" +
//                    "Berikut ini adalah beberapa fakta menarik tentang Sunan Muria semasa hidupnya, antara lain:\n" +
//                    "\n" +
//                    ". Sunan Muria Senang Tinggal di Pedalaman\n" +
//                    "\tAda salah satu hal unik yang dimiliki Sunan Muria. Walaupun namanya sangat dikenal dan menjadi sosok yang sangat berpengaruh di Kesultanan Demak, namun Sunan Muria lebih suka tinggal di daerah yang terpencil dan jauh dari kehidupan pusat kota. Ia juga memutuskan untuk tinggal dan menetap di Gunung Muria. Gunung Muria ini merupakan salah satu gunung yang berada di pantai utara Jawa Tengah. Tempatnya sendiri terletak di sebelah timur laut Kota Semarang.\n" +
//                    "\n" +
//                    "\tGunung Muria ini masuk ke dalam tiga wilayah kabupaten, yakni Kabupaten Kudus, Kabupaten Jepara, dan juga Kabupaten Pati. Konon, salah satu alasan kenapa Sunan Muria lebih memilih untuk berdakwa di pedalaman, karena beliau merasa bahwa masyarakat yang ada di pelosok desa tidak memperoleh pengetahuan mengenai ajaran Islam. Ditambah lagi, kondisi ekonomi masyarakat disana tergolong kurang mampu. Sehingga Sunan Muria ingin berdakwah sekaligus memajukan kehidupan ekonomi yang ada disana. Walaupun pusat berdakwahnya adalah di Gunung Muria, namun pengaruh Sunan Muria tergolong sangat luas. Dakwahnya bahkan bisa mencapai daerah Tayu, Jepara, Juwana, dan juga daerah sekitar Kudus.\n" +
//                    "\n" +
//                    "2. Memodifikasi Tradisi Budaya Jawa Lama\n" +
//                    "\tMasyarakat Jawa yang pada saat itu mempunyai tradisi budaya yang cukup kental, membuat ajaran Islam sulit untuk diterima. Oleh sebab itu, Sunan Muria yang mempunyai toleransi tinggi juga memodifikasi tradisi lama Jawa Kuno dengan ajaran Islam. Jadi, dapat dikatakan jika Sunan Muria tidak berdakwah secara hitam putih. Ia melakukan akulturasi budaya Jawa dengan ajaran Islam. Salah satu strateginya yaitu dengan memodifikasi tradisi sesajen.\n" +
//                    "\n" +
//                    "\tMasyarakat Jawa yang pada waktu itu kebanyakan menganut Agama Hindu, Budha, dan juga animisme diajarkan untuk tidak lagi mempersembahkan makanan kepada roh para leluhurnya, tapi membagikan makanan kepada tetangga yang ada disekitarnya. Oleh sebab itu, jika ada orang yang punya hajat, maka mereka bisa mengumpulkan tetangga dan mendoakan para leluhur bersama dengan cara Islam. Masyarakat setempat pada saat itu menamainya dengan tradisi kenduri.\n" +
//                    "\n" +
//                    "\tTradisi tersebut sekarang lebih dikenal dengan istilah kirim doa yang dilakukan sebelum bulan Ramadhan, sebelum acara pernikahan, sampai sebelum melakukan acara besar lainnya. Tujuannya sendiri yaitu masih sama, mendoakan para leluhur atau sanak saudara yang telah meninggal dunia. Akan tetapi, tidak menyajikan sesajen, melainkan mengirimkan doa dengan membacakan ayat-ayat Al-Quran dan juga shalawat.\n" +
//                    "\n" +
//                    "3. Berdakwah dengan Memberikan Kursus Keterampilan Gratis\n" +
//                    "\tSunan Muria dikenal dengan cara dakwahnya yang dapat dikatakan berbeda dengan metode dakwah lainnya. Dimana beliau memilih metode berdakwah dengan memberikan kursus gratis kepada para masyarakat setempat. Diketahui, jika masyarakat yang tinggal di daerah pedalaman mempunyai pengetahuan dan juga keterampilan yang kurang. Sunan Muria kemudian menyediakan kursus keterampilan yang khusus diselenggarakan untuk para petani, pedagang, pelaut, dan juga nelayan. Di kursus tersebut, nantinya masyarakat akan diberikan pengetahuan tentang bagaimana cara bercocok tanam, bagaimana cara berdagang, menangkap ikan, membuat perahu, dan lainnya.\n" +
//                    "\n" +
//                    "\tSetelah mengajarkan kursus secara gratis mengenai keterampilan tersebut, kemudian Sunan Muria akan mengajarkan ajaran Islam kepada mereka. Dengan membangun kepercayaan dari masyarakat, Sunan Muria dapat lebih mudah untuk menyebarkan ajaran Agama Islam disana. Tak hanya masyarakat yang tinggal di Gunung Muria dan sekitarnya, tapi masyarakat dari luar kota sampai luar Pulau Jawa juga datang menemui Sunan Muria untuk memperoleh kursus gratis tersebut. Itulah yang kemudian membuat Sunan Muria dikenal oleh masyarakat dari luar Jawa Tengah.\n" +
//                    "\n" +
//                    "4. Sunan Muria Berdakwah dengan Kesenian\n" +
//                    "\tBentuk perjuangan dari Sunan Muria dalam menyebarkan ajaran Agama Islam yaitu dengan berdakwah dan mengkombinasikannya dengan kesenian. Tidak berbeda jauh dengan ayah sekaligus gurunya, yaitu Sunan Kalijaga. Sunan Muria mempunyai kemampuan untuk mendalang seperti ayahnya. Salah satu kisah pewayangan yang kerap dilakukan oleh Sunan Muria adalah Topo Ngeli.\n" +
//                    "\n" +
//                    "\tDi dalam kisah Topo Ngeli mempunyai tokoh utama yang bernama Dewa Ruci yang mana merupakan empu dari Kerajaan Majapahit. Dewa Ruci ini dikisahkan berbaur dengan masyarakat setempat, terlebih rakyat jelata. Dengan berbaur bersama dengan rakyat jelata, Dewa Ruci ini kemudian menjalin hubungan kekerabatan dan meniadakan adanya status sosial. Sebenarnya, beliau juga kerap menggelar pertunjukan wayang hasil dari gubahan ayahnya seperti Dewi Ruci, Semar Ambarang, Dewa Srani, Jamus Kalimasada, Begawan Ciptaning, dan masih banyak lagi. Ketika mendalang, unsur-unsur Islami akan beliau masukkan ke dalam pertunjukkan wayang tersebut. Dengan demikian, masyarakat yang menonton pertunjukkan dapat memperoleh pelajaran mengenai Agama Islam.\n" +
//                    "\n" +
//                    "5. Meninggalnya Sunan Muria\n" +
//                    "\tBelum ditemukan informasi yang terpercaya mengenai kapan meninggalnya Sunan Muria. Akan tetapi, beberapa data menyebutkan bahwa Sunan Muria meninggal dunia pada tahun 1560 M. Beliau dimakamkan di Desa Celo, Kecamatan Dawe, Kudus. Saat ini, tempat pemakamannya itu terletak di puncak Gunung Muria. Untuk bisa ke pemakaman tersebut, pengunjung harus mendaki ratusan anak tangga untuk bisa sampai ke kompleks makam.\n" +
//                    "\n" +
//                    "Peninggalan Sunan Muria\n" +
//                    "Sebagai salah satu sosok yang sangat berpengaruh, pastinya beliau mempunyai begitu banyak peninggalan. Berikut ini adalah beberapa peninggalan Sunan Muria, antara lain:\n" +
//                    "\n" +
//                    "1. Masjid di Puncak Gunung Muria\n" +
//                    "2. Situs Air Gentong Keramat\n" +
//                    "3. Parijoto\n" +
//                    "4. Pakis Haji", R.drawable.sunanmuria),
//            new WaliSongo("Sunan Bonang\n","Asal Usul Nama Sunan Bonang\n" +
//                    "\n" +
//                    "\tSunan Bonang sebenarnya bukan merupakan nama asli. Nama asli beliau adalah Raden Maulana Makdum Ibrahim. Penamaan Sunan Bonang ternyata ada asal usulnya. Raden Maulana Makdum Ibrahim yang suka berdakwah dengan menyisipkan unsur seni di dalamnya ini ternyata menciptakan sebuah alat musik tradisional yang berbentuk mirip dengan gong, hanya saja ukurannya kecil karena hanya seukuran piring saja.\n" +
//                    "\n" +
//                    "\tAlat musik tersebut kemudian dinamakan dengan nama alat musik bonang. Sekarang masyarakat lebih suka menyebutnya dengan nama gamelan Jawa. Awalnya, alat ini memiliki enam buah gong kecil yang diletakkan di atas bingkai kayu, tapi sekarang jumlahnya bisa lebih dari enam karena ada yang mencapai belasan. Dari sinilah beliau mendapatkan nama julukan sebagai Sunan Bonang.\n" +
//                    "\n" +
//                    "Berdakwah dengan Gamelan\n" +
//                    "\t\t\n" +
//                    "\tSunan Bonang berdakwah dengan menggunakan musik yang dialunkan lewat gamelan buatannya. Hal ini bukan tanpa alasan. Beliau memilih untuk berdakwah dengan musik supaya mudah diterima oleh masyarakat Jawa pada masa itu tanpa adanya paksaan. Perjalanan berdakwah beliau dimulai dari kota Kediri, Jawa Timur. Saat itu beliau mendirikan sebuah langgar atau musala yang berlokasi di pinggir Sungai Brantas, tepatnya di Desa Singkal.\n" +
//                    "\n" +
//                    "\tSetelah berdakwah di sana, Sunan Bonang lalu melanjutkan dakwahnya ke Demak, Jawa Tengah. Saat di Demak, beliau tinggal di Desa Bonang. Konon, beliau juga mendapat julukan sebagai Sunan Bonang karena lama bermukim di desa ini. Untuk berdakwah di Pulau Jawa tentunya tidaklah mudah karena pada masa itu masyarakat Jawa punya adat istiadat yang sangat kental dan kebanyakan masih memegang teguh unsur kejawen.\n" +
//                    "\n" +
//                    "\tTapi Sunan Bonang tidak mudah menyerah. Beliau melihat kalau masyarakat Jawa sangat tertarik dengan dunia seni sehingga dari sinilah muncul ide untuk membuat sebuah alat musik yang kemudian dinamakan sebagai alat musik bonang. Saat akan memulai dakwahnya, Sunan Bonang akan memainkan gamelan bonang tersebut sehingga keluar suara merdu dan bisa menarik perhatian banyak orang.Sambil memainkan alat musik, beliau akan menyanyikan tembang atau lagu yang di dalamnya berisi ajaran-ajaran Islam. Dari sinilah masyarakat setempat lambat laun mulai tertarik untuk mempelajari Islam.\n" +
//                    "\n" +
//                    "Selain dengan menggunakan gamelan tersebut, Sunan Bonang juga sering berdakwah dengan menggunakan wayang. Tentu saja di pertunjukan wayangnya tersebut akan disisipkan cerita dan ajaran Islami di dalamnya.\n" +
//                    "\n" +
//                    "Lagu Tombo Ati Diciptakan oleh Sunan Bonang\n" +
//                    "\n" +
//                    "\tTombo Ati adalah salah satu lagu tradisional Jawa yang ditulis sendiri oleh Sunan Bonang. Beliau menciptakan lagu ini adalah untuk berdakwah. Oleh karena itu di dalam liriknya terdapat banyak ajaran Islam yang diajarkan. Mulai dari ajaran melakukan shalat tahajud, membaca Al-Quran, berpuasa, hingga berdzikir di malam hari untuk menenangkan hati dan pikiran.\n" +
//                    "\n" +
//                    "Tombo Ati iku limo perkorone\n" +
//                    "\n" +
//                    "Kaping pisan moco Kuran lan maknane\n" +
//                    "\n" +
//                    "Kaping pindo sholat wengi lakonono\n" +
//                    "\n" +
//                    "Kaping telu wong kang soleh kumpulono\n" +
//                    "\n" +
//                    "Kaping papat wetengiro ingkang luwe\n" +
//                    "\n" +
//                    "Kaping limo zikir wengi ingkang suwe\n" +
//                    "\n" +
//                    "Salah sawijine sopo iso ngelakoni\n" +
//                    "\n" +
//                    "Mugi-mugi Gusti Allah nyembadani\n" +
//                    "\n" +
//                    "Karya Seni Lain dari Sunan Bonang\n" +
//                    "\n" +
//                    "\tSelain gamelan bonang dan lagu tombo ati, Sunan Bonang ternyata juga memiliki sebuah karya sastra yang berjudul Suluk Wujil. Karya sastra ini diakui sebagai salah satu karya sastra terbesar yang ada di Indonesia.\n" +
//                    "\n" +
//                    "\tHal ini dikarenakan dalam karya sastra ini terdapat banyak pesan tentang kehidupan antar manusia, kehidupan budaya yang ada di Jawa serta Indonesia, dan pastinya kehidupan beragama. Suluk Wujil ini dibuat antara abad ke-15 hingga 16. Uniknya, karya sastra ini berupa tembang atau lirik lagu", R.drawable.sunanbonang),
//            new WaliSongo("Sunan Kalijaga\n","Sunan Kalijaga, nama aslinya Raden Mas Said, adalah salah satu dari sembilan wali yang dianggap sebagai penyebar Islam di Jawa. Berikut adalah sejarah singkat tentang Sunan Kalijaga. Nama Asli Sunan Kalijaga lahir dengan nama Raden Mas Said. Dia berasal dari kalangan bangsawan Jawa.Konversi ke Islam Awalnya, Raden Mas Said bukan seorang Muslim. Namun, setelah berjumpa dengan Sunan Bonang, salah satu wali lainnya, dia memeluk Islam dan mengganti namanya menjadi Raden Mas Said atau Sunan Kalijaga.\n" +
//                    "\n" +
//                    "Dakwah: Sunan Kalijaga menjadi seorang ulama yang berperan penting dalam menyebarkan agama Islam di Jawa Tengah. Dia menggunakan berbagai cara untuk melakukan dakwah, termasuk seni, musik, dan tari, yang dikenal sebagai \"wayang kulit.\"\n" +
//                    "\n" +
//                    "Wayang Kulit: Salah satu kontribusi terbesarnya adalah penggunaan wayang kulit sebagai alat untuk mengajarkan nilai-nilai Islam kepada masyarakat. Wayang kulit merupakan salah satu bentuk teater tradisional Jawa yang digunakan untuk menceritakan kisah-kisah epik, dan Sunan Kalijaga mengubahnya menjadi alat dakwah Islam.\n" +
//                    "\n" +
//                    "Peninggalan: Sunan Kalijaga meninggalkan berbagai makam, masjid, dan pesantren di berbagai wilayah Jawa Tengah. Salah satu makamnya yang terkenal adalah Makam Sunan Kalijaga di Demak, Jawa Tengah.\n" +
//                    "\n" +
//                    "Pengaruh: Sunan Kalijaga dikenal sebagai tokoh yang menciptakan harmoni antara budaya Jawa dan nilai-nilai Islam. Dia memainkan peran penting dalam menyatukan elemen-elemen kebudayaan Jawa dengan ajaran Islam, dan ini memengaruhi perkembangan seni, musik, dan kehidupan sosial di Jawa.\n" +
//                    "\n" +
//                    "Sunan Kalijaga adalah salah satu wali yang paling dihormati dan diingat dalam sejarah Islam di Jawa. Pencapaiannya dalam menggabungkan budaya lokal dengan Islam serta penggunaan seni dan wayang kulit dalam dakwahnya terus memengaruhi masyarakat Jawa hingga saat ini.",R.drawable.sunankalijaga),
//            new WaliSongo("Sunan Giri\n", "Sunan Giri, yang nama aslinya adalah Raden Paku, adalah seorang tokoh penting dalam sejarah penyebaran Islam di Jawa, Indonesia. Berikut adalah sejarah singkat tentang Sunan Giri:\n" +
//                    "\n" +
//                    "Nama Asli: Sunan Giri lahir dengan nama Raden Paku. Dia adalah putra dari Sunan Ampel, salah satu dari sembilan wali yang dianggap sebagai penyebar Islam di Jawa.\n" +
//                    "\n" +
//                    "Pendidikan dan Pengajaran: Sunan Giri menerima pendidikan agama yang tinggi dari ayahnya, Sunan Ampel, dan kemudian mengembangkan pemahaman Islam yang mendalam. Dia juga mengajar ajaran Islam kepada masyarakat dan memainkan peran penting dalam menyebarkan agama Islam di wilayah Jawa Timur.\n" +
//                    "\n" +
//                    "Perlawanan Terhadap Portugis: Salah satu momen penting dalam sejarah Sunan Giri adalah perlawanannya terhadap penjajah Portugis yang berusaha menguasai wilayah Jawa Timur pada abad ke-16. Sunan Giri dan pengikutnya berjuang melawan penjajah Portugis untuk mempertahankan kemerdekaan dan kebebasan beragama.\n" +
//                    "\n" +
//                    "Peninggalan: Sunan Giri meninggalkan warisan berupa pesantren dan masjid. Pesantrennya, yaitu Pesantren Giri Kedaton, adalah salah satu pusat pendidikan Islam terkemuka di Jawa Timur dan terus berfungsi hingga saat ini. Masjid-masjid yang didirikan oleh Sunan Giri juga menjadi tempat penting bagi umat Islam untuk beribadah dan belajar.\n" +
//                    "\n" +
//                    "Sunan Giri adalah tokoh yang sangat dihormati dalam sejarah Islam di Jawa Timur dan berkontribusi besar dalam penyebaran dan pelestarian Islam di wilayah tersebut.\n" +
//                    "Cara Dakwah Sunan Giri:\n" +
//                    "\n" +
//                    "Pengajaran Agama: Sunan Giri mengajar ajaran Islam kepada masyarakat setempat. Dia memberikan pengajaran agama dan pemahaman Islam yang mendalam kepada pengikutnya dan penduduk sekitar.",R.drawable.sunangiri),
//            new WaliSongo("Sunan Gunung Jati\n", "Sunan Gunung Jati, yang nama aslinya adalah Syarif Hidayatullah, adalah seorang tokoh penting dalam sejarah penyebaran Islam di Jawa, Indonesia. Dia lahir pada tahun 1448 di Cirebon, Jawa Barat. Berikut adalah sejarah singkat tentangnya:\n" +
//                    "\n" +
//                    "Kelahiran: Sunan Gunung Jati lahir dengan nama Syarif Hidayatullah di Cirebon. Dia berasal dari keturunan Arab yang memiliki pengaruh kuat dalam Islam.\n" +
//                    "\n" +
//                    "Pendidikan: Dia mendapatkan pendidikan agama yang tinggi, dan seiring bertambahnya usia, dia mengembangkan pemahaman Islam yang mendalam.\n" +
//                    "\n" +
//                    "Penyebaran Islam: Sunan Gunung Jati adalah salah satu dari sembilan wali yang dianggap sebagai penyebar Islam di Jawa. Dia memainkan peran penting dalam menyebarkan ajaran Islam di wilayah Cirebon dan sekitarnya.\n" +
//                    "\n" +
//                    "Kerajaan Cirebon: Sunan Gunung Jati juga terlibat dalam pembentukan Kerajaan Cirebon. Dia berperan dalam mendirikan dan memantapkan pemerintahan Islam di wilayah tersebut.\n" +
//                    "\n" +
//                    "Makam: Makam Sunan Gunung Jati terletak di Astana Gunungjati, Cirebon, dan masih menjadi tempat yang dikunjungi oleh banyak umat Islam untuk berziarah.\n" +
//                    "\n" +
//                    "Sunan Gunung Jati adalah tokoh yang penting dalam sejarah Islam di Jawa Barat dan berkontribusi besar dalam pengembangan Islam di wilayah tersebut.\n" +
//                    "\n" +
//                    " Peninggalannya\n" +
//                    "Sunan Gunung Jati melakukan dakwah dengan berbagai cara untuk menyebarkan Islam di wilayah Cirebon dan sekitarnya. Berikut beberapa cara dakwahnya dan peninggalannya:\n" +
//                    "\n" +
//                    "Pengajaran dan Pendidikan: Sunan Gunung Jati memberikan pengajaran agama Islam kepada penduduk setempat. Dia mendirikan pesantren atau madrasah untuk memberikan pendidikan agama kepada masyarakat. Hal ini membantu menyebarkan ajaran Islam dan meningkatkan pemahaman agama di kalangan penduduk.\n" +
//                    "\n" +
//                    "Kepemimpinan Moral: Sunan Gunung Jati adalah seorang pemimpin yang memiliki integritas moral yang tinggi. Pemimpin yang baik adalah contoh yang baik, dan sikap moralnya yang kuat memengaruhi masyarakat untuk mengikuti nilai-nilai Islam.\n" +
//                    "\n" +
//                    "Pembangunan Masjid: Dia membangun masjid-masjid yang indah dan kokoh sebagai pusat aktivitas keagamaan. Salah satu masjid yang terkenal adalah Masjid Agung Sang Cipta Rasa di Cirebon.\n" +
//                    "\n" +
//                    "Pemberian Nama Islam: Sunan Gunung Jati juga berperan dalam memberikan nama-nama Islam kepada orang-orang yang baru masuk Islam. Ini adalah cara untuk mengidentifikasi diri mereka sebagai umat Islam.",R.drawable.gunungjati),
//            new WaliSongo("Sunan Drajat\n","\tSunan Drajat adalah salah satu dari sembilan wali yang terkenal dalam tradisi agama Islam di Jawa. Sunan Drajat memiliki nama asli Raden Syarifuddin atau Raden Qosim.Panggilan Sunan Drajat diberikan karena awalnya beliau memulai dakwah di Desa Drajat, Kecamatan Paciran, Kabupaten Lamongan.Awalnya, desa ini sangat gersang dan masyarakatnya bisa dikatakan sangat miskin.Lalu, Sunan Drajat menjadikan daerah tersebut subur dan makmur.Di Desa Drajat inilah, Sunan Drajat mendirikan sebuah pesantren bernama Dalem Duwur. Ia adalah salah seorang tokoh penyebar agama Islam di pulau Jawa, Indonesia, pada abad ke-16. Sunan Drajat merupakan cucu dari Sunan Ampel dan putra dari Sunan Bonang, dua figur penting dalam sejarah penyebaran Islam di Jawa.\n" +
//                    "\n" +
//                    "\tSunan Drajat dikenal karena perannya dalam menyebarkan ajaran Islam melalui pendekatan yang ramah dan toleran terhadap budaya Jawa. Ia juga dikenal sebagai seorang ulama dan sufi yang menganjurkan nilai-nilai spiritual dalam praktik keagamaan.Kisah hidup dan ajaran Sunan Drajat banyak diceritakan dalam legenda dan mitos Jawa, yang sering mencampurkan unsur-unsur mistis. Namun, ia tetap menjadi salah satu tokoh penting dalam sejarah Islam di Jawa dan memiliki banyak pengikut dan penyebar ajaran Islam di wilayah tersebut.\n" +
//                    "\n" +
//                    "Sunan Drajat, salah satu dari sembilan wali dalam tradisi Islam Jawa, dikenal karena cara berdakwahnya yang unik dan ajaran yang toleran. Berikut ini adalah sejarah singkat mengenai cara berdakwah dan peninggalan Sunan Drajat:\n" +
//                    "\n" +
//                    "1.Pendekatan Budaya Jawa: Sunan Drajat menggunakan pendekatan yang ramah terhadap budaya Jawa dalam berdakwah. Ia memahami budaya dan tradisi lokal, sehingga pesan Islamnya dapat diterima dengan baik oleh masyarakat Jawa. Ia menggabungkan ajaran Islam dengan nilai-nilai lokal tanpa menghilangkan esensi agama.\n" +
//                    "\n" +
//                    "2.Pendidikan dan Sufisme: Sunan Drajat adalah seorang ulama dan sufi yang mengajarkan nilai-nilai spiritual dalam Islam. Ia mempromosikan praktik-praktik sufi seperti dzikir dan meditasi sebagai cara untuk mendekatkan diri kepada Allah. Pendidikannya yang luas dan pemahaman mendalam tentang ajaran Islam membuatnya menjadi pemimpin spiritual yang dihormati.\n" +
//                    "\n" +
//                    "3.Peninggalan Arsitektur: Sunan Drajat dikenal atas pembangunan masjid-masjid dan pondok-pondok pesantren di berbagai wilayah di Jawa Timur. Salah satu peninggalan terkenalnya adalah Masjid Sunan Drajat di daerah Paciran, Lamongan, yang menjadi pusat aktivitas keagamaan dan pendidikan Islam.\n" +
//                    "\n" +
//                    "4.Warisan Karya Sastra: Sunan Drajat juga dikenal sebagai seorang penyair dan penulis. Ia meninggalkan karya-karya sastra, termasuk syair-syair berbahasa Jawa, yang berisi pesan-pesan agama dan nasihat moral. Karya-karyanya ini tetap menjadi bahan bacaan penting dalam tradisi Islam Jawa.\n" +
//                    "\n" +
//                    "5.Pengaruh dalam Islam Jawa: Sunan Drajat memiliki pengaruh besar dalam perkembangan Islam di Jawa Timur dan Jawa secara keseluruhan. Ajarannya yang inklusif dan pendekatan yang lembut terhadap budaya Jawa membantu menyebarkan Islam dengan damai dan memperkuat nilai-nilai agama di wilayah tersebut.\n" +
//                    "\n" +
//                    "Sunan Drajat merupakan salah satu tokoh yang berperan penting dalam sejarah Islam di Jawa dan meninggalkan warisan berupa ajaran agama, pendidikan, dan budaya yang masih relevan hingga saat ini.\n" +
//                    "\n" +
//                    "Ajaran Pepali Pitu dari Sunan Drajat Sebagai Pijakan Hidup Sehari-hari\n" +
//                    "tak hanya ajaran catur piwulang yang diajarkan oleh Sunan Drajat, tetapi juga ada ajaran pepali pitu yang juga beliau ajarkan.\n" +
//                    "\n" +
//                    "Ajaran pepali pitu adalah filosofi Sunan Drajat yang dijadikan sebagai pijakan dalam kehidupan sehari-hari.\n" +
//                    "\n" +
//                    "‘Memangun resep tyasing sasama’ yang memiliki artian membuat senang orang lain.\n" +
//                    "‘Jroning suku kudi eling lan waspada’ yang artinya adalah di dalam suasana riang, kita tetap harus selalu ingat kepada Tuhan dan bersikap waspada.\n" +
//                    "‘Laksmitaning subrata tan nyipta marang pringgabayaning lampah’ yang memiliki arti kalau dalam perjalanan untuk mencapai cita-cita yang luhur, kita harus pantang menyerah dan jangan menghiraukan halangan serta rintangan yang ada.\n" +
//                    "‘Meper hardaning pancadriya’ yang artinya kita harus selalu menekan hawa nafsu duniawi.\n" +
//                    "‘Heneng-hening-henung’ yang memiliki artiannya adalah dalam diam akan dicapai keheningan dan dalam hening akan dicapai jalan kebebasan yang mulia.\n" +
//                    "‘Mulya guna panca waktu’ yang artinya adalah suatu kebahagiaan lahir batin yang hanya bisa dicapai dengan salat lima waktu.\n" +
//                    "‘Menehana teken marang wong kang wuta. Menehana mangan marang wong kang luwe. Menehana busana marang wong kang wuda. Menehana ngiyup marang wong kang kodanan.’ yang artinya adalah memberikan tongkat kepada orang buta, memberikan makan kepada orang lapar, memberikan pakaian kepada orang telanjang, dan memberikan tempat berteduh untuk orang yang kehujanan.\n" +
//                    "Pada poin ketujuh, ajaran catur piwulang dimasukkan untuk melengkapi ajaran pepali pitu.\n" +
//                    "\n" +
//                    "Ajaran pepali pitu ini bisa kita jumpai tertera di anak tangga yang ada di tataran komplek Makam Sunan Drajat." ,R.drawable.sunandrajat),
//            new WaliSongo("Sunan Gresik\n","Sunan Gresik memiliki nama asli Syekh Maulana Malik Ibrahim. Sebutan lain untuk ayah Sunan Ampel adalah Maulana Maghribi. Namun, lebih akrab disapanya adalah Sunan Gresik karena ia berdakwah di wilayah Gresik, Jawa Timur.Sunan Gresik berdakwah untuk masyarakat di sekitar pelabuhan yang mayoritas memeluk agama Hindu dan Buddha. Cara dakwahnya yang mudah dipahami menarik simpati masyarakat untuk mengenal dan memeluk Islam. Bahkan, Raja Brawijaya memberikan kepercayaan kepada Sunan Gresik untuk menyebarkan Islam di Jawa. Oleh Raja Majapahit itu, Sunan Gresik juga diangkat sebagai Syahbandar atau kepala pelabuhan.\n" +
//                    "\n" +
//                    "\tUntuk memudahkan dalam penyebaran agama Islam, Sunan Gresik mendirikan pesantren di Desa Sembalo, Kecamatan Manyar, Kabupaten Gresik. Pesantren ini menjadi pusat pembelajaran agama Islam di masa itu. Selain mendirikan pesantren, Sunan Gresik juga membangun masjid Pesucinan. Konon, masjid ini merupakan masjid tertua yang ada di Pulau Jawa.\n" +
//                    "\n" +
//                    "Strategi Dakwah Sunan Gresik\n" +
//                    "\n" +
//                    "\tSebagai wali yang pertama menyebarkan agama Islam di Jawa, Sunan Gresik sangat cerdas dalam cara dakwahnya. Bapak Sunan Ampel ini sukses menarik simpati masyarakat Jawa untuk belajar Islam. Banyak yang awalnya beragama Hindu dan Budha kemudian mengucapkan dua kalimat syahadat. Kesuksesan cara dakwah Sunan Gresik dapat dilihat dari jumlah pemeluk agama Islam yang terus bertambah. \n" +
//                    "\n" +
//                    "\tSelain dikenal sebagai seorang wali yang menyebarkan Islam, kakek Sunan Bonang dan Sunan Drajat ini juga menjadi seorang tabib. Ia banyak mengobati masyarakat terutama dari kalangan menengah ke bawah secara gratis. Sunan Gresik memanfaatkan kemampuan mengobati orang itu sebagai strategi berdakwah. Nilai-nilai yang mencerminkan Islam ia terapkan dalam praktik pengobatan ini. Dalam pengobatannya, Sunan Gresik tak membeda-bedakan golongan masyarakat. Golongan masyarakat kelas atas, tengah, maupun bawah di mata Sunan Gresik adalah sama. Inilah yang disukai oleh masyarakat. \n" +
//                    "\n" +
//                    "\tKeahlian mengobati orang yang sakit juga terdengar hingga telinga sang raja Majapahit. Akhirnya Sunan Gresik diundang untuk mengobati istri raja yang sedang sakit. Bukan hanya mengobati orang yang sakit, Sunan Gresik juga gemar berdagang dan bertani. Ia mengajarkan masyarakat Jawa bagaimana cara berdagang yang baik dan benar. Kemudian bagaimana cara bertani dan bercocok tanam yang bisa mendapatkan hasil panen maksimal. Tentu saja Sunan Gresik memberikan ilmu-ilmu tersebut secara gratis.Dengan menerapkan nilai-nilai keislaman dalam kehidupan pribadinya, banyak masyarakat yang tertarik dengan Islam. Akhirnya mereka berbondong-bondong untuk mengucapkan dua kalimat syahadat dan memeluk agama Islam tanpa ada paksaan.\n" +
//                    "\n" +
//                    "Makam Sunan Gresik Ramai Peziarah\n" +
//                    "\n" +
//                    "\tSunan Gresik meninggal pada Senin, 12 Rabbiul Awwal 822 H atau tepat di tahun 1419 M. Tanggal tersebut kemudian diperingati sebagai haul Sunan Gresik yang setiap tahunnya diikuti jemaah lokal maupun luar daerah dari berbagai penjuru. Sunan Gresik dimakamkan di Jalan Malik Ibrahim di Desa Gapura Sukolilo. Jaraknya sekitar 200 m dari Alun-alun Gresik. Akses ke makam Sunan Gresik mudah dijangkau dengan transportasi umum. \n" +
//                    "\n" +
//                    "\tMakam Sunan Gresik sering diziarahi dan menjadi salah satu destinasi wisata religi di Gresik. Makam Sunan Gresik yang bangunannya punya ciri khas ini dikelilingi oleh pemakaman keluarga dan umum. Termasuk salah satunya adalah makam Bupati Gresik pertama yaitu Raden Pusponegoro." ,R.drawable.sunangresik),
//            new WaliSongo("Sunan Kudus\n", "Asal-usul Sunan Kudus\n" +
//                    "\tSunan Kudus memiliki nama asli dan lengkap, Sayyid Ja’far Shadiq Azmatkhan. Nama Ja’far Shadiq diambil dari nama datuknya yaitu Ja’far ash-Shadiq bin Muhammad al-Baqir bin Ali bin Husain bin Ali bin Abi Thalib yang beristerikan Fatimah az-Zahra binti Muhammad Saw. Menurut Agus Sunyoto budayawan Nahdlatul Ulama’ (NU), dalam karyanya Atlas Walisongo (2017) dengan mengutip Babad Tanah Jawi dan Naskah Derajad menjelaskan bahwa Raden Ja’far Shodiq (Sunan Kudus) merupakan putra dari Sunan Ngudung atau Usman Haji dan Syarifah Ruhil atau Dewi Ruhil yang bergelar Nyai Anom Manyuran binti Nyai Ageng Melaka binti Sunan Ampel\n" +
//                    "\n" +
//                    "\tRaden Usman Haji sendiri merupakan putra dari Ali Murtadho kakak dari Sunan Ampel. Kemudian Sunan Ampel dan Ali Murtadho (kakek Sunan Kudus) merupakan putra dari Syaikh Ibrahim Samarkand, seorang ulama’ dari Asia Tengah yang menikah dengan puteri kerajaan Champa, Vietnam. Ketika Syaikh Ibrahim Samarkandi pergi ke tanah Jawa untuk menyebarkan agama Islam, kedua anaknya (Sunan Ampel dan Ali Murtadho) tersebut dibawa. Kedua puteranya tersebut juga menyebarkan ajaran Islam, Sunan Ampel menjadi wali besar dan Ali Murtadho juga melahirkan keturunan seorang ulama besar’ bernama Usman Haji, yang kemudian melahirkan putra bernama Sunan Kudus.\n" +
//                    "\n" +
//                    "\tDikisahkan, Raden Usman Haji (ayah Sunan Kudus) oleh Sunan Ampel dijadikan imam di daerah Jipang, Panolan, Dusun Ngudung. Kemudian, Usman Haji melakukan semedi (berapa) di Gunung Jambangan selama tiga bulan.Dari sanalah kemudian Usman Haji mengalami pengalaman spiritual dan menjadi wali. Nama Usman Haji oleh masyarakat sekitar sana kemudian diberikan gelar sebagai Sunan Ngudung, sebutan untuk wali yang tinggal di daerah Ngudung.\n" +
//                    "\n" +
//                    "Silsilah Sunan Kudus\n" +
//                    "Sunan Kudus adalah keturunan ke-24 dari Nabi Muhammad Saw, berikut adalah runtutannya:\n" +
//                    "\n" +
//                    "Sunan Kudus bin\n" +
//                    "Sunan Ngudung bin\n" +
//                    "Fadhal Ali Murtadha bin\n" +
//                    "Ibrahim Zainuddin Al-Akbar bin\n" +
//                    "Jamaluddin Al-Husain bin\n" +
//                    "Ahmad Jalaluddin bin\n" +
//                    "Abdillah bin\n" +
//                    "Abdul Malik Azmatkhan bin\n" +
//                    "Alwi Ammil Faqih bin\n" +
//                    "Muhammad Shahib Mirbath bin\n" +
//                    "Ali Khali’ Qasam bin\n" +
//                    "Alwi bin\n" +
//                    "Muhammad bin\n" +
//                    "Alwi bin\n" +
//                    "Ubaidillah bin\n" +
//                    "Ahmad Al-Muhajir bin\n" +
//                    "Isa bin\n" +
//                    "Muhammad bin\n" +
//                    "Ali Al-Uraidhi bin\n" +
//                    "Ja’far Shadiq bin\n" +
//                    "Muhammad Al-Baqir bin\n" +
//                    "Ali Zainal Abidin bin\n" +
//                    "Al-Husain bin\n" +
//                    "Ali bin Abi Thalid dan Sayyidah Fathimah Az-Zahra binti\n" +
//                    "Nabi Muhammad Rasulullah\n" +
//                    "\n" +
//                    "Guru-gurunya\n" +
//                    "\n" +
//                    "\tSelain belajar agama kepada Raden Usman Haji ayahnya sendiri, Ja’far Shodiq juga belajar kepada beberapa ulama terkenal seperti Kiai Telingsing, Ki Ageng Ngerang dan Sunan Ampel kakerknya. Kiai Telingsing naman aslinya adalah Ling Sing, beliau merupakan seorang ulama dari negeri Cina yang dahulu datang ke Tanah Jawa bersama Laksamana jenderal Cheng Hoo. Dalam sejarah dikatakan, bahwa jenderal Cheng Hoo yang beragama Islam itu datang ke Jawa untuk menyebarkan agama Islam melalui perdagangan.\n" +
//                    "\n" +
//                    "\tDi jawa, The Ling Sing kemudian dipanggil dengan sebutan Telingsing. Beliau tinggal di sebuah daerah yang terletak diantara sungai Tanggulangin dan sungai Juwana. Disana Kiai Telingsing tidak hanya mengajarkan Islam, namun juga mengajarkan kepada penduduk seni ukir yang indah. Banyak yang datang berguru seni kepada Kiai Telingsing, termasuk Sunan Kudus itu sendiri. Dengan belajar kepada Kiai Telingsing yang berasal dari negeri Tirai Bambu itu, Raden Ja’far Shodiq sedikit banyak mewarisi bagian dari sifat positif masyarakat Cina yaitu ketekunan dan kedisiplinan dalam berjuang. Hal ini berpengaruh besar bagi kehidupan dakwah Sunan Kudus dimasa mendatang yaitu ketika menghadapi masyarakat Jawa yang kebanyakan dulu masih beragama Hindu dan Budha.\n" +
//                    "\n" +
//                    "Metode Dakwah yang Luwes\n" +
//                    "Strategi Pendekatan kepada Masyarakat\n" +
//                    "Sunan Kudus termasuk wali yang sangat toleran dan juga pendukung gagasan, Sunan Bonang dan Sunan Kalijaga yang menerapkan strategi dakwah kepada masyarakat secara luwes sebagaimana berikut :\n" +
//                    "\n" +
//                    "Membiarkan dulu adat istiadat, budaya dan kepercayaan lama yang sukar dirubah. Mereka sepakat untuk tidak mempergunakan jalan kekerasan atau radikal dalam menghadapi kondisi masyarakat yang demikian.\n" +
//                    "Budaya dan Adat yang tidak sesuai dengan ajaran Islam namun mudah dirubah maka segera dihilangkan.\n" +
//                    "Tut Wuri Handayani, artinya mengikuti dari belakang terhadap perilaku dan adat rakyat. Namun diusahakan untuk dapat mempengaruhi sedikit demi sedikit dengan menerapkan prinsip Tut Wuri Hangiseni, artinya mengikuti dari belakang sambil mengisi ajaran agama Islam.\n" +
//                    "Menghindarkan konfrontasi secara langsung atau secara keras dalam dakwah menyiarkan agama Islam. Prinsipnya mengambil ikan tetapi tidak mengeruhkan airnya.\n" +
//                    "\n" +
//                    "Strategi dakwah seperti ini diterapkan oleh Sunan Kalijaga, Sunan Bonang, Sunan Muria, Sunan Kudus dan Sunan Gunung Jati. Karena siasat mereka dalam berdakwah berbeda dengan garis yang ditetapkan oleh Sunan Ampel, itu sebabnya mereka kemudian disebut kaum Abangan atau Aliran Tuban. Sedang metode Sunan Ampel yang didukung Sunan Giri dan Sunan Drajad kemudain disebut sebagai Kaum Putihan atau Aliran Giri.\n" +
//                    "\n" +
//                    "Namun atas inisiatif Sunan Kalijaga, kedua pendapat yang berbeda itu pada akhinya dapat dikompromikan dan dapat menjadikan masyarakat islam yang baik.\n" +
//                    "\n" +
//                    "Merangkul Masyarakat Hindu\n" +
//                    "Dahulu masyarakat Kudus masih banyak yang beragama Hindu dan Budha dan mengajak mereka masuk agama Islam tentu bukanlah hal yang mudah. Apalagi tidak sedikit dari mereka yang masih memegang teguh dan memeluk dengan kuat kepercayaan lama. Dalam masyarakat seperti itulah Sunan Kudus harus berjuang menegakkan agama Islam.\n" +
//                    "\n" +
//                    "Dikisahkan pada suatu hari Sunan Kudus membeli seekor sapi (dalam riwayat lain disebut Kebo Gumarang). Sapi tersebut berasal dari Hindia yang dibawa para pedagang Asing dari kapal besar. Sapi itu kemudian diikat dihalaman rumah Sunan Kudus.\n" +
//                    "\n" +
//                    "Masyarakat Kudus yang kebanyakan beragama Hindu lantas terheran-heran, ingin tahu apa yang akan dilakukan Sunan Kudus terhadap sapi tersebut. Dalam pandangan agama Hindu Sapi adalah hewan suci yang menjadi kendaraan para dewa. Bagi mereka menyembelih sapi merupakan perbuatan dosa yang dikutuk para dewa.\n" +
//                    "\n" +
//                    "Lalu apa yang akan dilakukan Sunan Kudus? Apakah sang Sunan hendak menyembelih sapi dihadapan para rakyat yang kebanyakan justru memujanya dan menganggap binatang itu keramat? Itu berarti Sunan Kudus melukai hati rakyatnya sendiri dan bisa saja terjadi konflik.\n" +
//                    "\n" +
//                    "Tidak lama kemudian halaman rumah Sunan Kudus dibanjiri rakyat, baik yang beragama Islam maupun Budha. Setelah yang datang bertambah banyak, Sunan Kudus kemudian keluar dari dalam rumahnya.\n" +
//                    "\n" +
//                    "“Sedulur-sedulur yang saya hormati, segenap sanak kadang yang saya cintai”, Sunan Kudus membuka suara. “Saya melarang saudara-saudara menyakiti apalagi menyembelih sapi. Sebab diwaktu saya masih kecil, saya pernah mengalami saat yang berbahaya, hampir mati kehausan lalu seekor sapi datang menyusui saya.”\n" +
//                    "\n" +
//                    "“Demi rasa hormat saya kepada jenis hewan yang pernah menolong saya, maka dengan ini saya melarang penduduk Kudus menyakiti atau menyembelih sapi.”\n" +
//                    "\n" +
//                    "Kontan para penduduk terpesona mendengar cerita itu. Mereka yang masih beragama Hindu terkagum-kagum dan menyangka Ja’far Shadiq itu adalah titisan dewa Wisnu, maka mereka pun bersedia mendengarkan ceramahnya. Sunan kudus kemudian melanjutkan,\n" +
//                    "\n" +
//                    "“Salah satu diantara surat-surat dalam Al-Qur’an yaitu surat yang kedua dinamakan Surat Sapi atau dalam bahasa Arabnya Al-Baqarah.” kata Sunan Kudus.\n" +
//                    "\n" +
//                    "Masyarakat semakin tertarik. Kok ada sapi di dalam Al-Qur’an? Mereka kemudian menjadi ingin tahu lebih banyak dan untuk itulah mereka harus sering-sering datang mendengarkan keterangan Sunan Kudus. Maka, sesudah simpati itu berhasil diraih akan memudahkan jalan untuk mengajak masyarakat berduyun-duyun masuk agama Islam.\n" +
//                    "\n" +
//                    "Bentuk masjid yang dibuat Sunan Kudus pun tak jauh bedanya dengan pura dan candi-candi milik orang Hindu. Contohnya kita bisa melihat menara Kudus, yang hingga sekarang dikagumi orang di seluruh dunia karena keanehannya.\n" +
//                    "\n" +
//                    "Dengan bentuknya yang mirip candi tersebut orang-orang Hindu akhirnya merasa akrab dan tidak takut atau segan masuk ke dalam masjid guna mendengarkan ceramah dan nasehat dari Sunan Kudus.\n" +
//                    "\n" +
//                    "Merangkul Masyarakat Budha\n" +
//                    "Sesudah berhasil menarik umat Hindu kedalam agama Islam dengan sikap toleransi yang tinggi, kini Sunan Kudus bermaksud menjaring umat Budha. Caranya memang tidak mudah, harus kreatif dan tidak bersifat memaksa.\n" +
//                    "\n" +
//                    "Sesudah masjid berdiri, beliau lalu membuat padasan atau tempat wudhu dengan pancuran yang berjumlah delapan. Masing-masing pancuran diberi arca kepala kebo gumarang diatasnya. Hal ini disesuaikan dengan ajaran Budha, “Jalan berlipat delapan” atau Sanghika Marga” yaitu:\n" +
//                    "\n" +
//                    "1. Harus memiliki pengetahuan yang benar\n" +
//                    "2. Mengambil keputusan yang benar\n" +
//                    "3. Berkata yang benar\n" +
//                    "4. Hidup dengan cara yang benar\n" +
//                    "5. Bekerja dengan benar\n" +
//                    "6. Beribadah dengan benar\n" +
//                    "7. Dan menghayati agama dengan benar.\n" +
//                    "\n" +
//                    "Strategi itu pun membuahkan hasil, banyak umat Budha yang penasaran. Sehingga mereka berdatangan ke masjid untuk mendengarkan keterangan Sunan Kudus.\n" +
//                    "\n" +
//                    "Selamatan Mitoni\n" +
//                    "Didalam cerita tutur disebutkan bahwa Sunan Kudus itu pada suatu ketika pernah gagal mengumpulkan rakyat yang masih berpegang teguh pada adat istiadat lama.\n" +
//                    "\n" +
//                    "Seperti diketahui, rakyat jawa banyak melakukan adat istiadat yang aneh, yang kadang kala bertentangan dengan ajaran Islam, misalnnya berkirim sesaji dikuburan untuk menunjukkan bela sungkawa atau berduka cita atas meninggalnya salah seorang anggota keluarga, selamatan neloni, mitoni dan lain-lain.\n" +
//                    "\n" +
//                    "Sunan Kudus sangat memperhatikan upacara-upacara ritual tersebut dan berusaha sebaik-baiknya untuk merubah atau mengarahkannya dalam bentuk yang Islami. Cara ini juga dilakukan oleh Sunan Kalijaga dan Sunan Muria.\n" +
//                    "\n" +
//                    "Contohnya, dahulu bila seorang istri orang jawa hamil tiga bulan maka akan dilakukan acara selamatan yang disebut mitoni sembari minta kepada dewa bahwa bila anaknya lahir supaya tampan seperti Arjuna, jika anaknya perempuan supaya cantik seperti Dewi Ratih.\n" +
//                    "\n" +
//                    "Sunan Kudus tidak menentang adat tersebut secara keras melainkan diarahkan dalam bentuk Islami. Acara selataman boleh terus dilakukan tapi niatnya bukan sekedar kirim sesaji kepada para dewa. Melainkan diganti dengan bersedekah kepada penduduk setempat dan sesaji yang dihidangkan boleh dibawa pulang.\n" +
//                    "\n" +
//                    "Sedangkan permintaannya langsung kepada Allah dengan harapan anaknya lahir laki-laki akan berwajah rupawan seperti nabi Yusuf, dan bila perempuan seperti Siti Maryam ibunda Nabi Isa. Untuk itu orang tua harus sering membaca surat Yusuf dan surat Maryam dalam Al-Qur’an.\n" +
//                    "\n" +
//                    "Kemudian, sebelum acara selamatan dilaksanakan diadakanlah pembacaan Layang Ambiya atau sejarah para Nabi. Biasanya yang dibaca adalah bab tetang Nabi Yusuf. Hingga kini acara pembacaan Layang Ambiya yang berbentuk tembang Asmarandana, Pucung dll itu masih hidup di kalangan masyarakat pedesaan.\n" +
//                    "\n" +
//                    "Namun ternyata, ketika pertama kali melaksanakan gagasannya, Sunan Kudus pernah gagal mengundang seluruh masyarakat baik yang Islam, Hindu dan Budha ke dalam masjid. Dikisahkan dalam undangan disebutkan hajat Sunan Kudus hendak Mitoni dan bersedekah atas kehamilan sang isteri yang telah tiga bulan.\n" +
//                    "\n" +
//                    "Sebelum masuk mesjid, massyarakatt harus membasuh kaki dan tangannya dikolam yang sudah disediakan. Dikarenakan harus membasuh tangan dan kaki inilah banyak rakyat yang tidak mau dan enggan datang, terutama dikalangan Hindu dan Budha.\n" +
//                    "\n" +
//                    "Inilah kesalahan Sunan Kudus. Beliau awalnya terlalu mementingkan pengenalan syariat berwudhu kepada masyarakat, sehinggga akibatnya mereka malah menjauh. Karena iman atau tauhid mereka belum terbina.\n" +
//                    "\n" +
//                    "Maka pada kesempatan lain, Sunan Kudus mengundang masyarakat lagi dan kali ini tidak usah membasuh tangan dan kakinya waktu masuk masjid. Hasilnya masyarakat berbondong-bondong memenuhi undangan tersebut.\n" +
//                    "\n" +
//                    "Disaat inilah Sunan Kudus menyisipkan bab keimanan dalam agama Islam secara halus dan menyenangkan masyarakat. Caranya menyampaikan materi cukup cerdik, ketika mereka tengah antusias mendengarkan keterangan sunan Kudus, karena waktu sudah terlalu lama dan dikuatirkan mereka jenuh, beliau mengakhiri ceramahnya.\n" +
//                    "\n" +
//                    "Cara tersebut kadang mengecewakan, namun disitulah letak segi positipnya, rakyat jadi ingin tahu kelanjutan ceramahnya. Dan pada kesempatan lain mereka datang lagi ke mesjid, baik dengan undangan maupun tidak.\n" +
//                    "\n" +
//                    "Karena keingintahuan mereka demikian besar akhirnya tak peduli lagi pada syarat yang diajukan Sunan Kudus yaitu membasuh kaki dan tangannya lebih dahulu, yang lama-lama menjadi kebiasaan untuk berwudhu. Dengan demikian beliau berhasil menebus kesalahannya dimasa lalu. Rakyat pun menaruh simpati dan menghormatinya.\n" +
//                    "\n" +
//                    "Cara-cara yang ditempuh Sunan Kudus dalam mengislamkan masyarakat cukup banyak. Baik secara langsung melalui ceramah agama, adu kesaktian dan melalui kesenian. Beliaulah yang pertama kali menciptakan tembang Mijil dan Maskumambang yang didalamnya disisipkan ajaran-ajaran agama Islam.\n" +
//                    "\n" +
//                    "Peninggalan Sunan Kudus\n" +
//                    "Tidak hanya mengajarkan agama Islam, Sunan Kudus meninggalkan bukti sejarah yang sampai saat ini masih dirawat oleh masyarakat. Adapun beberapa peninggalannya antara lain :\n" +
//                    "\n" +
//                    "1. Masjid dan Menara Kudus\n" +
//                    "\n" +
//                    "Disebut juga Masjid Al Manar atau nama resminya Masjid Al Aqsa Manarat Qudus. Bangunan Masjid dengan gaya arsitektur Islam, Hindu, dan Budha ini memiliki keunikan dan keindahan sehingga menunjukkan terjadinya proses akulturasi.\n" +
//                    "\n" +
//                    "Masjid yang didirikan pada tahun 1549 M ini ramai dikunjungi masyarakat untuk beribadah serta ziarah ke makam Sunan. Masjid ini juga menjadi pusat keramaian saat festival Dhandhangan dalam menyambut bulan Ramadhan.\n" +
//                    "\n" +
//                    "2. Keris Cintoko\n" +
//                    "\n" +
//                    "Pusaka ini merupakan salah satu peninggalan sejarah yang masih dirawat sampai sekarang. Terdapat ritual rutin setiap tahun usai Idul Adha yaitu menjamas atau memandikan keris tersebut. Acara ini adalah suatu rangkaian sakral wujud penghormatan pada peninggalan Sunan Kudus.\n" +
//                    "\n" +
//                    "3. Dua Tombak Sunan Kudus\n" +
//                    "\n" +
//                    "Berama dengan Keris Cintoko, dua tombak ini juga merupakan peninggalan yang masih dilestarikan hingga sekarang. Upacara tradisi yang sudah berusia ratusan tahun dilaksanakan di dekat pintu makam Sunan. Selain menjaga pusaka peninggalannya, acara ini juga bertujuan untuk mengingat nilai yang terkandung didalamnya yaitu kebijaksanaan dan kekuasaan (Dapur Panimbal).\n" +
//                    "\n" +
//                    "4. Tembang Asmarandana\n" +
//                    "\n" +
//                    "Melalui tembang Asmarandana ini Sunan Kudus mengajarkan agama Islam dengan memasukkan lirik yang terkandung didalamnya. Sehingga dengan mudah diterima baik oleh masyarakat Hindu Budha saat itu.\n" +
//                    "\n" +
//                    "5. Budaya Kurban Non Sapi\n" +
//                    "\n" +
//                    "Sunan Kudus meminta kepada masyarakat untuk tidak kurban menyembelih hewan sapi saat Idul Adha. Tujuan yaitu untuk menghormati masyarakat Hindu, sehingga mereka mengganti hewan kurban dengan memotong kerbau. Kepercayaan ini oleh masyarakat masih dianut sampai sekarang.\n" +
//                    "\n" +
//                    "Wafatnya Sunan Kudus\n" +
//                    "Sunan Kudus wafat sekitar tahun 1550 M pada saat menjadi Imam sholat subuh di Masjid Menara Kudus dalam posisi sujud. Beliau kemudian di makamkan di lingkungan masjid tersebut. Sampai sekarang makam beliau ramai dikunjungi masyarkat untuk ziarah atau mendoakan.\n" +
//                    "\n" +
//                    "Beliaulah salah satu tokoh penting dalam masyarakat Islam, menjadi panutan dan masih dikenang sampai sekarang. Cara dakwahnya yang penuh toleransi menjadikan Sunan Kudus dengan mudah diterima oleh masyarakat.",R.drawable.kudus)
//
//);

    @NonNull
    @Override
    public WalisongoAdapter.WalisongoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
        return new WalisongoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WalisongoViewHolder holder, int position) {
        WaliSongo current = waliSongos.get(position);
        holder.nama.setText(current.getNama());
//        holder.gambarWali.setImageResource(current.getGambarWali());
        holder.containerView.setTag(current);
    }

    @Override
    public int getItemCount() {
        return waliSongos.size();
    }
}
