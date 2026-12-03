package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class lt2 extends s10 implements ln0 {
    private final int arity;

    public lt2(int i, r10 r10Var) {
        super(r10Var);
        this.arity = i;
    }

    @Override // defpackage.ln0
    public int getArity() {
        return this.arity;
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
