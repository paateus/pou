package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class m21 extends sa1 implements h70, iy0 {
    public o21 d;

    @Override // defpackage.iy0
    public pk1 b() {
        return null;
    }

    @Override // defpackage.h70
    public void e() {
        u().H0(this);
    }

    @Override // defpackage.iy0
    public boolean isActive() {
        return true;
    }

    @Override // defpackage.sa1
    public String toString() {
        return u40.a(this) + '@' + u40.b(this) + "[job@" + u40.b(u()) + ']';
    }

    public final o21 u() {
        o21 o21Var = this.d;
        if (o21Var != null) {
            return o21Var;
        }
        vz0.l("job");
        return null;
    }

    public abstract boolean v();

    public abstract void w(Throwable th);

    public final void x(o21 o21Var) {
        this.d = o21Var;
    }
}
