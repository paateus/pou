package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wc extends vz0.a implements ea4 {
    public wc() {
        super(na.DEFAULT_INSTANCE);
    }

    public final void A(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 262144;
        naVar.methodTimeoutMs_ = j;
    }

    public final void B(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 128;
        naVar.enableGassClient_ = z;
    }

    public final void C(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 2048;
        naVar.signalsTimeoutMs_ = j;
    }

    public final void D(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 8388608;
        naVar.enableLazyScheduler_ = z;
    }

    public final void E() {
        ma maVar = ma.GMA;
        d();
        na naVar = (na) this.b;
        naVar.getClass();
        naVar.hostType_ = maVar.getNumber();
        naVar.bitField0_ |= 64;
    }

    public final void F(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 1048576;
        naVar.enableMinimalAppStartQuerySignals_ = z;
    }

    public final void G(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 16777216;
        naVar.enableMinimalCerSignal_ = z;
    }

    public final void H(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 512;
        naVar.enableViewstringBinding_ = z;
    }

    public final void I(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 16;
        naVar.forceInitializeWithStaticProgram_ = z;
    }

    public final void J(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 33554432;
        naVar.skipProgramUpdateWithStaticProgram_ = z;
    }

    public final void h(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 1024;
        naVar.appStartQuerySignalsTimeoutMs_ = j;
    }

    public final void i(kb kbVar) {
        d();
        na naVar = (na) this.b;
        naVar.getClass();
        naVar.fallbackAdshieldVersion_ = kbVar.a;
        naVar.bitField0_ |= 2;
    }

    public final void j(uv2 uv2Var) {
        d();
        ((na) this.b).a(uv2Var);
    }

    public final void l(wt1 wt1Var) {
        d();
        ((na) this.b).a(wt1Var);
    }

    public final void m(String str) {
        d();
        ((na) this.b).b(str);
    }

    public final void n(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 4;
        naVar.allowFallback_ = z;
    }

    public final wc p(String str) {
        d();
        ((na) this.b).c(str);
        return this;
    }

    public final void q(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 524288;
        naVar.appStartWindowMs_ = j;
    }

    public final void r(kb kbVar) {
        d();
        na naVar = (na) this.b;
        naVar.getClass();
        naVar.requestedAdshieldVersion_ = kbVar.a;
        naVar.bitField0_ |= 1;
    }

    public final void s(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 8;
        naVar.allowFallbackToStaticProgram_ = z;
    }

    public final void t(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 8192;
        naVar.gassSignalTimeoutMs_ = j;
    }

    public final void u(String str) {
        d();
        ((na) this.b).d(str);
    }

    public final void v(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 134217728;
        naVar.cancelQueuedSignalTaskOnTimeout_ = z;
    }

    public final void w(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 32768;
        naVar.httpRequestTimeoutMs_ = j;
    }

    public final void x(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 2097152;
        naVar.clearDgArgsAfterUse_ = z;
    }

    public final void y(long j) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 16384;
        naVar.localIntSignalTimeoutMs_ = j;
    }

    public final void z(boolean z) {
        d();
        na naVar = (na) this.b;
        naVar.bitField0_ |= 67108864;
        naVar.enableAsyncInputEventProcessing_ = z;
    }
}
