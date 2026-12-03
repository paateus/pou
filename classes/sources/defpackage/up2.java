package defpackage;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class up2 implements Runnable {
    public z93 a;
    public String b;
    public WorkerParameters.a c;

    public up2(z93 z93Var, String str, WorkerParameters.a aVar) {
        this.a = z93Var;
        this.b = str;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.m().k(this.b, this.c);
    }
}
