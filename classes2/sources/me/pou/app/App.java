package me.pou.app;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import androidx.core.content.FileProvider;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.google.ads.mediation.fyber.FyberMediationAdapter;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AgeRestrictedTreatment;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationStatus;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.samsungapps.plasma.PlasmaListener;
import com.samsungapps.plasma.PurchaseTicket;
import com.samsungapps.plasma.PurchasedItemInformation;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.mediation.VungleAdapter;
import com.vungle.mediation.VungleInterstitialAdapter;
import defpackage.ap2;
import defpackage.c62;
import defpackage.eg;
import defpackage.fm;
import defpackage.g33;
import defpackage.g73;
import defpackage.gz;
import defpackage.hr2;
import defpackage.ie;
import defpackage.je;
import defpackage.k42;
import defpackage.l43;
import defpackage.m42;
import defpackage.me;
import defpackage.n23;
import defpackage.n43;
import defpackage.pf1;
import defpackage.pr2;
import defpackage.qk1;
import defpackage.rz1;
import defpackage.sf;
import defpackage.tz1;
import defpackage.ut1;
import defpackage.xz1;
import defpackage.yn1;
import defpackage.zl;
import defpackage.zn1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class App extends Activity implements SensorEventListener, PlasmaListener, PurchasesUpdatedListener, ConsumeResponseListener {
    public static boolean A0 = false;
    public static boolean B0 = false;
    public static boolean C0 = false;
    public static boolean D0 = false;
    public static boolean E0 = false;
    public static final String F0 = "Pou".concat(App.class.getSimpleName());
    public static final String G0 = App.class.getPackage().getName();
    public static int H0;
    public static long I0;
    public static String J0;
    public static zl K0;
    public static String L0;
    public static boolean M0;
    public static int N0;
    public static App O0;
    public static AssetManager P0;
    public BillingClient A;
    public int B;
    public qk1 C;
    public int D = 3;
    public int E;
    public g73 F;
    public fm G;
    public m32 H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public AdView N;
    public AdView O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public w V;
    public w W;
    public boolean X;
    public RewardedAd Y;
    public RewardedAd Z;
    public FrameLayout a;
    public boolean a0;
    public FrameLayout b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public AppView d;
    public InterstitialAd d0;
    public float e;
    public InterstitialAd e0;
    public boolean f;
    public boolean f0;
    public boolean g;
    public boolean g0;
    public ea2 h;
    public boolean h0;
    public String i;
    public boolean i0;
    public zp2 j;
    public boolean j0;
    public long k;
    public m32 k0;
    public long l;
    public long l0;
    public ap2 m;
    public String m0;
    public pf1 n;
    public String n0;
    public boolean o;
    public int o0;
    public boolean p;
    public ym p0;
    public l43 q;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public boolean s0;
    public boolean t;
    public boolean t0;
    public boolean u;
    public String u0;
    public int v;
    public String v0;
    public int w;
    public PowerManager.WakeLock w0;
    public int x;
    public SensorManager x0;
    public boolean y;
    public boolean y0;
    public Typeface z;
    public int z0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(Bitmap bitmap, String str, String str2) {
            this.a = bitmap;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (this.a.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "Android/data/me.pou.app/cache/" + this.b);
                    file.mkdirs();
                    File file2 = new File(file, this.c);
                    file2.delete();
                    if (file2.createNewFile()) {
                        OutputStream outputStreamOpenOutputStream = App.O0.getContentResolver().openOutputStream(Uri.fromFile(file2));
                        outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                        File file3 = new File(file, this.c + ".ch");
                        file3.delete();
                        if (file3.createNewFile()) {
                            OutputStream outputStreamOpenOutputStream2 = App.O0.getContentResolver().openOutputStream(Uri.fromFile(file3));
                            outputStreamOpenOutputStream2.write(n23.x(" chk_" + file2.length() + this.a.getWidth() + this.a.getHeight()).getBytes());
                            outputStreamOpenOutputStream2.flush();
                            outputStreamOpenOutputStream2.close();
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            App.this.G1();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements ym {
        public final /* synthetic */ n43 a;
        public final /* synthetic */ m32 b;
        public final /* synthetic */ App c;

        public c(App app, n43 n43Var, m32 m32Var) {
            this.a = n43Var;
            this.b = m32Var;
            this.c = app;
        }

        public void a(boolean z) {
            if (!z) {
                this.b.q0();
                return;
            }
            try {
                this.c.q = new l43(this.a);
                this.c.q.start();
            } catch (Exception | OutOfMemoryError unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements FilenameFilter {
        public d() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.split("\\.")[r0.length - 1].equals("png");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements Comparator {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return String.valueOf(file.getName()).compareTo(file2.getName());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements ym {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ ir2 c;
        public final /* synthetic */ App d;

        public f(App app, Bitmap bitmap, String str, ir2 ir2Var) {
            this.a = bitmap;
            this.b = str;
            this.c = ir2Var;
            this.d = app;
        }

        public void a(boolean z) {
            if (z) {
                this.d.j1(this.a, this.b, this.c);
                return;
            }
            ir2 ir2Var = this.c;
            if (ir2Var != null) {
                ir2Var.a((String) null);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g extends Thread {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ ir2 c;
        public final /* synthetic */ App d;

        public g(App app, Bitmap bitmap, String str, ir2 ir2Var) {
            this.a = bitmap;
            this.b = str;
            this.c = ir2Var;
            this.d = app;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (this.a.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    File file = new File(App.O0.getExternalFilesDir(null).getAbsolutePath(), "Photos");
                    file.mkdirs();
                    File file2 = new File(file, this.b);
                    if (file2.createNewFile()) {
                        OutputStream outputStreamOpenOutputStream = this.d.getContentResolver().openOutputStream(Uri.fromFile(file2));
                        outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                        ir2 ir2Var = this.c;
                        if (ir2Var != null) {
                            ir2Var.a(file2.getAbsolutePath());
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            ir2 ir2Var2 = this.c;
            if (ir2Var2 != null) {
                ir2Var2.a((String) null);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements ym {
        public final /* synthetic */ pr2 a;
        public final /* synthetic */ App b;

        public h(App app, pr2 pr2Var) {
            this.a = pr2Var;
            this.b = app;
        }

        public void a(boolean z) {
            if (z) {
                this.b.i1(this.a);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i implements FilenameFilter {
        public i() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.split("\\.")[r0.length - 1].equals("png");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class j implements Comparator {
        public j() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return String.valueOf(file2.getName()).compareTo(file.getName());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class k implements View.OnSystemUiVisibilityChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ App b;

        public k(App app, View view) {
            this.a = view;
            this.b = app;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            if ((i & 4) == 0) {
                this.a.setSystemUiVisibility(5894);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l extends Thread {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ m32 d;
        public final /* synthetic */ App e;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            public void q0() {
                l.this.e.l = System.currentTimeMillis();
                zp2 zp2Var = l.this.e.j;
                zp2Var.d = false;
                zp2Var.c = false;
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(App.O0);
                if (defaultSharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
                    editorEdit.remove("uploadMyState").remove("uploadMyThumb").putLong("lastStateUploadTime", l.this.e.l);
                    editorEdit.commit();
                }
                m32 m32Var = l.this.d;
                if (m32Var != null) {
                    m32Var.q0();
                }
            }
        }

        public l(App app, boolean z, boolean z2, boolean z3, m32 m32Var) {
            this.a = z;
            this.b = z2;
            this.c = z3;
            this.d = m32Var;
            this.e = app;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(App.O0);
            if (defaultSharedPreferences != null) {
                SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
                editorEdit.putBoolean("muteSound", this.e.o);
                editorEdit.putBoolean("muteMusic", this.e.p);
                editorEdit.putBoolean("disableMicro", this.e.r);
                editorEdit.putBoolean("disableNotifications", this.e.s);
                editorEdit.putBoolean("askedToEnableNotifs", this.e.q0);
                editorEdit.putBoolean("disablePersonalizedAds", this.e.t);
                editorEdit.putBoolean("decidedOnPersonalizedAds", this.e.u);
                editorEdit.putInt("gameColors", this.e.v);
                editorEdit.putInt("lPS", this.e.w);
                editorEdit.putInt("lGS", this.e.x);
                editorEdit.putBoolean("hSFLD", this.e.y);
                editorEdit.putBoolean("dA", this.e.J);
                editorEdit.putLong("lDCF", this.e.M);
                editorEdit.putString("pL", this.e.m0);
                editorEdit.putString("pLC", this.e.n0);
                editorEdit.putFloat("density", this.e.e);
                editorEdit.putInt("yOB", this.e.E);
                editorEdit.putBoolean("pHA", App.M0);
                editorEdit.putBoolean("bluetoothPrefered", this.e.I);
                editorEdit.commit();
                String strM = this.e.j.M(false);
                if (strM.equals("")) {
                    return;
                }
                editorEdit.putString("state", strM);
                editorEdit.putInt("version", 4);
                editorEdit.putInt("revision", 285);
                editorEdit.putString("check", this.e.C1("4" + strM + this.e.h.f));
                editorEdit.putString("session", this.e.h.f);
                editorEdit.putString("nickname", this.e.i);
                editorEdit.putBoolean("uploadMyState", this.e.j.c);
                editorEdit.putBoolean("uploadMyThumb", this.e.j.d);
                editorEdit.commit();
                if (!this.a || this.e.h.f.equals("")) {
                    return;
                }
                App app = this.e;
                app.h.i0(strM, ut1.n(app.j).toString(), this.b, this.c, new a());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class m extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ ym b;
        public final /* synthetic */ App c;

        public m(App app, String str, ym ymVar) {
            this.a = str;
            this.b = ymVar;
            this.c = app;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                new File(this.a).delete();
                this.b.a(true);
            } catch (Exception unused) {
                this.b.a(false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class p implements OnUserEarnedRewardListener {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ App b;

        public p(App app, m32 m32Var) {
            this.a = m32Var;
            this.b = app;
        }

        public void a(RewardItem rewardItem) {
            App app = this.b;
            final m32 m32Var = this.a;
            app.runOnUiThread(new Runnable() { // from class: xg
                @Override // java.lang.Runnable
                public final void run() {
                    m32Var.q0();
                }
            });
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class q implements AdLoadCallback {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ App b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements InterstitialAdEventCallback {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ q b;

            public a(q qVar, boolean z) {
                this.a = z;
                this.b = qVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void o(boolean z) {
                App app = this.b.b;
                app.f = false;
                if (app.k0 != null) {
                    this.b.b.k0.q0();
                    this.b.b.k0 = null;
                }
                this.b.b.s3();
                q qVar = this.b;
                if (z) {
                    qVar.b.N1();
                } else {
                    qVar.b.O1();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void p(boolean z) {
                App app = this.b.b;
                app.f = false;
                if (app.k0 != null) {
                    this.b.b.k0.q0();
                    this.b.b.k0 = null;
                }
                q qVar = this.b;
                if (z) {
                    qVar.b.N1();
                } else {
                    qVar.b.O1();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void q() {
                this.b.b.l0 = n23.F() + 180;
            }

            public void b() {
                this.b.b.runOnUiThread(new Runnable() { // from class: ch
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.q();
                    }
                });
            }

            public void e() {
                App app = this.b.b;
                final boolean z = this.a;
                app.runOnUiThread(new Runnable() { // from class: ah
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o(z);
                    }
                });
            }

            public void j(FullScreenContentError fullScreenContentError) {
                App app = this.b.b;
                final boolean z = this.a;
                app.runOnUiThread(new Runnable() { // from class: bh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p(z);
                    }
                });
            }
        }

        public q(App app, boolean z) {
            this.a = z;
            this.b = app;
        }

        public final /* synthetic */ void c(boolean z) {
            App app = this.b;
            if (z) {
                app.g0 = false;
            } else {
                app.h0 = false;
            }
        }

        public final /* synthetic */ void d(boolean z, InterstitialAd interstitialAd) {
            App app = this.b;
            if (z) {
                if (app.g0) {
                    this.b.g0 = false;
                    this.b.N1();
                    this.b.d0 = interstitialAd;
                }
            } else if (app.h0) {
                this.b.h0 = false;
                this.b.O1();
                this.b.e0 = interstitialAd;
            }
            interstitialAd.setAdEventCallback(new a(this, z));
        }

        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(final InterstitialAd interstitialAd) {
            App app = this.b;
            final boolean z = this.a;
            app.runOnUiThread(new Runnable() { // from class: yg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(z, interstitialAd);
                }
            });
        }

        public void onAdFailedToLoad(LoadAdError loadAdError) {
            App app = this.b;
            final boolean z = this.a;
            app.runOnUiThread(new Runnable() { // from class: zg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(z);
                }
            });
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class r implements View.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ hr2 c;
        public final /* synthetic */ AlertDialog d;
        public final /* synthetic */ App e;

        public r(App app, EditText editText, boolean z, hr2 hr2Var, AlertDialog alertDialog) {
            this.a = editText;
            this.b = z;
            this.c = hr2Var;
            this.d = alertDialog;
            this.e = app;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strI = n23.I(this.a.getText().toString());
            if ((this.b || !strI.equals("")) && this.c.a(strI)) {
                this.d.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class s implements View.OnClickListener {
        public final /* synthetic */ AlertDialog a;
        public final /* synthetic */ App b;

        public s(App app, AlertDialog alertDialog) {
            this.a = alertDialog;
            this.b = app;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.a.dismiss();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class v implements Runnable {
        public v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                App.this.C.a(App.this.D, App.this.getPackageName(), String.format("inapp:%s:%s", App.this.getPackageName(), App.J0));
            } catch (RemoteException unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface y {
        void a(String str);
    }

    public App() {
        w wVar = w.a;
        this.V = wVar;
        this.W = wVar;
    }

    public static void C3(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return;
        }
        new a(bitmap, str, str2).start();
    }

    public static /* synthetic */ void J(EditText editText, int i2, AlertDialog alertDialog, y yVar, View view) {
        String strI = n23.I(editText.getText().toString());
        if (strI.length() == i2) {
            alertDialog.dismiss();
            yVar.a(strI);
        }
    }

    public static /* synthetic */ void K(EditText editText, AlertDialog alertDialog, y yVar, View view) {
        String strI = n23.I(editText.getText().toString());
        if (strI.equals("")) {
            return;
        }
        alertDialog.dismiss();
        yVar.a(strI);
    }

    public static /* synthetic */ void L(m32 m32Var, DialogInterface dialogInterface, int i2) {
        dialogInterface.cancel();
        if (m32Var != null) {
            m32Var.q0();
        }
    }

    public static /* synthetic */ void P(ym ymVar, DialogInterface dialogInterface, int i2) {
        dialogInterface.cancel();
        if (ymVar != null) {
            ymVar.a(true);
        }
    }

    public static Bitmap W1(String str, String str2) {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), "Android/data/me.pou.app/cache/" + str);
            File file2 = new File(file, str2);
            if (!file2.exists()) {
                return null;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file2.getAbsolutePath());
            if (n23.D(new File(file, str2 + ".ch")).trim().equals(n23.x(" chk_" + file2.length() + bitmapDecodeFile.getWidth() + bitmapDecodeFile.getHeight()))) {
                return bitmapDecodeFile;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String X1(int i2) {
        try {
            return O0.getString(i2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String Y1(String str) {
        try {
            Resources resources = O0.getResources();
            return resources.getString(resources.getIdentifier(str, "string", O0.getPackageName()));
        } catch (Exception unused) {
            return str;
        }
    }

    public static Typeface c2() {
        return O0.z;
    }

    public static /* synthetic */ void d(ym ymVar, DialogInterface dialogInterface, int i2) {
        dialogInterface.cancel();
        if (ymVar != null) {
            ymVar.a(false);
        }
    }

    public static /* synthetic */ void f(EditText editText, AlertDialog alertDialog, y yVar, View view) {
        String strI = n23.I(editText.getText().toString().replace("@", ""));
        if (strI.equals("")) {
            return;
        }
        alertDialog.dismiss();
        yVar.a(strI);
    }

    public static /* synthetic */ void i(EditText editText, AlertDialog alertDialog, y yVar, View view) {
        String strI = n23.I(editText.getText().toString());
        if (strI.equals("") || !n23.v(strI)) {
            return;
        }
        alertDialog.dismiss();
        yVar.a(strI);
    }

    public static boolean j4() {
        return N0 >= 26;
    }

    public static String k3(int i2) {
        try {
            return O0.getString(i2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean m4() {
        return j4() && M0;
    }

    public static App n2() {
        return O0;
    }

    public static void q3(long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
        if (jElapsedRealtime > I0) {
            I0 = jElapsedRealtime;
        }
    }

    public static boolean r1() {
        return SystemClock.elapsedRealtime() > I0;
    }

    public static boolean r3() {
        return N0 >= 31;
    }

    public void A1(List list, int i2, String str, ym ymVar) {
        this.p0 = null;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (m10.a(this, str2) != 0) {
                arrayList.add(str2);
            }
        }
        if (arrayList.size() <= 0) {
            ymVar.a(true);
            return;
        }
        this.o0 = i2;
        this.p0 = ymVar;
        String[] strArr = new String[arrayList.size()];
        if (str == null || str.isEmpty()) {
            u2.q(this, (String[]) arrayList.toArray(strArr), i2);
        } else {
            O3(str, new je(this, arrayList, strArr, i2));
        }
    }

    public final /* synthetic */ void A2() {
        if (this.Y != null || this.b0 || this.Z != null || this.c0) {
            P1();
            Q1();
            this.c0 = false;
            this.b0 = false;
        }
    }

    public void A3(boolean z) {
        o1 o1Var;
        ea2 ea2Var = this.h;
        String str = (ea2Var == null || (o1Var = ea2Var.g) == null) ? "" : o1Var.k;
        this.h = new ea2(O0, "");
        this.i = "";
        zp2 zp2Var = new zp2(false);
        zp2Var.o();
        this.j = zp2Var;
        this.r0 = true;
        this.u0 = z ? str : "";
        AppView.p(1, zp2Var, null);
        D3();
    }

    public void B1() {
        if (this.J) {
            return;
        }
        ArrayList arrayListR = this.j.D.r();
        int size = arrayListR.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListR.get(i2);
            i2++;
            if (((gl2) obj).h.d() > 0) {
                this.J = true;
                return;
            }
        }
    }

    public final /* synthetic */ void B2() {
        boolean z;
        boolean z2 = true;
        if ((this.d0 != null || this.g0) && this.i0 != AppView.e()) {
            N1();
            this.g0 = false;
            z = true;
        } else {
            z = false;
        }
        if ((this.e0 != null || this.h0) && this.j0 != AppView.e()) {
            O1();
            this.h0 = false;
        } else {
            z2 = z;
        }
        if (z2) {
            s3();
        }
    }

    public void B3(boolean z, boolean z2, boolean z3, boolean z4, m32 m32Var) {
        new l(this, z, z3, z4, m32Var).start();
    }

    public String C1(String str) {
        return n23.x("p@v_" + str);
    }

    public final /* synthetic */ void C2() {
        this.a.removeView(this.N);
        this.a.removeView(this.O);
        this.S = false;
        this.R = false;
    }

    public final void D1() {
        runOnUiThread(new Runnable() { // from class: te
            @Override // java.lang.Runnable
            public final void run() {
                this.a.z2();
            }
        });
    }

    public final /* synthetic */ void D2(InitializationStatus initializationStatus) {
        l2();
    }

    public void D3() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime > this.k + 1000) {
            this.k = jElapsedRealtime;
            B3(false, false, false, false, null);
        }
    }

    public final void E1() {
        runOnUiThread(new Runnable() { // from class: qe
            @Override // java.lang.Runnable
            public final void run() {
                this.a.A2();
            }
        });
    }

    public final /* synthetic */ void E2() {
        try {
            MobileAds.d(this, new InitializationConfig.Builder("ca-app-pub-1078512594475745~1856777711").a(), new OnAdapterInitializationCompleteListener() { // from class: rf
                public final void a(InitializationStatus initializationStatus) {
                    this.a.D2(initializationStatus);
                }
            });
            this.K = true;
            x3(new sf(this, new boolean[]{false}));
        } catch (Exception unused) {
        }
    }

    public void E3(Bitmap bitmap, String str, ir2 ir2Var) {
        if (N0 >= 33) {
            j1(bitmap, str, ir2Var);
        } else {
            x1("android.permission.WRITE_EXTERNAL_STORAGE", 2, new f(this, bitmap, str, ir2Var));
        }
    }

    public void F1(boolean z) {
        if (z) {
            G1();
        } else {
            new b().start();
        }
    }

    public final /* synthetic */ void F2(boolean[] zArr) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        runOnUiThread(new Runnable() { // from class: zf
            @Override // java.lang.Runnable
            public final void run() {
                AppView.s.p();
            }
        });
    }

    public void F3(int i2, boolean z) {
        this.E = i2;
        boolean zO2 = o2();
        C0 = zO2;
        D0 = zO2 && this.h.f.equals("");
        if (z) {
            x3(null);
        }
    }

    public final void G1() {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), "Android/data/me.pou.app/cache");
            if (file.exists()) {
                L1(file);
            }
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void G2() {
        boolean z = false;
        boolean z2 = !this.g0 && this.d0 == null;
        boolean z3 = !this.h0 && this.e0 == null;
        if (z2 || z3) {
            if (z2) {
                this.g0 = true;
                this.i0 = AppView.e();
            } else {
                this.h0 = true;
                this.j0 = AppView.e();
            }
            int iE2 = e2();
            boolean z4 = iE2 < 13;
            boolean z5 = iE2 >= 18;
            if (!z4 && !z5) {
                z = true;
            }
            String str = z4 ? "ca-app-pub-1078512594475745/8650117997" : z ? "ca-app-pub-1078512594475745/4736753059" : "ca-app-pub-1078512594475745/8527909977";
            Bundle bundle = new Bundle();
            bundle.putBoolean("_noRefresh", true);
            if (q2() || (!u3() && this.u && this.t)) {
                bundle.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            String str2 = iE2 < 8 ? "G" : z4 ? "PG" : z ? "T" : "M";
            bundle.putString("max_ad_content_rating", str2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            bundle2.putString("max_ad_content_rating", str2);
            InterstitialAd.a(new AdRequest.Builder(str).s(bundle).o(VungleInterstitialAdapter.class, bundle2).o(FyberMediationAdapter.class, bundle2).o(UnityMediationAdapter.class, bundle2).v(), new q(this, z2));
        }
    }

    public void G3(String str) {
        String str2;
        StringBuilder sb;
        try {
            File file = new File(str);
            File file2 = new File(getFilesDir(), "/shared_photo.png");
            n23.i(file, file2);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", FileProvider.h(this, getApplicationContext().getPackageName() + ".provider", file2));
            intent.setFlags(1);
            boolean zEquals = this.i.equals("");
            String strX1 = X1(xz1.L4);
            if (zEquals) {
                str2 = strX1 + " !";
            } else {
                str2 = this.i;
            }
            if (zEquals) {
                sb = new StringBuilder();
                sb.append(strX1);
                sb.append(" !");
            } else {
                sb = new StringBuilder();
                sb.append(strX1);
                sb.append(": ");
                sb.append(str2);
            }
            intent.putExtra("android.intent.extra.SUBJECT", sb.toString());
            intent.putExtra("android.intent.extra.TEXT", str2 + " www.pou.me @PouAlien #pou");
            startActivity(Intent.createChooser(intent, X1(xz1.D2)));
        } catch (Exception unused) {
        }
    }

    public void H1() {
        runOnUiThread(new Runnable() { // from class: hg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B2();
            }
        });
    }

    public final /* synthetic */ void H2() {
        boolean z = false;
        boolean z2 = !this.b0 && this.Y == null;
        boolean z3 = !this.c0 && this.Z == null;
        if (z2 || z3) {
            if (z2) {
                this.b0 = true;
            } else {
                this.c0 = true;
            }
            int iE2 = e2();
            boolean z4 = iE2 < 13;
            boolean z5 = iE2 >= 18;
            if (!z4 && !z5) {
                z = true;
            }
            String str = z4 ? "ca-app-pub-1078512594475745/7069168160" : z ? "ca-app-pub-1078512594475745/3100791546" : "ca-app-pub-1078512594475745/3956060111";
            Bundle bundle = new Bundle();
            bundle.putBoolean("_noRefresh", true);
            if (q2() || (!u3() && this.u && this.t)) {
                bundle.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            String str2 = iE2 < 8 ? "G" : z4 ? "PG" : z ? "T" : "M";
            bundle.putString("max_ad_content_rating", str2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            bundle2.putString("max_ad_content_rating", str2);
            RewardedAd.a(new AdRequest.Builder(str).s(bundle).o(VungleAdapter.class, bundle2).o(FyberMediationAdapter.class, bundle2).o(UnityMediationAdapter.class, bundle2).v(), new o(this, z2));
        }
    }

    public void H3(String str, String str2) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", "www.pou.me " + str2 + " @PouAlien");
        intent.setType("text/plain");
        startActivity(Intent.createChooser(intent, X1(xz1.D2)));
    }

    public void I1(Purchase purchase) {
        if (purchase.getPurchaseState() != 1) {
            return;
        }
        List products = purchase.getProducts();
        if (products.isEmpty()) {
            return;
        }
        String str = (String) products.get(0);
        String purchaseToken = purchase.getPurchaseToken();
        if (str.equals(J0)) {
            L0 = purchaseToken;
            l4(true);
            this.A.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(purchaseToken).build(), this);
        }
    }

    public final /* synthetic */ void I2(BillingResult billingResult, List list) {
        if (billingResult.getResponseCode() != 0 || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            I1((Purchase) it.next());
        }
    }

    public void I3(boolean z, w wVar, final ym ymVar) {
        if (wVar == w.a || !s1()) {
            if (ymVar != null) {
                ymVar.a(false);
            }
        } else {
            this.X = true;
            final w wVar2 = w.b;
            this.P = true;
            this.Q = z;
            this.a.post(new Runnable() { // from class: ng
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.M2(wVar2, ymVar);
                }
            });
        }
    }

    public final void J1() {
        float f2 = getResources().getDisplayMetrics().density;
        int i2 = (int) (24.0f * f2);
        FrameLayout frameLayout = new FrameLayout(this);
        this.b = frameLayout;
        frameLayout.setBackgroundColor(Color.parseColor("#a0000000"));
        this.b.setClickable(true);
        this.b.setFocusable(true);
        this.b.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(Color.parseColor("#424242"));
        linearLayout.setElevation(8.0f * f2);
        linearLayout.setGravity(16);
        linearLayout.setPadding(i2, i2, i2, i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (300.0f * f2), -2);
        layoutParams.gravity = 17;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#424242"));
        gradientDrawable.setCornerRadius(f2 * 10.0f);
        linearLayout.setBackground(gradientDrawable);
        ProgressBar progressBar = new ProgressBar(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(this);
        this.c = textView;
        textView.setTextColor(Color.parseColor("#E0E0E0"));
        this.c.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = i2;
        linearLayout.addView(progressBar, layoutParams2);
        linearLayout.addView(this.c, layoutParams3);
        this.b.addView(linearLayout, layoutParams);
        this.a.addView(this.b);
    }

    public final /* synthetic */ void J2(ConsentInformation consentInformation, boolean z, m32 m32Var, FormError formError) {
        if (consentInformation.c()) {
            n3();
            if (m32Var != null) {
                m32Var.q0();
            }
        }
    }

    public void J3(final String str, final int i2, final y yVar) {
        runOnUiThread(new Runnable() { // from class: ig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.N2(str, i2, yVar);
            }
        });
    }

    public void K1() {
        SensorManager sensorManager = this.x0;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    public final /* synthetic */ void K2(final ConsentInformation consentInformation, final boolean z, final m32 m32Var) {
        UserMessagingPlatform.b(this, new ConsentForm.OnConsentFormDismissedListener() { // from class: ff
            public final void a(FormError formError) {
                this.a.J2(consentInformation, z, m32Var, formError);
            }
        });
    }

    public void K3(y yVar, String str, boolean z) {
        k1(2, yVar, str, z);
    }

    public final void L1(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                L1(file2);
            }
        }
        file.delete();
    }

    public final /* synthetic */ void L2() {
        View view = this.N;
        if (view != null) {
            this.a.removeView(view);
            this.N.e();
            this.N = null;
        }
        View view2 = this.O;
        if (view2 != null) {
            this.a.removeView(view2);
            this.O.e();
            this.O = null;
        }
        this.S = false;
        this.R = false;
    }

    public void L3(y yVar, String str, boolean z, boolean z2) {
        l1(1, yVar, str, z, z2);
    }

    public void M1(String str, ym ymVar) {
        new m(this, str, ymVar).start();
    }

    public final /* synthetic */ void M2(w wVar, ym ymVar) {
        View adView;
        boolean z;
        boolean zF = AppView.s.f();
        this.Q = zF;
        boolean zE = AppView.e();
        FrameLayout frameLayout = this.a;
        if (zE) {
            frameLayout.removeView(this.O);
            this.S = false;
            View view = this.N;
            if (view != null && this.V == wVar) {
                if (this.T != zF) {
                    y3(view, zF);
                    this.T = zF;
                }
                if (this.N.getParent() == null) {
                    this.a.addView(this.N);
                }
                this.R = true;
                if (ymVar != null) {
                    ymVar.a(true);
                    return;
                }
                return;
            }
            if (view != null) {
                this.a.removeView(view);
                this.N.e();
                this.N = null;
            }
        } else {
            frameLayout.removeView(this.N);
            this.R = false;
            View view2 = this.O;
            if (view2 != null && this.W == wVar) {
                if (this.U != zF) {
                    y3(view2, zF);
                    this.U = zF;
                }
                if (this.O.getParent() == null) {
                    this.a.addView(this.O);
                }
                this.S = true;
                if (ymVar != null) {
                    ymVar.a(true);
                    return;
                }
                return;
            }
            if (view2 != null) {
                this.a.removeView(view2);
                this.O.e();
                this.O = null;
            }
        }
        try {
            int iE2 = e2();
            boolean z2 = iE2 < 13;
            boolean z3 = (z2 || (iE2 >= 18)) ? false : true;
            String str = "";
            int iOrdinal = wVar.ordinal();
            if (iOrdinal == 1) {
                str = "ca-app-pub-1078512594475745/8910428114";
                if (z2) {
                    str = "ca-app-pub-1078512594475745/9709975071";
                } else if (z3) {
                    str = "ca-app-pub-1078512594475745/6110098261";
                }
            } else if (iOrdinal == 2) {
                str = "ca-app-pub-1078512594475745/2860774159";
                z3 = false;
                z2 = true;
            } else if (iOrdinal == 3) {
                str = "ca-app-pub-1078512594475745/2453224829";
                if (z2) {
                    str = "ca-app-pub-1078512594475745/3602654961";
                } else if (z3) {
                    str = "ca-app-pub-1078512594475745/6280789193";
                }
            }
            Bundle bundle = new Bundle();
            if (q2() || (!u3() && this.u && this.t)) {
                bundle.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            String str2 = iE2 < 8 ? "G" : z2 ? "PG" : z3 ? "T" : "M";
            bundle.putString("max_ad_content_rating", str2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("npa", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            bundle2.putString("max_ad_content_rating", str2);
            BannerAdRequest bannerAdRequestV = new BannerAdRequest.Builder(str, T1()).s(bundle).o(VungleMediationAdapter.class, bundle2).o(FyberMediationAdapter.class, bundle2).o(UnityMediationAdapter.class, bundle2).v();
            adView = new AdView(O0);
            try {
                if (zE) {
                    this.N = adView;
                    this.V = wVar;
                    this.R = true;
                    this.T = zF;
                } else {
                    this.O = adView;
                    this.W = wVar;
                    this.S = true;
                    this.U = zF;
                }
                adView.setBackgroundColor(-1);
                y3(adView, zF);
                this.a.addView(adView);
                adView.f(bannerAdRequestV, new n(this, adView));
                if (ymVar != null) {
                    ymVar.a(true);
                }
            } catch (Exception e2) {
                e = e2;
                Log.e("Ads", "Banr ad err:" + e.getMessage());
                if (adView != null) {
                    this.a.removeView(adView);
                    adView.e();
                    if (zE) {
                        this.N = null;
                        z = false;
                        this.R = false;
                        if (!this.S) {
                            this.P = false;
                        }
                    } else {
                        z = false;
                        this.O = null;
                        this.S = false;
                        if (!this.R) {
                            this.P = false;
                        }
                    }
                } else {
                    z = false;
                }
                if (ymVar != null) {
                    ymVar.a(z);
                }
            }
        } catch (Exception e3) {
            e = e3;
            adView = null;
        }
    }

    public void M3(final m32 m32Var) {
        if (!this.K || this.J || n23.F() < this.l0) {
            if (m32Var != null) {
                m32Var.q0();
            }
        } else if (this.d0 == null && this.e0 == null) {
            if (m32Var != null) {
                m32Var.q0();
            }
            s3();
        } else {
            this.k0 = m32Var;
            this.f = true;
            runOnUiThread(new Runnable() { // from class: ge
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O2(m32Var);
                }
            });
        }
    }

    public final void N1() {
        InterstitialAd interstitialAd = this.d0;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.d0 = null;
        }
    }

    public final /* synthetic */ void N2(String str, final int i2, final y yVar) {
        try {
            View viewInflate = LayoutInflater.from(O0).inflate(tz1.a, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(rz1.c);
            byte[] bArrDecode = Base64.decode(str, 0);
            float width = 900.0f / r7.getWidth();
            imageView.setImageBitmap(Bitmap.createScaledBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length), (int) (r7.getWidth() * width), (int) (r7.getHeight() * width), true));
            final EditText editText = (EditText) viewInflate.findViewById(rz1.d);
            Button button = (Button) viewInflate.findViewById(rz1.b);
            getResources();
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setMessage(xz1.O0);
            builder.setView(viewInflate);
            final AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            button.setOnClickListener(new View.OnClickListener() { // from class: jg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    App.J(editText, i2, alertDialogCreate, yVar, view);
                }
            });
            ((Button) viewInflate.findViewById(rz1.a)).setOnClickListener(new View.OnClickListener() { // from class: kg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            alertDialogCreate.show();
        } catch (Exception unused) {
        }
    }

    public void N3(String str) {
        Q3(null, str, null);
    }

    public final void O1() {
        InterstitialAd interstitialAd = this.e0;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.e0 = null;
        }
    }

    public final /* synthetic */ void O2(m32 m32Var) {
        try {
            InterstitialAd interstitialAd = this.d0;
            if (interstitialAd == null && this.e0 == null) {
                if (m32Var != null) {
                    m32Var.q0();
                }
                this.f = false;
                s3();
                return;
            }
            if (interstitialAd == null) {
                interstitialAd = this.e0;
            }
            interstitialAd.show(this);
            s3();
        } catch (Exception e2) {
            Log.e("Ads", "excp: " + e2.getLocalizedMessage());
            if (m32Var != null) {
                m32Var.q0();
            }
            this.f = false;
        }
    }

    public void O3(String str, m32 m32Var) {
        Q3(null, str, m32Var);
    }

    public final void P1() {
        RewardedAd rewardedAd = this.Y;
        if (rewardedAd != null) {
            rewardedAd.destroy();
            this.Y = null;
        }
    }

    public final /* synthetic */ void P2(String str, String str2, final m32 m32Var) {
        try {
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            if (str != null && !str.equals("")) {
                builder.setTitle(str);
            }
            if (str2 != null && !str2.equals("")) {
                builder.setMessage(str2);
            }
            builder.setCancelable(m32Var == null);
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: pe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    App.L(m32Var, dialogInterface, i2);
                }
            });
            R1(builder.create());
        } catch (Exception unused) {
        }
    }

    public void P3(String str, String str2) {
        Q3(str, str2, null);
    }

    public final void Q1() {
        RewardedAd rewardedAd = this.Z;
        if (rewardedAd != null) {
            rewardedAd.destroy();
            this.Z = null;
        }
    }

    public final /* synthetic */ void Q2(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        S3(yn1.c(i2), yn1.b(i3), true);
    }

    public void Q3(final String str, final String str2, final m32 m32Var) {
        runOnUiThread(new Runnable() { // from class: wf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.P2(str, str2, m32Var);
            }
        });
    }

    public final void R1(AlertDialog alertDialog) {
        try {
            alertDialog.getWindow().setFlags(8, 8);
            alertDialog.show();
            alertDialog.getWindow().getDecorView().setSystemUiVisibility(5894);
            alertDialog.getWindow().clearFlags(8);
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void R2(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        S3(yn1.e(i2), yn1.d(i3), true);
    }

    public void R3(y yVar) {
        m1(3, yVar, null, false, false);
    }

    public void S1(String str, String str2, String str3, zl zlVar) {
        J0 = str;
        K0 = zlVar;
        l3(str);
    }

    public final /* synthetic */ void S2(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        S3(yn1.e(i2), yn1.d(i3), true);
    }

    public void S3(final int i2, final int i3, final boolean z) {
        runOnUiThread(new Runnable() { // from class: ue
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U2(i2, i3, z);
            }
        });
    }

    public final AdSize T1() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels == 0 || displayMetrics.heightPixels == 0) {
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        return AppView.m < 1.4f ? AdSize.b(this, i2) : AdSize.f(this, i2);
    }

    public final /* synthetic */ void T2(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        S3(yn1.c(i2), yn1.b(i3), true);
    }

    public void T3(boolean z, y yVar, String str, boolean z2, boolean z3) {
        m1(z ? 1 : 2, yVar, str, z2, z3);
    }

    public int U1() {
        return Calendar.getInstance().get(1) - 12;
    }

    public final /* synthetic */ void U2(final int i2, final int i3, boolean z) {
        try {
            boolean z2 = N0 < 23;
            AlertDialog.Builder builder = z2 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setTitle(i2).setMessage(i3);
            builder.setNeutralButton("OK", new DialogInterface.OnClickListener() { // from class: ye
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i4) {
                    dialogInterface.cancel();
                }
            });
            if (z) {
                if (z2) {
                    builder.setNegativeButton(">", new DialogInterface.OnClickListener() { // from class: af
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.Q2(i2, i3, dialogInterface, i4);
                        }
                    }).setPositiveButton("<", new DialogInterface.OnClickListener() { // from class: bf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.R2(i2, i3, dialogInterface, i4);
                        }
                    });
                } else {
                    builder.setNegativeButton("<", new DialogInterface.OnClickListener() { // from class: cf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.S2(i2, i3, dialogInterface, i4);
                        }
                    }).setPositiveButton(">", new DialogInterface.OnClickListener() { // from class: df
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.T2(i2, i3, dialogInterface, i4);
                        }
                    });
                }
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            int iF = yn1.f(i2);
            int iG = yn1.g(i2);
            if (iF > 0) {
                ((zn1) AppView.s).I0(iF, iG);
            }
            R1(alertDialogCreate);
        } catch (Exception unused) {
        }
    }

    public void U3() {
        runOnUiThread(new Runnable() { // from class: fe
            @Override // java.lang.Runnable
            public final void run() {
                this.a.V2();
            }
        });
    }

    public float V1(boolean z) {
        return p2(z) ? T1().e(this) / AppView.l : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final /* synthetic */ void V2() {
        UserMessagingPlatform.c(this, new ConsentForm.OnConsentFormDismissedListener() { // from class: ef
            public final void a(FormError formError) {
                App.a(formError);
            }
        });
    }

    public void V3(final String str, final String str2, final ym ymVar) {
        runOnUiThread(new Runnable() { // from class: ve
            @Override // java.lang.Runnable
            public final void run() {
                this.a.W2(str, str2, ymVar);
            }
        });
    }

    public final /* synthetic */ void W2(String str, String str2, final ym ymVar) {
        try {
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            if (str != null && !str.equals("")) {
                builder.setTitle(str);
            }
            if (str2 != null && !str2.equals("")) {
                builder.setMessage(str2);
            }
            builder.setPositiveButton(xz1.V6, new DialogInterface.OnClickListener() { // from class: of
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    App.P(ymVar, dialogInterface, i2);
                }
            });
            builder.setNegativeButton(xz1.x3, new DialogInterface.OnClickListener() { // from class: pf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    App.d(ymVar, dialogInterface, i2);
                }
            });
            builder.setCancelable(false);
            R1(builder.create());
        } catch (Exception unused) {
        }
    }

    public void W3(y yVar, String str) {
        k1(1, yVar, str, false);
    }

    public final /* synthetic */ void X2(m32 m32Var) {
        try {
            RewardedAd rewardedAd = this.Y;
            if (rewardedAd == null && this.Z == null) {
                P3(null, X1(xz1.A3));
                t3();
                return;
            }
            if (rewardedAd == null) {
                rewardedAd = this.Z;
            }
            rewardedAd.show(this, new p(this, m32Var));
            t3();
        } catch (Exception unused) {
        }
    }

    public void X3(final m32 m32Var) {
        if (this.K) {
            runOnUiThread(new Runnable() { // from class: xe
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.X2(m32Var);
                }
            });
        }
    }

    public final /* synthetic */ void Y2(c62 c62Var) {
        int iD = c62Var.d();
        this.j.D.p.a(iD);
        AppView.s.P();
        StringBuilder sb = new StringBuilder();
        sb.append(X1(xz1.W6).replace("#", iD + ""));
        sb.append(" ^_^");
        this.v0 = sb.toString();
    }

    public void Y3(int i2) {
        X3(new me(this, new c62(i2)));
    }

    public Bitmap Z1(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final /* synthetic */ void Z2(final c62 c62Var) {
        runOnUiThread(new Runnable() { // from class: uf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y2(c62Var);
            }
        });
    }

    public void Z3(int i2) {
        X3(new eg(this, new c62(i2)));
    }

    public void a2(pr2 pr2Var) {
        if (N0 >= 33) {
            i1(pr2Var);
        } else {
            x1("android.permission.WRITE_EXTERNAL_STORAGE", 2, new h(this, pr2Var));
        }
    }

    public final /* synthetic */ void a3(c62 c62Var) {
        int iD = c62Var.d();
        zp2 zp2Var = this.j;
        double d2 = zp2Var.x + iD;
        zp2Var.x = d2;
        if (d2 > 100.0d) {
            zp2Var.x = 100.0d;
        }
        if (zp2Var.x > 30.0d) {
            zp2Var.z = false;
        }
    }

    public void a4(final int i2, final int i3, final boolean z) {
        runOnUiThread(new Runnable() { // from class: we
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g3(i2, i3, z);
            }
        });
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        try {
            this.m0 = defaultSharedPreferences.getString("pL", "");
        } catch (Exception unused) {
        }
        try {
            this.n0 = defaultSharedPreferences.getString("pLC", "");
        } catch (Exception unused2) {
        }
        if (this.m0.equals("")) {
            return;
        }
        Locale locale = !this.n0.equals("") ? new Locale(this.m0, this.n0) : new Locale(this.m0);
        Locale.setDefault(locale);
        Configuration configuration = new Configuration();
        configuration.setLocale(locale);
        applyOverrideConfiguration(configuration);
    }

    public String b2(String str) {
        try {
            Resources resources = getResources();
            return resources.getString(resources.getIdentifier(str, "string", getPackageName()));
        } catch (Exception unused) {
            return str;
        }
    }

    public final /* synthetic */ void b3(final c62 c62Var) {
        runOnUiThread(new Runnable() { // from class: fg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a3(c62Var);
            }
        });
    }

    public void b4(y yVar) {
        k1(3, yVar, null, false);
    }

    public final /* synthetic */ void c3(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        a4(k42.c(i2), k42.b(i3), true);
    }

    public void c4(y yVar) {
        l1(2, yVar, null, false, false);
    }

    public int d2() {
        return Calendar.getInstance().get(1) - 17;
    }

    public final /* synthetic */ void d3(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        a4(k42.e(i2), k42.d(i3), true);
    }

    public void d4(final String str, final String str2, final boolean z, final String str3, final boolean z2, final hr2 hr2Var) {
        runOnUiThread(new Runnable() { // from class: re
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h3(z, z2, hr2Var, str, str2, str3);
            }
        });
    }

    public int e2() {
        if (this.E == 0) {
            return 0;
        }
        return Calendar.getInstance().get(1) - this.E;
    }

    public final /* synthetic */ void e3(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        a4(k42.e(i2), k42.d(i3), true);
    }

    public void e4(final String str) {
        runOnUiThread(new Runnable() { // from class: ee
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i3(str);
            }
        });
    }

    public boolean f2() {
        return this.a0;
    }

    public final /* synthetic */ void f3(int i2, int i3, DialogInterface dialogInterface, int i4) {
        dialogInterface.cancel();
        a4(k42.c(i2), k42.b(i3), true);
    }

    public void f4(n43 n43Var, m32 m32Var) {
        g4();
        x1("android.permission.RECORD_AUDIO", 1, new c(this, n43Var, m32Var));
    }

    public final boolean g2() {
        return this.d0 != null || this.g0 || this.e0 != null || this.h0;
    }

    public final /* synthetic */ void g3(final int i2, final int i3, boolean z) {
        try {
            boolean z2 = N0 < 23;
            AlertDialog.Builder builder = z2 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setTitle(i2).setMessage(i3);
            builder.setNeutralButton("OK", new DialogInterface.OnClickListener() { // from class: gf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i4) {
                    dialogInterface.cancel();
                }
            });
            if (z) {
                if (z2) {
                    builder.setNegativeButton(">", new DialogInterface.OnClickListener() { // from class: hf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.c3(i2, i3, dialogInterface, i4);
                        }
                    }).setPositiveButton("<", new DialogInterface.OnClickListener() { // from class: jf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.d3(i2, i3, dialogInterface, i4);
                        }
                    });
                } else {
                    builder.setNegativeButton("<", new DialogInterface.OnClickListener() { // from class: kf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.e3(i2, i3, dialogInterface, i4);
                        }
                    }).setPositiveButton(">", new DialogInterface.OnClickListener() { // from class: mf
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            this.a.f3(i2, i3, dialogInterface, i4);
                        }
                    });
                }
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            int iF = k42.f(i2);
            if (iF > 0) {
                ((m42) AppView.s).y0(iF);
            }
            R1(alertDialogCreate);
        } catch (Exception unused) {
        }
    }

    public void g4() {
        l43 l43Var = this.q;
        if (l43Var != null) {
            l43Var.b = false;
            this.q = null;
        }
    }

    public final boolean h2() {
        return this.Y != null || this.b0 || this.Z != null || this.c0;
    }

    public final /* synthetic */ void h3(boolean z, boolean z2, hr2 hr2Var, String str, String str2, String str3) {
        try {
            AlertDialog alertDialogCreate = (N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert)).create();
            alertDialogCreate.setCancelable(false);
            View viewInflate = LayoutInflater.from(O0).inflate(z ? tz1.d : tz1.c, (ViewGroup) null);
            EditText editText = (EditText) viewInflate.findViewById(rz1.j);
            ((Button) viewInflate.findViewById(rz1.i)).setOnClickListener(new r(this, editText, z2, hr2Var, alertDialogCreate));
            ((Button) viewInflate.findViewById(rz1.h)).setOnClickListener(new s(this, alertDialogCreate));
            alertDialogCreate.setView(viewInflate);
            if (str != null && !str.equals("")) {
                alertDialogCreate.setTitle(str);
            }
            if (str2 != null && !str2.equals("")) {
                alertDialogCreate.setMessage(str2);
            }
            if (str3 != null && !str3.equals("")) {
                editText.setText(str3);
            }
            alertDialogCreate.show();
        } catch (Exception unused) {
        }
    }

    public boolean h4() {
        return ((SensorManager) getSystemService("sensor")).getDefaultSensor(1) != null;
    }

    public final void i1(pr2 pr2Var) {
        try {
            File file = new File(O0.getExternalFilesDir(null).getAbsolutePath(), "Photos");
            file.mkdirs();
            File[] fileArrListFiles = file.listFiles(new i());
            Arrays.sort(fileArrListFiles, new j());
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getAbsolutePath());
            }
            if (pr2Var != null) {
                pr2Var.a(arrayList);
            }
        } catch (Exception unused) {
        }
    }

    public void i2() {
        this.P = false;
        this.a.post(new Runnable() { // from class: oe
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C2();
            }
        });
    }

    public final /* synthetic */ void i3(String str) {
        Toast.makeText(this, str, 1).show();
    }

    public boolean i4() {
        fm fmVar = this.G;
        return fmVar != null && fmVar.A();
    }

    public final void j1(Bitmap bitmap, String str, ir2 ir2Var) {
        new g(this, bitmap, str, ir2Var).start();
    }

    public final void j2() {
        VunglePrivacySettings.setCCPAStatus(false);
        VunglePrivacySettings.setGDPRStatus(false, "1.0.0");
        l2();
        MetaData metaData = new MetaData(this);
        Boolean bool = Boolean.FALSE;
        metaData.set("gdpr.consent", bool);
        metaData.commit();
        MetaData metaData2 = new MetaData(this);
        metaData2.set("privacy.consent", bool);
        metaData2.commit();
        new Thread(new Runnable() { // from class: og
            @Override // java.lang.Runnable
            public final void run() {
                this.a.E2();
            }
        }).start();
    }

    public final /* synthetic */ void j3(boolean z) {
        this.b.setVisibility(z ? 0 : 8);
        if (z) {
            this.c.setText(X1(xz1.U2) + "...");
        }
    }

    public final void k1(final int i2, final y yVar, final String str, final boolean z) {
        runOnUiThread(new Runnable() { // from class: qf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r2(i2, str, z, yVar);
            }
        });
    }

    public final void k2() {
        m2();
    }

    public boolean k4() {
        return getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    public final void l1(final int i2, final y yVar, final String str, final boolean z, final boolean z2) {
        runOnUiThread(new Runnable() { // from class: tf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s2(i2, z2, z, str, yVar);
            }
        });
    }

    public final void l2() {
        InneractiveAdManager.setGdprConsent(false);
        InneractiveAdManager.setUSPrivacyString("1YYN");
        InneractiveAdManager.setLgpdConsent(false);
    }

    public final void l3(String str) {
        l4(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId(str).setProductType("inapp").build());
        this.A.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(arrayList).build(), new u(this, this));
    }

    public void l4(final boolean z) {
        this.a.post(new Runnable() { // from class: lg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j3(z);
            }
        });
    }

    public final void m1(final int i2, final y yVar, final String str, final boolean z, final boolean z2) {
        runOnUiThread(new Runnable() { // from class: nf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v2(i2, z2, str, z, yVar);
            }
        });
    }

    public final void m2() {
        BillingClient billingClientBuild = BillingClient.newBuilder(this).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().setListener(this).build();
        this.A = billingClientBuild;
        billingClientBuild.startConnection(new t());
    }

    public final void m3() {
        if (N0 >= 33 || p3("android.permission.WRITE_EXTERNAL_STORAGE")) {
            try {
                File file = new File(Environment.getExternalStorageDirectory(), "Pou");
                file.mkdirs();
                File[] fileArrListFiles = file.listFiles(new d());
                Arrays.sort(fileArrListFiles, new e());
                for (File file2 : fileArrListFiles) {
                    String absolutePath = file2.getAbsolutePath();
                    E3(Z1(absolutePath), n23.p(absolutePath), null);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void n1() {
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        this.x0 = sensorManager;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), 1);
    }

    public final void n3() {
        w3();
        if (this.a0 && !h2()) {
            t3();
        }
        if (!this.f0 || g2()) {
            return;
        }
        s3();
    }

    public boolean o1() {
        return this.K;
    }

    public boolean o2() {
        int i2 = this.E;
        return i2 == 0 || i2 >= U1();
    }

    public void o3(String str) {
        try {
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                str = "http://".concat(str);
            }
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        m32 m32Var;
        if (i2 == 1) {
            if (i3 != -1 || (m32Var = this.H) == null) {
                return;
            }
            m32Var.q0();
            return;
        }
        if (i2 == 5) {
            if (i3 == -1) {
                ae3.a(intent.getParcelableExtra(""));
            }
        } else {
            if (i2 != 6) {
                return;
            }
            if (i3 == -1 && intent.getIntExtra("RESPONSE_CODE", -1) == 0) {
                K0.a();
            }
            new Thread(new v()).start();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onConsumeResponse(BillingResult billingResult, String str) {
        l4(false);
        if (billingResult.getResponseCode() == 0 && str.equals(L0)) {
            K0.a();
            J0 = "";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(70:6|(1:10)|11|142|12|15|(2:191|16)|19|(2:177|20)|23|(3:149|24|144)|(63:26|(1:28)(1:29)|30|(1:32)(1:33)|34|(0)(1:39)|44|(3:46|(3:48|(1:50)(1:51)|52)|53)(7:54|155|55|183|56|189|57)|169|58|175|59|161|60|147|61|(1:63)(1:64)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(1:85)|86|(2:88|(1:90))|163|91|92|(3:96|(1:98)(1:99)|100)|101|(1:105)|106|(1:108)|109|(1:111)(1:112)|113|(1:117)|118|119)(1:40)|43|44|(0)(0)|169|58|175|59|161|60|147|61|(0)(0)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(2:83|85)|86|(0)|163|91|92|(4:94|96|(0)(0)|100)(0)|101|(2:103|105)|106|(0)|109|(0)(0)|113|(2:115|117)|118|119) */
    /* JADX WARN: Can't wrap try/catch for region: R(72:6|(1:10)|11|142|12|15|(2:191|16)|19|(2:177|20)|23|149|24|144|(63:26|(1:28)(1:29)|30|(1:32)(1:33)|34|(0)(1:39)|44|(3:46|(3:48|(1:50)(1:51)|52)|53)(7:54|155|55|183|56|189|57)|169|58|175|59|161|60|147|61|(1:63)(1:64)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(1:85)|86|(2:88|(1:90))|163|91|92|(3:96|(1:98)(1:99)|100)|101|(1:105)|106|(1:108)|109|(1:111)(1:112)|113|(1:117)|118|119)(1:40)|43|44|(0)(0)|169|58|175|59|161|60|147|61|(0)(0)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(2:83|85)|86|(0)|163|91|92|(4:94|96|(0)(0)|100)(0)|101|(2:103|105)|106|(0)|109|(0)(0)|113|(2:115|117)|118|119) */
    /* JADX WARN: Can't wrap try/catch for region: R(73:6|(1:10)|11|142|12|15|(2:191|16)|19|177|20|23|149|24|144|(63:26|(1:28)(1:29)|30|(1:32)(1:33)|34|(0)(1:39)|44|(3:46|(3:48|(1:50)(1:51)|52)|53)(7:54|155|55|183|56|189|57)|169|58|175|59|161|60|147|61|(1:63)(1:64)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(1:85)|86|(2:88|(1:90))|163|91|92|(3:96|(1:98)(1:99)|100)|101|(1:105)|106|(1:108)|109|(1:111)(1:112)|113|(1:117)|118|119)(1:40)|43|44|(0)(0)|169|58|175|59|161|60|147|61|(0)(0)|65|153|66|181|67|187|68|167|69|173|70|159|71|165|72|145|73|74|151|75|76|179|77|185|78|79|171|80|81|(2:83|85)|86|(0)|163|91|92|(4:94|96|(0)(0)|100)(0)|101|(2:103|105)|106|(0)|109|(0)(0)|113|(2:115|117)|118|119) */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0235  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        String string;
        int i2;
        boolean z;
        int i3;
        super.onCreate(bundle);
        try {
            if (getPackageManager().getPackageInfo(getPackageName(), 0).packageName.equals("me.pou.app")) {
                O0 = this;
                P0 = getAssets();
                N0 = Build.VERSION.SDK_INT;
                setRequestedOrientation(1);
                AppView.a();
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                if (displayMetrics.widthPixels == 0 || displayMetrics.heightPixels == 0) {
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                }
                this.e = displayMetrics.density;
                H0 = ((WindowManager) getSystemService("window")).getDefaultDisplay().getOrientation();
                try {
                    this.z = Typeface.createFromAsset(getAssets(), "fonts/Pou.ttf");
                } catch (Exception unused) {
                    this.z = Typeface.DEFAULT;
                }
                k2();
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
                try {
                    string = defaultSharedPreferences.getString("session", "");
                } catch (Exception unused2) {
                    string = "";
                }
                this.h = new ea2(this, string);
                try {
                    this.i = defaultSharedPreferences.getString("nickname", "");
                } catch (Exception unused3) {
                    this.i = "";
                }
                this.j = new zp2(false);
                try {
                    i3 = defaultSharedPreferences.getInt("version", 0);
                    i2 = defaultSharedPreferences.getInt("revision", 0);
                } catch (Exception unused4) {
                    i2 = 0;
                }
                if (i3 > 0) {
                    String string2 = defaultSharedPreferences.getString("state", "");
                    String string3 = defaultSharedPreferences.getString(i3 < 3 ? "stateCheck" : "check", "");
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(string2);
                    sb.append(i3 < 3 ? "" : this.h.f);
                    if (string3.equals(C1(sb.toString())) && this.j.f(string2, i3, i2)) {
                        z = false;
                    }
                    if (z) {
                        this.j.l(System.currentTimeMillis() / 1000.0d, (g33) null);
                        try {
                            this.j.c = defaultSharedPreferences.getBoolean("uploadMyState", false);
                        } catch (Exception unused5) {
                        }
                        try {
                            this.j.d = defaultSharedPreferences.getBoolean("uploadMyThumb", false);
                        } catch (Exception unused6) {
                        }
                        try {
                            this.l = defaultSharedPreferences.getLong("lastStateUploadTime", 0L);
                        } catch (Exception unused7) {
                        }
                    } else {
                        if (!this.h.f.equals("")) {
                            this.r0 = true;
                            o1 o1Var = this.h.g;
                            this.u0 = o1Var != null ? o1Var.k : "";
                        }
                        this.j.o();
                        this.h.f = "";
                        this.i = "";
                    }
                    this.o = defaultSharedPreferences.getBoolean("muteSound", false);
                    this.p = defaultSharedPreferences.getBoolean("muteMusic", false);
                    this.r = defaultSharedPreferences.getBoolean("disableMicro", false);
                    this.s = defaultSharedPreferences.getBoolean("disableNotifications", N0 < 33);
                    this.q0 = defaultSharedPreferences.getBoolean("askedToEnableNotifs", false);
                    this.t = defaultSharedPreferences.getBoolean("disablePersonalizedAds", false);
                    this.u = defaultSharedPreferences.getBoolean("decidedOnPersonalizedAds", false);
                    this.v = defaultSharedPreferences.getInt("gameColors", 1);
                    this.w = defaultSharedPreferences.getInt("lPS", 1);
                    this.x = defaultSharedPreferences.getInt("lGS", 3);
                    this.y = defaultSharedPreferences.getBoolean("hSFLD", false);
                    this.J = defaultSharedPreferences.getBoolean("dA", false);
                    B1();
                    this.M = defaultSharedPreferences.getLong("lDCF", 0L);
                    float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    f2 = defaultSharedPreferences.getFloat("density", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.E = defaultSharedPreferences.getInt("yOB", 0);
                    F3(this.E, false);
                    M0 = defaultSharedPreferences.getBoolean("pHA", r3());
                    if (i2 < 256 && r3()) {
                        M0 = true;
                    }
                    this.m = new ap2(this);
                    this.n = new pf1(this);
                    setVolumeControlStream(3);
                    this.F = new g73(this);
                    if (N0 >= 5) {
                        fm fmVar = new fm(this);
                        this.G = fmVar;
                        if (fmVar.A()) {
                            registerReceiver(this.G.u(), this.G.t());
                        }
                    }
                    this.I = defaultSharedPreferences.getBoolean("bluetoothPrefered", false);
                    if (i2 == 285 || f2 != this.e) {
                        F1(i2 >= 282);
                    }
                    if (defaultSharedPreferences.contains("start") && N0 < 31) {
                        M0 = false;
                    }
                    SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
                    editorEdit.putBoolean("start", true);
                    editorEdit.apply();
                    FrameLayout frameLayout = new FrameLayout(new ContextThemeWrapper(this, R.style.Theme.DeviceDefault));
                    this.a = frameLayout;
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    setContentView(this.a);
                    AppView appView = new AppView(this);
                    this.d = appView;
                    appView.setSystemUiVisibility(4102);
                    this.a.addView(this.d);
                    zp2 zp2Var = this.j;
                    this.d.r(new m42(this, zp2Var, zp2Var.e()), null);
                    J1();
                    if (Build.VERSION.SDK_INT >= 36) {
                        sh.a(getOnBackInvokedDispatcher(), 0, new OnBackInvokedCallback() { // from class: ze
                            @Override // android.window.OnBackInvokedCallback
                            public final void onBackInvoked() {
                                AppView.s.u();
                            }
                        });
                    }
                    j2();
                    this.l0 = n23.F() + (!this.g ? 300L : 120L);
                    this.w0 = ((PowerManager) getSystemService("power")).newWakeLock(26, "pou:wakelock");
                    if (i2 > 0 && i2 < 241) {
                        m3();
                    }
                    this.y0 = true;
                }
                this.g = true;
                z = true;
                if (z) {
                }
                this.o = defaultSharedPreferences.getBoolean("muteSound", false);
                this.p = defaultSharedPreferences.getBoolean("muteMusic", false);
                this.r = defaultSharedPreferences.getBoolean("disableMicro", false);
                this.s = defaultSharedPreferences.getBoolean("disableNotifications", N0 < 33);
                this.q0 = defaultSharedPreferences.getBoolean("askedToEnableNotifs", false);
                this.t = defaultSharedPreferences.getBoolean("disablePersonalizedAds", false);
                this.u = defaultSharedPreferences.getBoolean("decidedOnPersonalizedAds", false);
                this.v = defaultSharedPreferences.getInt("gameColors", 1);
                this.w = defaultSharedPreferences.getInt("lPS", 1);
                this.x = defaultSharedPreferences.getInt("lGS", 3);
                this.y = defaultSharedPreferences.getBoolean("hSFLD", false);
                this.J = defaultSharedPreferences.getBoolean("dA", false);
                B1();
                this.M = defaultSharedPreferences.getLong("lDCF", 0L);
                float f22 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                f22 = defaultSharedPreferences.getFloat("density", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.E = defaultSharedPreferences.getInt("yOB", 0);
                F3(this.E, false);
                M0 = defaultSharedPreferences.getBoolean("pHA", r3());
                if (i2 < 256) {
                    M0 = true;
                }
                this.m = new ap2(this);
                this.n = new pf1(this);
                setVolumeControlStream(3);
                this.F = new g73(this);
                if (N0 >= 5) {
                }
                this.I = defaultSharedPreferences.getBoolean("bluetoothPrefered", false);
                if (i2 == 285) {
                    F1(i2 >= 282);
                }
                if (defaultSharedPreferences.contains("start")) {
                    M0 = false;
                }
                SharedPreferences.Editor editorEdit2 = defaultSharedPreferences.edit();
                editorEdit2.putBoolean("start", true);
                editorEdit2.apply();
                FrameLayout frameLayout2 = new FrameLayout(new ContextThemeWrapper(this, R.style.Theme.DeviceDefault));
                this.a = frameLayout2;
                frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                setContentView(this.a);
                AppView appView2 = new AppView(this);
                this.d = appView2;
                appView2.setSystemUiVisibility(4102);
                this.a.addView(this.d);
                zp2 zp2Var2 = this.j;
                this.d.r(new m42(this, zp2Var2, zp2Var2.e()), null);
                J1();
                if (Build.VERSION.SDK_INT >= 36) {
                }
                j2();
                this.l0 = n23.F() + (!this.g ? 300L : 120L);
                this.w0 = ((PowerManager) getSystemService("power")).newWakeLock(26, "pou:wakelock");
                if (i2 > 0) {
                    m3();
                }
                this.y0 = true;
            }
        } catch (PackageManager.NameNotFoundException unused8) {
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.m.g();
        this.n.c();
        if (i4()) {
            try {
                unregisterReceiver(this.G.u());
            } catch (Exception unused) {
            }
        }
        z3();
        P1();
        Q1();
        N1();
        O1();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        g33 g33Var = AppView.s;
        if (g33Var != null && !this.f) {
            if (i2 == 4) {
                g33Var.u();
                return true;
            }
            if (i2 == 82) {
                g33Var.v();
                return true;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        B3(this.j.c && this.l < System.currentTimeMillis() - 86400000, this.j.d, true, false, null);
        if (this.w0.isHeld()) {
            this.w0.release();
        }
        this.d.g();
        g4();
        if (!this.s) {
            try {
                startService(new Intent(getApplicationContext(), (Class<?>) NotificationsService.class));
            } catch (Exception unused) {
            }
        }
        super.onPause();
    }

    @Override // com.samsungapps.plasma.PlasmaListener
    public void onPurchaseItemFinished(int i2, int i3, PurchasedItemInformation purchasedItemInformation) {
        if (i2 == this.B && i3 == 0) {
            K0.a();
            this.B = 0;
        }
    }

    public void onPurchasesUpdated(BillingResult billingResult, List list) {
        if (billingResult.getResponseCode() != 0 || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            I1((Purchase) it.next());
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        ym ymVar;
        if (this.o0 == i2 && (ymVar = this.p0) != null) {
            if (iArr.length > 0) {
                for (int i3 : iArr) {
                    if (i3 != 0) {
                        this.p0.a(false);
                        return;
                    }
                }
                this.p0.a(true);
            } else {
                ymVar.a(false);
            }
            this.p0 = null;
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        stopService(new Intent(this, (Class<?>) NotificationsService.class));
        ((NotificationManager) getSystemService("notification")).cancelAll();
        if (!this.y0) {
            this.j.l(System.currentTimeMillis() / 1000.0d, AppView.s);
        }
        try {
            this.w0.acquire();
        } catch (SecurityException unused) {
        }
        boolean z = Settings.System.getInt(getContentResolver(), "airplane_mode_on", 0) != 0;
        if (this.o || z) {
            this.m.h(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            this.m.h(ap2.d);
        }
        if (this.p || z) {
            this.n.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            this.n.e(pf1.d);
        }
        this.d.h(this.y0);
        if (this.s0) {
            this.s0 = false;
            int iD = this.j.D.n.d();
            if (iD < hv.B()) {
                int iB = hv.B() - iD;
                this.j.D.n.a(iB);
                AppView.s.P();
                P3(X1(xz1.c6) + " ^_^", X1(xz1.W6).replace("#", iB + ""));
            }
        }
        if (this.t0) {
            this.t0 = false;
            int iD2 = this.j.D.o.d();
            if (iD2 < hv.C()) {
                int iC = hv.C() - iD2;
                this.j.D.o.a(iC);
                AppView.s.P();
                P3(X1(xz1.c6) + " ^_^", X1(xz1.W6).replace("#", iC + ""));
            }
        }
        v3();
        if (N0 < 30) {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(5894);
            decorView.setOnSystemUiVisibilityChangeListener(new k(this, decorView));
        }
        if (this.y0) {
            this.y0 = false;
        }
        super.onResume();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AppView.s.y(sensorEvent);
    }

    @Override // android.app.Activity
    public void onStop() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            editorEdit.remove("start");
            editorEdit.apply();
        }
        super.onStop();
    }

    public void p1() {
        this.f0 = true;
        if (g2()) {
            return;
        }
        s3();
    }

    public boolean p2(boolean z) {
        return this.P && this.Q == z;
    }

    public boolean p3(String str) {
        return m10.a(this, str) == 0;
    }

    public void q1() {
        this.a0 = true;
        if (h2()) {
            return;
        }
        t3();
    }

    public boolean q2() {
        int i2 = this.E;
        return i2 == 0 || i2 >= d2();
    }

    public final /* synthetic */ void r2(int i2, String str, boolean z, final y yVar) {
        try {
            View viewInflate = LayoutInflater.from(O0).inflate(tz1.b, (ViewGroup) null);
            final EditText editText = (EditText) viewInflate.findViewById(rz1.g);
            Button button = (Button) viewInflate.findViewById(rz1.f);
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setView(viewInflate);
            if (i2 == 1) {
                builder.setTitle(xz1.T0);
                builder.setMessage(xz1.L0);
                editText.setHint(xz1.G0);
                editText.setText(str);
            } else if (i2 == 2) {
                builder.setTitle(xz1.T0);
                if (z) {
                    builder.setMessage(xz1.H0);
                }
                editText.setText(str);
            } else if (i2 == 3) {
                builder.setTitle(xz1.Q0);
            }
            final AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            button.setOnClickListener(new View.OnClickListener() { // from class: cg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    App.i(editText, alertDialogCreate, yVar, view);
                }
            });
            ((Button) viewInflate.findViewById(rz1.e)).setOnClickListener(new View.OnClickListener() { // from class: dg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            alertDialogCreate.show();
        } catch (Exception unused) {
        }
    }

    public boolean s1() {
        return this.K && !this.J;
    }

    public final /* synthetic */ void s2(int i2, boolean z, boolean z2, String str, final y yVar) {
        try {
            View viewInflate = LayoutInflater.from(O0).inflate(tz1.c, (ViewGroup) null);
            final EditText editText = (EditText) viewInflate.findViewById(rz1.j);
            Button button = (Button) viewInflate.findViewById(rz1.i);
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setView(viewInflate);
            if (i2 == 1) {
                builder.setTitle(xz1.X);
                if (z) {
                    builder.setMessage(xz1.v3);
                } else if (z2) {
                    builder.setMessage(xz1.u3);
                } else {
                    builder.setMessage(xz1.t3);
                }
                editText.setText(str);
            } else if (i2 == 2) {
                builder.setTitle(xz1.R0);
            }
            final AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            button.setOnClickListener(new View.OnClickListener() { // from class: ag
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    App.f(editText, alertDialogCreate, yVar, view);
                }
            });
            ((Button) viewInflate.findViewById(rz1.h)).setOnClickListener(new View.OnClickListener() { // from class: bg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            alertDialogCreate.show();
        } catch (Exception unused) {
        }
    }

    public final void s3() {
        if (this.K) {
            runOnUiThread(new Runnable() { // from class: se
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.G2();
                }
            });
        }
    }

    public boolean t1() {
        if (!this.b0 && this.Y == null && !this.c0 && this.Z == null) {
            t3();
        }
        return (this.Y == null && this.Z == null) ? false : true;
    }

    public final /* synthetic */ void t2(int i2, y yVar, String str, int i3) {
        m1(i2, yVar, str, true, false);
    }

    public final void t3() {
        if (this.K) {
            runOnUiThread(new Runnable() { // from class: ne
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.H2();
                }
            });
        }
    }

    public void u1(String str, String str2) {
        this.m0 = str;
        this.n0 = str2;
        runOnUiThread(new Runnable() { // from class: he
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w2();
            }
        });
    }

    public final /* synthetic */ void u2(AlertDialog alertDialog, final String str, final int i2, final y yVar, View view) {
        alertDialog.dismiss();
        this.h.h0(str, new x() { // from class: gg
            public final void a(int i3) {
                this.a.t2(i2, yVar, str, i3);
            }
        });
    }

    public boolean u3() {
        return UserMessagingPlatform.a(this).b() == ConsentInformation.PrivacyOptionsRequirementStatus.c;
    }

    public void v1(ym ymVar) {
        if (N0 >= 37) {
            x1("android.permission.ACCESS_LOCAL_NETWORK", 5, ymVar);
        } else if (ymVar != null) {
            ymVar.a(true);
        }
    }

    public final /* synthetic */ void v2(final int i2, boolean z, final String str, boolean z2, final y yVar) {
        boolean z3 = i2 == 1;
        boolean z4 = i2 == 3;
        try {
            View viewInflate = LayoutInflater.from(O0).inflate(z4 ? tz1.e : tz1.d, (ViewGroup) null);
            final EditText editText = (EditText) viewInflate.findViewById(rz1.m);
            Button button = (Button) viewInflate.findViewById(rz1.l);
            if (z3) {
                button.setText(xz1.X2);
            }
            Resources resources = getResources();
            AlertDialog.Builder builder = N0 < 23 ? new AlertDialog.Builder(this) : new AlertDialog.Builder(this, R.style.Theme.Material.Dialog.Alert);
            builder.setView(viewInflate);
            if (i2 == 1 || i2 == 2) {
                builder.setTitle(i2 == 1 ? xz1.U0 : xz1.S0);
                if (z) {
                    builder.setMessage(resources.getString(xz1.Z3).replace("#", str));
                } else if (z2) {
                    builder.setMessage(resources.getString(xz1.b4).replace("#", str));
                } else {
                    builder.setMessage(resources.getString(xz1.E0) + ":\n" + str);
                }
            } else if (i2 == 3) {
                builder.setTitle(xz1.P0);
                builder.setMessage(xz1.a4);
            }
            final AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            button.setOnClickListener(new View.OnClickListener() { // from class: vf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    App.K(editText, alertDialogCreate, yVar, view);
                }
            });
            ((Button) viewInflate.findViewById(rz1.k)).setOnClickListener(new View.OnClickListener() { // from class: xf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            if (!z4) {
                ((TextView) viewInflate.findViewById(rz1.n)).setOnClickListener(new View.OnClickListener() { // from class: yf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.u2(alertDialogCreate, str, i2, yVar, view);
                    }
                });
            }
            alertDialogCreate.show();
        } catch (Exception unused) {
        }
    }

    public final void v3() {
        if (this.A == null) {
            return;
        }
        this.A.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), new PurchasesResponseListener() { // from class: lf
            public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                this.a.I2(billingResult, list);
            }
        });
    }

    public void w1(ym ymVar) {
        if (N0 >= 33) {
            x1("android.permission.POST_NOTIFICATIONS", 4, ymVar);
        } else if (ymVar != null) {
            ymVar.a(true);
        }
    }

    public final /* synthetic */ void w2() {
        this.d.s();
        synchronized (this.d.c) {
            finish();
            startActivity(getIntent());
            overridePendingTransition(0, 0);
        }
    }

    public void w3() {
        if (this.K) {
            RequestConfiguration.Builder builderB = MobileAds.c().b();
            int iE2 = e2();
            boolean z = false;
            boolean z2 = iE2 < 13;
            boolean z3 = iE2 >= 18;
            if (!z2 && !z3) {
                z = true;
            }
            RequestConfiguration.MaxAdContentRating maxAdContentRating = RequestConfiguration.MaxAdContentRating.f;
            if (iE2 < 8) {
                maxAdContentRating = RequestConfiguration.MaxAdContentRating.c;
            } else if (z2) {
                maxAdContentRating = RequestConfiguration.MaxAdContentRating.d;
            } else if (z) {
                maxAdContentRating = RequestConfiguration.MaxAdContentRating.e;
            }
            builderB.d(maxAdContentRating);
            if (q2()) {
                builderB.c(AgeRestrictedTreatment.c);
            } else if (!u3() && this.u && this.t) {
                builderB.c(AgeRestrictedTreatment.c);
            } else {
                builderB.c(AgeRestrictedTreatment.b);
            }
            MobileAds.e(builderB.b());
            if (z2 && this.L) {
                z3();
                E1();
                D1();
            }
            this.L = !z2;
        }
    }

    public void x1(String str, int i2, ym ymVar) {
        y1(str, i2, null, ymVar);
    }

    public final /* synthetic */ void x2(String str, int i2) {
        u2.q(this, new String[]{str}, i2);
    }

    public final void x3(final m32 m32Var) {
        if (this.K) {
            final boolean zQ2 = q2();
            ConsentRequestParameters consentRequestParametersA = new ConsentRequestParameters.Builder().b((ConsentDebugSettings) null).c(zQ2).a();
            final ConsentInformation consentInformationA = UserMessagingPlatform.a(this);
            if (!zQ2 && !gz.a() && n23.o() >= this.M + 3) {
                this.M = n23.o();
                consentInformationA.reset();
            }
            consentInformationA.a(this, consentRequestParametersA, new ConsentInformation.OnConsentInfoUpdateSuccessListener() { // from class: ke
                public final void a() {
                    this.a.K2(consentInformationA, zQ2, m32Var);
                }
            }, new ConsentInformation.OnConsentInfoUpdateFailureListener() { // from class: le
                public final void a(FormError formError) {
                    App.D(formError);
                }
            });
            if (consentInformationA.c()) {
                n3();
                if (m32Var != null) {
                    m32Var.q0();
                }
            }
        }
    }

    public void y1(String str, int i2, String str2, ym ymVar) {
        this.p0 = null;
        if (m10.a(this, str) == 0) {
            ymVar.a(true);
            return;
        }
        this.o0 = i2;
        this.p0 = ymVar;
        if (str2 == null || str2.isEmpty()) {
            u2.q(this, new String[]{str}, i2);
        } else {
            O3(str2, new ie(this, str, i2));
        }
    }

    public final /* synthetic */ void y2(ArrayList arrayList, String[] strArr, int i2) {
        u2.q(this, (String[]) arrayList.toArray(strArr), i2);
    }

    public final void y3(AdView adView, boolean z) {
        adView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, (z ? 80 : 48) | 1));
    }

    public void z1(List list, int i2, ym ymVar) {
        A1(list, i2, null, ymVar);
    }

    public final /* synthetic */ void z2() {
        if (this.d0 != null || this.g0 || this.e0 != null || this.h0) {
            N1();
            O1();
            this.h0 = false;
            this.g0 = false;
        }
    }

    public void z3() {
        this.a.post(new Runnable() { // from class: mg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.L2();
            }
        });
        this.P = false;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class n implements AdLoadCallback {
        public final /* synthetic */ AdView a;
        public final /* synthetic */ App b;

        public n(App app, AdView adView) {
            this.a = adView;
            this.b = app;
        }

        public final /* synthetic */ void b(AdView adView) {
            AdView adView2 = this.b.N;
            App app = this.b;
            if (adView == adView2) {
                app.a.removeView(this.b.N);
                this.b.N.e();
                this.b.N = null;
                this.b.R = false;
                if (this.b.S) {
                    return;
                }
                this.b.P = false;
                return;
            }
            if (adView == app.O) {
                this.b.a.removeView(this.b.O);
                this.b.O.e();
                this.b.O = null;
                this.b.S = false;
                if (this.b.R) {
                    return;
                }
                this.b.P = false;
            }
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(BannerAd bannerAd) {
            bannerAd.setAdEventCallback(new a());
        }

        public void onAdFailedToLoad(LoadAdError loadAdError) {
            FrameLayout frameLayout = this.b.a;
            final AdView adView = this.a;
            frameLayout.post(new Runnable() { // from class: pg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(adView);
                }
            });
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements BannerAdEventCallback {
            public a() {
            }

            public void f() {
                n.this.b.runOnUiThread(new Runnable() { // from class: rg
                    @Override // java.lang.Runnable
                    public final void run() {
                        App.n.a.h();
                    }
                });
            }

            public void g() {
                n.this.b.runOnUiThread(new Runnable() { // from class: qg
                    @Override // java.lang.Runnable
                    public final void run() {
                        App.n.a.m();
                    }
                });
            }

            public static /* synthetic */ void h() {
            }

            public static /* synthetic */ void m() {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class o implements AdLoadCallback {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ App b;

        public o(App app, boolean z) {
            this.a = z;
            this.b = app;
        }

        public final /* synthetic */ void c(boolean z) {
            App app = this.b;
            if (z) {
                app.b0 = false;
            } else {
                app.c0 = false;
            }
        }

        public final /* synthetic */ void d(boolean z, RewardedAd rewardedAd) {
            App app = this.b;
            if (z) {
                if (app.b0) {
                    this.b.b0 = false;
                    this.b.P1();
                    this.b.Y = rewardedAd;
                }
            } else if (app.c0) {
                this.b.c0 = false;
                this.b.Q1();
                this.b.Z = rewardedAd;
            }
            rewardedAd.setAdEventCallback(new a(this, z));
        }

        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(final RewardedAd rewardedAd) {
            App app = this.b;
            final boolean z = this.a;
            app.runOnUiThread(new Runnable() { // from class: sg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(z, rewardedAd);
                }
            });
        }

        public void onAdFailedToLoad(LoadAdError loadAdError) {
            App app = this.b;
            final boolean z = this.a;
            app.runOnUiThread(new Runnable() { // from class: tg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(z);
                }
            });
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements RewardedAdEventCallback {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ o b;

            public a(o oVar, boolean z) {
                this.a = z;
                this.b = oVar;
            }

            public void b() {
                this.b.b.runOnUiThread(new Runnable() { // from class: vg
                    @Override // java.lang.Runnable
                    public final void run() {
                        App.o.a.n();
                    }
                });
            }

            public void e() {
                App app = this.b.b;
                final boolean z = this.a;
                app.runOnUiThread(new Runnable() { // from class: ug
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p(z);
                    }
                });
            }

            public void j(FullScreenContentError fullScreenContentError) {
                App app = this.b.b;
                final boolean z = this.a;
                app.runOnUiThread(new Runnable() { // from class: wg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.q(z);
                    }
                });
            }

            public final /* synthetic */ void p(boolean z) {
                if (this.b.b.v0 != null) {
                    App app = this.b.b;
                    app.P3(null, app.v0);
                    this.b.b.v0 = null;
                }
                this.b.b.t3();
                o oVar = this.b;
                if (z) {
                    oVar.b.P1();
                } else {
                    oVar.b.Q1();
                }
            }

            public final /* synthetic */ void q(boolean z) {
                o oVar = this.b;
                if (z) {
                    oVar.b.P1();
                } else {
                    oVar.b.Q1();
                }
            }

            public static /* synthetic */ void n() {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class t implements BillingClientStateListener {
        public t() {
        }

        public void onBillingSetupFinished(BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                App.this.v3();
            }
        }

        public void onBillingServiceDisconnected() {
        }
    }

    public static /* synthetic */ void D(FormError formError) {
    }

    public static /* synthetic */ void a(FormError formError) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // com.samsungapps.plasma.PlasmaListener
    public void onItemInformationListReceived(int i2, int i3, ArrayList arrayList) {
    }

    @Override // com.samsungapps.plasma.PlasmaListener
    public void onPurchaseItemInitialized(int i2, int i3, PurchaseTicket purchaseTicket) {
    }

    @Override // com.samsungapps.plasma.PlasmaListener
    public void onPurchasedItemInformationListReceived(int i2, int i3, ArrayList arrayList) {
    }
}
