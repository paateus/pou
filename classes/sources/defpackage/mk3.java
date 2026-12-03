package defpackage;

import android.content.ComponentName;
import android.os.IBinder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mk3 implements Runnable {
    public final /* synthetic */ ComponentName a;
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ rm3 c;

    public mk3(rm3 rm3Var, ComponentName componentName, IBinder iBinder) {
        this.c = rm3Var;
        this.a = componentName;
        this.b = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.e(this.a, this.b);
    }
}
