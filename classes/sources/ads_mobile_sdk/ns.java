package ads_mobile_sdk;

import android.content.Context;
import androidx.webkit.Profile;
import androidx.webkit.WebViewFeature;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ns {
    public final Context a;
    public final defpackage.c44 b;
    public final ex0 c;

    public ns(Context context, defpackage.c44 c44Var, ex0 ex0Var) {
        context.getClass();
        c44Var.getClass();
        ex0Var.getClass();
        this.a = context;
        this.b = c44Var;
        this.c = ex0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:3:0x0003, B:6:0x001c, B:8:0x0031, B:9:0x003c), top: B:15:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(rz rzVar, boolean z, wz3 wz3Var) {
        Set setE;
        rzVar.getClass();
        try {
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            Boolean bool = Boolean.TRUE;
            ir irVar = yr.b;
            if (((Boolean) ex0Var.a("gads:webview_profile:enabled", bool, irVar)).booleanValue()) {
                ex0 ex0Var2 = this.c;
                ex0Var2.getClass();
                setE = ((Boolean) ex0Var2.a("gads:init_profile_during_webview_startup:enabled", Boolean.FALSE, irVar)).booleanValue() ? vj2.g(new String[]{"GMA_WEBVIEW_PROFILE", "Default"}) : uj2.d("Default");
            }
        } catch (Throwable unused) {
            setE = vj2.e();
        }
        AtomicBoolean atomicBoolean = az3.a;
        az3.a(this.a, rzVar, z, setE, wz3Var);
    }

    public final boolean a() {
        Profile profile;
        if (!WebViewFeature.a(WebViewFeature.MULTI_PROFILE)) {
            return false;
        }
        r14 r14Var = (r14) this.b;
        r14Var.getClass();
        try {
            profile = r14Var.m;
        } catch (Throwable unused) {
        }
        String name = profile != null ? profile.getName() : null;
        if (name != null || !((r14) this.b).g()) {
            return name != null && vz0.a(name, "GMA_WEBVIEW_PROFILE");
        }
        r14 r14Var2 = (r14) this.b;
        r14Var2.getClass();
        zn.d(r14Var2.e, (a20) null, (s20) null, new p14(r14Var2, "GMA_WEBVIEW_PROFILE", null), 3, (Object) null);
        return true;
    }
}
