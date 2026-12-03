package defpackage;

import ads_mobile_sdk.rt3;
import android.os.Handler;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z44 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = rt3.i;
        if (handler != null) {
            handler.post(rt3.j);
            rt3.i.postDelayed(rt3.k, 200L);
        }
    }
}
