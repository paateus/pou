package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ar2 {
    public WeakReference a;
    public int b;

    public ar2(gl2 gl2Var, int i) {
        this.a = new WeakReference(gl2Var);
        this.b = i;
    }

    public boolean a() {
        int i = this.b - 1;
        this.b = i;
        return i <= 0;
    }
}
