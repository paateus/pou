package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zz0 {
    public static boolean c;
    public static final /* synthetic */ zz0 a = new zz0();
    public static final js1 b = new js1();
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static defpackage.ec3 a(Context context, InitializationConfig initializationConfig, boolean z) {
        Object obj;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            kn.a("The provided application context is not an instance of Application. The Google Mobile Ads SDK should not be used from contexts like BroadcastReceivers, only Services and Activities.");
            return null;
        }
        if (z && d.compareAndSet(false, true)) {
            int i = sz.k;
            long jC = s80.b.c();
            zn.d(p20.a(fd0.b(new rz(new ThreadPoolExecutor(1, 1, s80.A(jC), TimeUnit.SECONDS, new LinkedBlockingQueue(), new fr3("WebView", null))))), (a20) null, (s20) null, new yz0(applicationContext, null), 3, (Object) null);
        }
        c = false;
        js1 js1Var = b;
        xz0 xz0Var = new xz0(context, applicationContext);
        synchronized (js1Var) {
            try {
                if (js1Var.a == null) {
                    js1Var.a = xz0Var.invoke();
                }
                obj = js1Var.a;
                if (obj == null) {
                    vz0.l("backingField");
                    obj = j03.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        defpackage.ec3 ec3Var = (defpackage.ec3) obj;
        ((ja1) ((vf0) ec3Var).d.get()).a = initializationConfig;
        return ec3Var;
    }

    public static final void a(Context context) {
        Set setJ;
        SharedPreferences sharedPreferences = context.getSharedPreferences("GoogleMobileAds", 0);
        int i = sharedPreferences.getInt("early_webview_init_count", 0);
        String string = sharedPreferences.getString("early_webview_init_profiles", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        String str = string == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : string;
        if (es2.f0(str)) {
            setJ = uj2.d("Default");
        } else {
            setJ = wj2.j(uj2.d("Default"), bw.z0(es2.F0(str, new String[]{","}, false, 0, 6, (Object) null)));
        }
        if (i > 0) {
            AtomicBoolean atomicBoolean = az3.a;
            az3.a(context, fd0.a(c70.b()), true, setJ, null);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("early_webview_init_count", i - 1);
            editorEdit.apply();
        }
    }

    public static defpackage.ec3 a() {
        if (!c) {
            return (defpackage.ec3) b.a("MobileAds.initialize must be called before using the Google Mobile Ads SDK.");
        }
        t72.a("The Google Mobile Ads SDK is stopped. Please call MobileAds.initialize again.");
        return null;
    }
}
