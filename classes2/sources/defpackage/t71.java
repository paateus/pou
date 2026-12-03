package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class t71 implements ln0, Serializable {
    private final int arity;

    public t71(int i) {
        this.arity = i;
    }

    @Override // defpackage.ln0
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strJ = g12.j(this);
        strJ.getClass();
        return strJ;
    }
}
