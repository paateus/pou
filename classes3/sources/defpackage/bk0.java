package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class bk0 extends cw2 {
    public cw2 f;

    public bk0(cw2 cw2Var) {
        cw2Var.getClass();
        this.f = cw2Var;
    }

    @Override // defpackage.cw2
    public cw2 a() {
        return this.f.a();
    }

    @Override // defpackage.cw2
    public cw2 b() {
        return this.f.b();
    }

    @Override // defpackage.cw2
    public long c() {
        return this.f.c();
    }

    @Override // defpackage.cw2
    public cw2 d(long j) {
        return this.f.d(j);
    }

    @Override // defpackage.cw2
    public boolean e() {
        return this.f.e();
    }

    @Override // defpackage.cw2
    public void f() throws InterruptedIOException {
        this.f.f();
    }

    @Override // defpackage.cw2
    public cw2 g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f.g(j, timeUnit);
    }

    public final cw2 i() {
        return this.f;
    }

    public final bk0 j(cw2 cw2Var) {
        cw2Var.getClass();
        this.f = cw2Var;
        return this;
    }
}
