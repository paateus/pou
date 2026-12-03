package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class bq {
    public static final void a(xp xpVar, h70 h70Var) {
        c(xpVar, new i70(h70Var));
    }

    public static final zp b(r10 r10Var) {
        if (!(r10Var instanceof u60)) {
            return new zp(r10Var, 1);
        }
        zp zpVarK = ((u60) r10Var).k();
        if (zpVarK != null) {
            if (!zpVarK.P()) {
                zpVarK = null;
            }
            if (zpVarK != null) {
                return zpVarK;
            }
        }
        return new zp(r10Var, 2);
    }

    public static final void c(xp xpVar, up upVar) {
        if (xpVar instanceof zp) {
            ((zp) xpVar).J(upVar);
        } else {
            nk.a("third-party implementation of CancellableContinuation is not supported");
        }
    }
}
