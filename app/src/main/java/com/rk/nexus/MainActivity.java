package com.rk.nexus;
import android.app.*;import android.content.*;import android.graphics.*;import android.os.*;import android.view.*;import android.widget.*;
import java.text.*;import java.util.*;
public class MainActivity extends Activity{
TextView clock;
protected void onCreate(Bundle b){super.onCreate(b);
LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setGravity(Gravity.CENTER);l.setBackgroundColor(Color.BLACK);l.setPadding(30,30,30,30);
TextView t=new TextView(this);t.setText("⛧ RK_NEXUS");t.setTextColor(Color.RED);t.setTextSize(30);t.setGravity(Gravity.CENTER);l.addView(t);
TextView s=new TextView(this);s.setText("ULTIMATE 2050 // CORE X1");s.setTextColor(Color.GRAY);s.setGravity(Gravity.CENTER);l.addView(s);
clock=new TextView(this);clock.setTextColor(Color.WHITE);clock.setTextSize(42);clock.setGravity(Gravity.CENTER);l.addView(clock);
TextView n=new TextView(this);n.setText("◉\nCORE X1 ACTIVÉ\nJe t'écoute");n.setTextColor(Color.RED);n.setTextSize(18);n.setGravity(Gravity.CENTER);n.setBackgroundColor(Color.rgb(30,0,0));n.setPadding(40,60,40,60);l.addView(n);
String[][] apps={{"WhatsApp","com.whatsapp"},{"Caméra","com.android.camera"},{"Galerie","com.google.android.apps.photos"},{"Téléphone","com.google.android.dialer"},{"Chrome","com.android.chrome"},{"Réglages","com.android.settings"}};
for(String[] a:apps){Button btn=new Button(this);btn.setText(a[0]);btn.setTextColor(Color.WHITE);btn.setBackgroundColor(Color.rgb(80,0,0));btn.setOnClickListener(v->open(a[1]));l.addView(btn);}
setContentView(l);
new Handler().postDelayed(new Runnable(){public void run(){clock.setText(new SimpleDateFormat("HH:mm").format(new Date()));new Handler().postDelayed(this,1000);}},0);
}
void open(String p){Intent i=getPackageManager().getLaunchIntentForPackage(p);if(i!=null)startActivity(i);else Toast.makeText(this,"App introuvable",Toast.LENGTH_SHORT).show();}
public void onBackPressed(){}
}
