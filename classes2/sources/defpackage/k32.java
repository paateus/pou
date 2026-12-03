package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k32 extends j32 implements ln0 {
    public final int t;

    public k32(int i, r10 r10Var) {
        super(r10Var);
        this.t = i;
    }

    @Override // defpackage.ln0
    public int getArity() {
        return this.t;
    }

    @Override // defpackage.ok
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strI = g12.i(this);
        strI.getClass();
        return strI;
    }
}
