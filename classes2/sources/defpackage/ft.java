package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ft extends m21 implements et {
    public final gt e;

    public ft(gt gtVar) {
        this.e = gtVar;
    }

    @Override // defpackage.et
    public boolean a(Throwable th) {
        return u().R(th);
    }

    @Override // defpackage.et
    public b21 getParent() {
        return u();
    }

    @Override // defpackage.m21
    public boolean v() {
        return true;
    }

    @Override // defpackage.m21
    public void w(Throwable th) {
        this.e.t(u());
    }
}
