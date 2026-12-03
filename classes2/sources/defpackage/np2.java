package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class np2 implements r10, r20 {
    public final r10 a;
    public final a20 b;

    public np2(r10 r10Var, a20 a20Var) {
        this.a = r10Var;
        this.b = a20Var;
    }

    @Override // defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.a;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return this.b;
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
