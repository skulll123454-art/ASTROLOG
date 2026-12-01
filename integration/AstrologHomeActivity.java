package net.kdt.pojavlaunch;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** ASTROLOG's own launcher surface. The upstream launcher is never used as a navigation screen. */
public class AstrologHomeActivity extends Activity {
    private static final int BG = Color.rgb(10, 6, 22);
    private static final int PANEL = Color.rgb(27, 17, 48);
    private static final int PURPLE = Color.rgb(139, 82, 232);
    private LinearLayout content;
    private String activeTab = "HOME";

    int dp(float n) { return (int)(n * getResources().getDisplayMetrics().density + .5f); }

    GradientDrawable shape(int color, int stroke) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{color, Color.rgb(34, 18, 61)});
        d.setCornerRadius(dp(22));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }

    TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    Button action(String value, boolean primary) {
        Button b = new Button(this);
        b.setText(value); b.setAllCaps(false); b.setTextSize(14);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setTextColor(Color.WHITE);
        b.setBackground(shape(primary ? PURPLE : Color.rgb(48, 31, 72), primary ? 0 : 0xFF69449A));
        return b;
    }

    void space(LinearLayout parent, int height) {
        parent.addView(new View(this), new LinearLayout.LayoutParams(1, dp(height)));
    }

    void showInfo(String title, String message) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(message)
                .setPositiveButton("GOT IT", null).show();
    }

    void launchEngine() {
        Intent i = new Intent(this, LauncherActivity.class);
        i.putExtra("net.kdt.pojavlaunch.ASTROLOG_AUTO_PLAY", true);
        startActivity(i);
    }

    void openUrl(String url) {
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
    }

    class GalaxyView extends View {
        Paint p = new Paint(3);
        GalaxyView() { super(AstrologHomeActivity.this); setLayerType(View.LAYER_TYPE_SOFTWARE, null); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            int w=getWidth(), h=getHeight();
            p.setShader(new android.graphics.LinearGradient(0,0,w,h,
                    new int[]{0xFF090615,0xFF241044,0xFF10091F},null,android.graphics.Shader.TileMode.CLAMP));
            c.drawRect(0,0,w,h,p); p.setShader(null);
            for(int n=0;n<95;n++) {
                float x=((n*137+31)%997)/997f*w, y=((n*239+17)%991)/991f*h;
                p.setColor(n%7==0?0xFFDCC7FF:0x88FFFFFF);
                p.setAlpha(n%7==0?220:115); c.drawCircle(x,y,n%9==0?dp(1.8f):dp(1),p);
            }
            p.setColor(0x443F1A70); c.drawCircle(w*.78f,h*.20f,dp(105),p);
            p.setColor(0x223F8DFF); c.drawCircle(w*.12f,h*.76f,dp(130),p);
        }
    }

    class PixelExplorer extends View {
        Paint p = new Paint(3);
        PixelExplorer() { super(AstrologHomeActivity.this); }
        void block(Canvas c,int color,float l,float t,float r,float b) {
            p.setColor(color); c.drawRect(l,t,r,b,p);
        }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float s=Math.min(getWidth(),getHeight())/150f;
            c.save(); c.translate((getWidth()-150*s)/2f,(getHeight()-150*s)/2f); c.scale(s,s);
            // Small original pixel-art space explorer, not an upstream launcher asset.
            block(c,0x663A1A65,12,126,138,142);
            block(c,0xFF6B42A5,43,14,107,75);       // helmet shell
            block(c,0xFFB58BEE,51,22,99,66);        // helmet glass
            block(c,0xFF25133E,58,29,92,58);        // visor
            block(c,0xFF8C5BC5,32,73,118,125);      // suit
            block(c,0xFFD7C2F4,44,79,106,113);      // chest panel
            block(c,0xFFB58BEE,16,78,32,111);       // left arm
            block(c,0xFFB58BEE,118,78,134,111);     // right arm
            block(c,0xFF513078,42,125,65,145);      // left boot
            block(c,0xFF513078,85,125,108,145);     // right boot
            block(c,0xFFFFFFFF,69,88,81,100);
            c.restore();
        }
    }

    void addCard(String heading, String detail, String buttonText, Runnable click) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(17),dp(15),dp(17),dp(15));
        card.setBackground(shape(PANEL,0xFF49306D));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1,-2);
        cp.topMargin=dp(12); content.addView(card,cp);
        TextView h=text(heading,16,Color.WHITE,true); h.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        card.addView(h);
        TextView d=text(detail,12,0xFFC9B9DC,false); d.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams dlp=new LinearLayout.LayoutParams(-1,-2); dlp.topMargin=dp(5); card.addView(d,dlp);
        Button b=action(buttonText,false);
        LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,dp(46)); bp.topMargin=dp(12); card.addView(b,bp);
        b.setOnClickListener(v->click.run());
    }

    void setTab(String tab) {
        activeTab=tab;
        content.removeAllViews();
        TextView brand=text("ASTROLOG",25,Color.WHITE,true);
        brand.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL); content.addView(brand);
        TextView sub=text("PLAY BEYOND THE STARS",10,0xFFC9A7F5,true);
        sub.setGravity(Gravity.LEFT); content.addView(sub);
        space(content,18);
        if ("HOME".equals(tab)) buildHome();
        else if ("VERSIONS".equals(tab)) {
            heading("VERSION LIBRARY","Choose and install your Minecraft Java version.");
            addCard("JAVA VERSIONS","Version management is being connected to ASTROLOG's hidden engine bridge. The upstream launcher screen will not be opened here.","VERSION MANAGER",()->showInfo("Version manager","The custom ASTROLOG version manager is not connected yet. I won't open Amethyst's interface."));
        } else if ("MODS".equals(tab)) {
            heading("MODS & ADD-ONS","Explore Java Edition content on Modrinth. Downloads are managed on the Modrinth website for now.");
            addCard("MODS","Find gameplay changes, performance tools and quality-of-life additions.","BROWSE MODS",()->openUrl("https://modrinth.com/mods"));
            addCard("SHADERS","Explore lighting, shadows and visual effects packs.","BROWSE SHADERS",()->openUrl("https://modrinth.com/shaders"));
            addCard("RESOURCE PACKS","Find textures, UI packs and visual themes.","BROWSE RESOURCE PACKS",()->openUrl("https://modrinth.com/resourcepacks"));
            addCard("MODPACKS","Discover curated collections for different play styles.","BROWSE MODPACKS",()->openUrl("https://modrinth.com/modpacks"));
                } else if ("PROFILE".equals(tab)) {
            heading("YOUR ACCOUNT","Microsoft and local profiles belong in ASTROLOG's own account screen.");
            addCard("ACCOUNT CENTER","The custom sign-in interface is still being integrated. No Amethyst UI will be opened.","ACCOUNT SETUP",()->showInfo("Account center","Custom Microsoft and local account screens are not wired yet."));
        } else {
            heading("ASTROLOG SETTINGS","Launcher preferences and controls.");
            addCard("CONTROLS & APPEARANCE","Custom settings panel is being built for ASTROLOG.","SETTINGS",()->showInfo("Settings","ASTROLOG's custom settings are not connected yet."));
            addCard("CHERRY MC","Lifestyle SMP • cherrymc.online","SERVER WEBSITE",()->openUrl("https://cherrymc.online"));
        }
        buildNav();
    }

    void heading(String title, String subtitle) {
        TextView h=text(title,23,Color.WHITE,true); h.setGravity(Gravity.LEFT);
        content.addView(h);
        TextView s=text(subtitle,13,0xFFCBB8E5,false); s.setGravity(Gravity.LEFT);
        LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(7); content.addView(s,sp);
        space(content,12);
    }

    void buildHome() {
        TextView eyebrow=text("✦  YOUR JAVA UNIVERSE",11,0xFFD9B9FF,true);
        eyebrow.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL); content.addView(eyebrow);
        LinearLayout hero=new LinearLayout(this); hero.setOrientation(LinearLayout.VERTICAL);
        hero.setGravity(Gravity.CENTER); hero.setPadding(dp(15),dp(14),dp(15),dp(18));
        hero.setBackground(shape(0xFF21113A,0xFF7650A5));
        LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,dp(330)); hp.topMargin=dp(13); content.addView(hero,hp);
        hero.addView(text("WELCOME TO",12,0xFFD8C0F7,true));
        hero.addView(text("ASTROLOG",29,Color.WHITE,true));
        PixelExplorer avatar=new PixelExplorer();
        hero.addView(avatar,new LinearLayout.LayoutParams(dp(150),dp(145)));
        hero.addView(text("MINECRAFT JAVA EDITION",12,0xFFE3D3FA,true));
        Button play=action("▶   PLAY MINECRAFT",true);
        LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,dp(54)); pp.topMargin=dp(16); hero.addView(play,pp);
        play.setOnClickListener(v->launchEngine());
        space(content,12);
        addCard("CHERRY MC  •  PARTNER SERVER","Lifestyle SMP  |  Java server address: cherrymc.online","COPY SERVER IP",()->{
            ClipboardManager clipboard=(ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("CherryMC server address","cherrymc.online"));
            android.widget.Toast.makeText(this,"Copied: cherrymc.online",android.widget.Toast.LENGTH_SHORT).show();
        });
        addCard("CHERRY MC WEBSITE","News and information about our partner server.","VISIT CHERRY MC",()->openUrl("https://cherrymc.online"));
        addCard("MODRINTH DISCOVERY","Browse mods • shaders • resource packs • modpacks.","OPEN MODRINTH",()->openUrl("https://modrinth.com/"));
    }

    void buildNav() {
        LinearLayout nav=new LinearLayout(this); nav.setGravity(Gravity.CENTER);
        nav.setPadding(0,dp(8),0,dp(4)); nav.setBackground(shape(0xFF180E2B,0xFF513477));
        String[] tabs={"HOME","VERSIONS","MODS","PROFILE","SETTINGS"};
        for(String tab:tabs) {
            TextView item=text(tab,9,activeTab.equals(tab)?0xFFE2C7FF:0xFFB6A4CB,true);
            item.setPadding(dp(5),dp(13),dp(5),dp(13));
            nav.addView(item,new LinearLayout.LayoutParams(0,dp(43),1));
            item.setOnClickListener(v->setTab(tab));
        }
        LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(-1,-2); np.topMargin=dp(16); content.addView(nav,np);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG); getWindow().setNavigationBarColor(BG);
        GalaxyView galaxy=new GalaxyView();
        FrameLayout frame=new FrameLayout(this); frame.addView(galaxy,new FrameLayout.LayoutParams(-1,-1));
        ScrollView scroll=new ScrollView(this); scroll.setFillViewport(true);
        content=new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(19),dp(22),dp(19),dp(22)); scroll.addView(content);
        FrameLayout.LayoutParams fs=new FrameLayout.LayoutParams(-1,-1); frame.addView(scroll,fs);
        setContentView(frame);
        setTab("HOME");
    }
}