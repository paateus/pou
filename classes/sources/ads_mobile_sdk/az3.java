package ads_mobile_sdk;

import android.content.Context;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import androidx.webkit.WebViewStartUpConfig;
import defpackage.d74;
import defpackage.lb4;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class az3 {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final AtomicBoolean b = new AtomicBoolean(true);
    public static final AtomicBoolean c = new AtomicBoolean(true);
    public static final AtomicBoolean d = new AtomicBoolean(true);
    public static final AtomicBoolean e = new AtomicBoolean(true);

    public static void a(Context context, Executor executor, boolean z, Set set, wz3 wz3Var) {
        context.getClass();
        executor.getClass();
        set.getClass();
        if (!a.compareAndSet(false, true)) {
            if (wz3Var != null) {
                lb4 lb4Var = new lb4();
                xp xpVar = wz3Var.a;
                a aVar = l32.b;
                xpVar.resumeWith(l32.b(new q01(lb4Var)));
                return;
            }
            return;
        }
        try {
            WebViewStartUpConfig.Builder builder = new WebViewStartUpConfig.Builder(executor);
            builder.setShouldRunUiThreadStartUpTasks(z);
            try {
                builder.setProfilesToLoadDuringStartup(set);
            } catch (Throwable unused) {
            }
            WebViewCompat.startUpWebView(context, builder.build(), new yy3(wz3Var));
        } catch (Throwable unused2) {
            if (wz3Var != null) {
                lb4 lb4Var2 = new lb4();
                xp xpVar2 = wz3Var.a;
                a aVar2 = l32.b;
                xpVar2.resumeWith(l32.b(new q01(lb4Var2)));
            }
        }
    }

    public static boolean b(d74 d74Var) {
        d74Var.getClass();
        if (!e.get()) {
            return false;
        }
        try {
            d74Var.getClass();
            return WebViewFeature.a(WebViewFeature.PRERENDER_WITH_URL);
        } catch (Throwable unused) {
            e.set(false);
            return false;
        }
    }

    public static boolean c(d74 d74Var) {
        d74Var.getClass();
        if (!d.get()) {
            return false;
        }
        try {
            d74Var.getClass();
            return WebViewFeature.a(WebViewFeature.PROFILE_URL_PREFETCH);
        } catch (Throwable unused) {
            d.set(false);
            return false;
        }
    }

    public static boolean a(d74 d74Var) {
        d74Var.getClass();
        if (!b.get()) {
            return false;
        }
        try {
            d74Var.getClass();
            return WebViewFeature.a(WebViewFeature.ADD_QUIC_HINTS_V1);
        } catch (Throwable unused) {
            b.set(false);
            return false;
        }
    }
}
