package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class i50 implements n52 {
    public final Handler a = at0.a(Looper.getMainLooper());

    @Override // defpackage.n52
    public void a(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }

    @Override // defpackage.n52
    public void b(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }
}
