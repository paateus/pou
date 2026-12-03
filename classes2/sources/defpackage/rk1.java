package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class rk1 extends h implements b21 {
    public static final rk1 b = new rk1();

    public rk1() {
        super(b21.So);
    }

    @Override // defpackage.b21
    public et W(gt gtVar) {
        return sk1.a;
    }

    @Override // defpackage.b21
    public h70 a0(nm0 nm0Var) {
        return sk1.a;
    }

    @Override // defpackage.b21
    public boolean b() {
        return false;
    }

    @Override // defpackage.b21
    public h70 f(boolean z, boolean z2, nm0 nm0Var) {
        return sk1.a;
    }

    @Override // defpackage.b21
    public Object h0(r10 r10Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.b21
    public boolean isActive() {
        return true;
    }

    @Override // defpackage.b21
    public boolean isCancelled() {
        return false;
    }

    @Override // defpackage.b21
    public CancellationException l() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.b21
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.b21, defpackage.z02
    public void c(CancellationException cancellationException) {
    }
}
