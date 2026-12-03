package ads_mobile_sdk;

import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nn0 implements Runnable {
    public final /* synthetic */ float a;
    public final /* synthetic */ on0 b;

    public nn0(on0 on0Var, float f) {
        this.b = on0Var;
        this.a = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        defpackage.hz3 hz3Var = this.b.a.e;
        float f = this.a;
        cf2 cf2Var = (cf2) hz3Var;
        cf2Var.a = f;
        if (cf2Var.e == null) {
            cf2Var.e = q9.c;
        }
        Iterator it = Collections.unmodifiableCollection(cf2Var.e.b).iterator();
        while (it.hasNext()) {
            r9 r9Var = ((p9) it.next()).d;
            qd2.a.a((WebView) r9Var.b.get(), "setDeviceVolume", Float.valueOf(f), r9Var.a);
        }
    }
}
