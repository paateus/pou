package ads_mobile_sdk;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Process;
import android.webkit.CookieManager;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o21 {
    public static final defpackage.wx3 f = new defpackage.wx3();
    public static final AtomicReference g = new AtomicReference(null);
    public static final i12 h = new i12("^(ca-app-pub-[0-9]{16})~([0-9]{10})$");
    public static final i12 i = new i12("^(ca-app-pub-[a-zA-Z0-9\\-]+)/([a-zA-Z0-9_\\-]+)(/.*)?$");
    public static final i12 j = new i12("^/([0-9]+(?:,[0-9]+)*)(?:/.*)?$");
    public final Context a;
    public final f0 b;
    public final ex0 c;
    public final k0 d;
    public final Class e;

    public o21(Context context, f0 f0Var, ex0 ex0Var, k0 k0Var, Class cls) {
        context.getClass();
        f0Var.getClass();
        ex0Var.getClass();
        k0Var.getClass();
        cls.getClass();
        this.a = context;
        this.b = f0Var;
        this.c = ex0Var;
        this.d = k0Var;
        this.e = cls;
    }

    public final Intent a(Context context, defpackage.vp3 vp3Var) {
        context.getClass();
        vp3Var.getClass();
        Intent intent = new Intent(context, (Class<?>) this.e);
        Bundle bundle = new Bundle();
        k0 k0Var = this.d;
        k0Var.getClass();
        vp3Var.getClass();
        int andIncrement = k0Var.c.getAndIncrement();
        o20 o20Var = k0Var.a;
        j0 j0Var = new j0(k0Var, andIncrement, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        b21 b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(j0Var, null), 2, (Object) null);
        k0Var.d.put(Integer.valueOf(andIncrement), new i0(vp3Var, b21VarD));
        bundle.putInt("ad_activity_delegate", andIncrement);
        intent.putExtra("ad_activity_delegate_bundle", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public final boolean b(Uri uri) {
        uri.getClass();
        String host = uri.getHost();
        if (host != null) {
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            List listO = tv.o(new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"});
            listO.getClass();
            List list = (List) ex0Var.a("gads:google_ad_domain_suffixes", listO, yr.g);
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (as2.y(host, (String) it.next(), false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean c(Uri uri) {
        uri.getClass();
        if (!b(uri)) {
            return false;
        }
        String string = uri.toString();
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        List listE = sv.e("^[^?]*(/adview|/pcs/view).*");
        listE.getClass();
        List list = (List) ex0Var.a("gads:impression_url_pattern_match", listE, yr.g);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i12 i12Var = new i12((String) it.next());
            string.getClass();
            if (i12Var.a(string)) {
                return true;
            }
        }
        return false;
    }

    public final Map d(Uri uri) {
        String encodedQuery;
        uri.getClass();
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:uri_query_to_map:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            return defpackage.wx3.g(uri);
        }
        uri.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int length = encodedQuery.length();
            int i2 = 0;
            while (true) {
                int iC0 = es2.c0(encodedQuery, '&', i2, false, 4, (Object) null);
                int i3 = iC0 != -1 ? iC0 : length;
                int iC02 = es2.c0(encodedQuery, '=', i2, false, 4, (Object) null);
                if (iC02 > i3 || iC02 == -1) {
                    iC02 = i3;
                }
                String strDecode = Uri.decode(encodedQuery.substring(i2, iC02));
                String strDecode2 = iC02 == i3 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : Uri.decode(encodedQuery.substring(iC02 + 1, i3));
                strDecode.getClass();
                strDecode2.getClass();
                linkedHashMap.put(strDecode, strDecode2);
                if (iC0 == -1) {
                    break;
                }
                i2 = iC0 + 1;
            }
        }
        return linkedHashMap;
    }

    public static CookieManager b() {
        int iMyUid = Process.myUid();
        if (iMyUid == 0 || iMyUid == 1000 || iMyUid == 1001 || iMyUid == 1002 || iMyUid == 1027) {
            return null;
        }
        return CookieManager.getInstance();
    }

    public final boolean c() throws ClassNotFoundException {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i2 >= 26) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.isInstantApp();
            }
            return false;
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n21 a(Context context) {
        Configuration configuration;
        LocaleList locales;
        context.getClass();
        n21 n21Var = new n21(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        if (Build.VERSION.SDK_INT >= 33) {
            LocaleManager localeManagerA = defpackage.g14.a(context.getSystemService(defpackage.f14.a()));
            locales = localeManagerA != null ? localeManagerA.getSystemLocales() : null;
        } else {
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                locales = configuration.getLocales();
            }
        }
        if (locales == null || locales.isEmpty()) {
            return n21Var;
        }
        Locale locale = locales.get(0);
        return new n21(locale.getLanguage(), locale.getCountry());
    }

    public final boolean a(Uri uri) {
        uri.getClass();
        if (!b(uri)) {
            return false;
        }
        String string = uri.toString();
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        List listE = sv.e("^[^?]*(/aclk|/pcs/click|/dbm/clk).*");
        listE.getClass();
        List list = (List) ex0Var.a("gads:click_url_pattern_match", listE, yr.g);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i12 i12Var = new i12((String) it.next());
            string.getClass();
            if (i12Var.a(string)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(Intent intent) {
        if (intent == null) {
            return false;
        }
        Context contextG = this.b.g();
        if (contextG == null) {
            contextG = this.a;
        }
        if (!(contextG instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            contextG.startActivity(intent);
            return true;
        } catch (Throwable th) {
            xs3.a("Exception starting Activity: " + th.getMessage(), th, 4);
            return false;
        }
    }

    public final long a() {
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i2 >= 33) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo2 = packageManager.getPackageInfo(this.a.getPackageName(), PackageManager.PackageInfoFlags.of(128L))) == null) {
                return 0L;
            }
            return packageInfo2.getLongVersionCode();
        }
        PackageManager packageManager2 = context.getPackageManager();
        return (packageManager2 == null || (packageInfo = packageManager2.getPackageInfo(this.a.getPackageName(), 128)) == null) ? 0 : packageInfo.versionCode;
    }

    public final boolean d() {
        String str = a(this.a).b;
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase != null) {
            return lowerCase.equals("ru");
        }
        return false;
    }
}
