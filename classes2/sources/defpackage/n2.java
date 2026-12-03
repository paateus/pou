package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class n2 {
    public WeakReference a;
    public int b;

    public n2(i2 i2Var) {
        this.a = new WeakReference(i2Var);
        this.b = i2Var.v();
    }

    public boolean a() {
        int i = this.b - 1;
        this.b = i;
        return i <= 0;
    }
}
