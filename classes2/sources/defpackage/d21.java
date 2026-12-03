package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class d21 extends o21 implements dx {
    public final boolean c;

    public d21(b21 b21Var) {
        super(true);
        o0(b21Var);
        this.c = T0();
    }

    public final boolean T0() {
        o21 o21VarU;
        et etVarI0 = i0();
        ft ftVar = etVarI0 instanceof ft ? (ft) etVarI0 : null;
        if (ftVar != null && (o21VarU = ftVar.u()) != null) {
            while (!o21VarU.b0()) {
                et etVarI02 = o21VarU.i0();
                ft ftVar2 = etVarI02 instanceof ft ? (ft) etVarI02 : null;
                if (ftVar2 == null || (o21VarU = ftVar2.u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean a() {
        return u0(j03.a);
    }

    @Override // defpackage.o21
    public boolean b0() {
        return this.c;
    }

    @Override // defpackage.o21
    public boolean e0() {
        return true;
    }
}
