package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g extends o21 implements b21, r10, o20 {
    public final a20 c;

    public g(a20 a20Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            o0((b21) a20Var.get(b21.So));
        }
        this.c = a20Var.plus(this);
    }

    @Override // defpackage.o21
    public final void D0(Object obj) {
        if (!(obj instanceof gx)) {
            V0(obj);
        } else {
            gx gxVar = (gx) obj;
            U0(gxVar.a, gxVar.a());
        }
    }

    @Override // defpackage.o21
    public String P() {
        return u40.a(this) + " was cancelled";
    }

    public void T0(Object obj) {
        E(obj);
    }

    public final void W0(s20 s20Var, Object obj, bn0 bn0Var) {
        s20Var.e(bn0Var, obj, this);
    }

    @Override // defpackage.r10
    public final a20 getContext() {
        return this.c;
    }

    @Override // defpackage.o20
    public a20 getCoroutineContext() {
        return this.c;
    }

    @Override // defpackage.o21, defpackage.b21
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.o21
    public final void n0(Throwable th) {
        l20.a(this.c, th);
    }

    @Override // defpackage.r10
    public final void resumeWith(Object obj) {
        Object objV0 = v0(ix.b(obj));
        if (objV0 == p21.b) {
            return;
        }
        T0(objV0);
    }

    @Override // defpackage.o21
    public String w0() {
        String strE = e20.e(this.c);
        if (strE == null) {
            return super.w0();
        }
        return "\"" + strE + "\":" + super.w0();
    }

    public void V0(Object obj) {
    }

    public void U0(Throwable th, boolean z) {
    }
}
