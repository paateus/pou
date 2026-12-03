package defpackage;

import ads_mobile_sdk.gs3;
import ads_mobile_sdk.hs3;
import android.os.SystemClock;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class il3 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        WeakHashMap weakHashMap = hs3.a;
        gs3 gs3Var = new gs3(null, SystemClock.currentThreadTimeMillis(), null);
        Thread threadCurrentThread = Thread.currentThread();
        WeakHashMap weakHashMap2 = hs3.a;
        synchronized (weakHashMap2) {
        }
        return gs3Var;
    }
}
