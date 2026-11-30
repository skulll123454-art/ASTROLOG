package net.kdt.pojavlaunch;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** ASTROLOG branded home screen connected to the Amethyst Java Edition engine. */
public class AstrologHomeActivity extends Activity {
    int dp(int n) { return (int)(n * getResources().getDisplayMetrics().density + .5f); }
    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(20));
        d.setStroke(dp(1), Color.rgb(91, 58, 130)); return d;
    }
    TextView label(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    Button button(String s) {
        Button b = new Button(this); b.setText(s); b.setAllCaps(false);
        b.setTextColor(Color.WHITE); b.setTextSize(14); b.setTypeface(null, Typeface.BOLD);
        b.setBackground(bg(Color.rgb(111, 57, 177))); return b;
    }
    void openEngine() { startActivity(new Intent(this, LauncherActivity.class)); }
    void playMinecraft() {
        Intent intent = new Intent(this, LauncherActivity.class);
        intent.putExtra("net.kdt.pojavlaunch.ASTROLOG_AUTO_PLAY", true);
        startActivity(intent);
    }
    void card(LinearLayout root, String title, String detail, String action, Runnable run) {
        LinearLayout c = new LinearLayout(this); c.setOrientation(1); c.setPadding(dp(16),dp(14),dp(16),dp(14));
        c.setBackground(bg(Color.rgb(29,17,48)));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.topMargin=dp(12); root.addView(c,p);
        c.addView(label(title,15,Color.WHITE,true));
        c.addView(label(detail,11,Color.LTGRAY,false));
        Button b=button(action); c.addView(b,new LinearLayout.LayoutParams(-1,dp(48))); b.setOnClickListener(v->run.run());
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(12,6,25)); getWindow().setNavigationBarColor(Color.rgb(12,6,25));
        ScrollView scroll=new ScrollView(this);
        scroll.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(13,7,28),Color.rgb(48,22,78),Color.rgb(9,5,20)}));
        LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(20),dp(24),dp(20),dp(24)); scroll.addView(root);
        TextView brand=label("✦  ASTROLOG",25,Color.WHITE,true); root.addView(brand,new LinearLayout.LayoutParams(-1,dp(48)));
        root.addView(label("YOUR JAVA UNIVERSE",10,0xFFD0A8FF,true));
        LinearLayout hero=new LinearLayout(this); hero.setOrientation(1); hero.setGravity(Gravity.CENTER);
        hero.setPadding(dp(15),dp(24),dp(15),dp(24)); hero.setBackground(bg(Color.rgb(39,20,66)));
        LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,dp(280)); hp.topMargin=dp(22); root.addView(hero,hp);
        hero.addView(label("EXPLORE WITHOUT LIMITS",11,0xFFD3B2FF,true));
        hero.addView(label("MINECRAFT JAVA",25,Color.WHITE,true),new LinearLayout.LayoutParams(-1,dp(72)));
        hero.addView(label("Powered by the Amethyst Java engine",12,Color.LTGRAY,false));
        Button play=button("▶   PLAY / OPEN JAVA LAUNCHER");
        LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,dp(58)); pp.topMargin=dp(25); hero.addView(play,pp);
        play.setText("▶   PLAY MINECRAFT");
        play.setOnClickListener(v->playMinecraft());
        root.addView(label("ONE APP  •  JAVA ENGINE INSIDE",10,0xFFB99BE0,true),new LinearLayout.LayoutParams(-1,dp(48)));
        card(root,"MODRINTH","Mods • Shaders • Resource Packs • Modpacks","BROWSE MODRINTH",
            ()->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://modrinth.com/"))));
        card(root,"CHERRY MC PARTNER","Lifestyle SMP  •  Server IP: cherrymc.online","OPEN CHERRY MC",
            ()->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://cherrymc.online"))));
        card(root,"ACCOUNTS • VERSIONS • SETTINGS","Microsoft/local login, Java versions, controls and engine settings","MANAGE IN LAUNCHER",this::openEngine);
        root.addView(label("ASTROLOG  •  BUILT FOR YOUR ADVENTURE",10,0xFFB29ECB,true),
            new LinearLayout.LayoutParams(-1,dp(60)));
        setContentView(scroll);
    }
}