package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n1 extends vz0.a implements ea4 {
    public n1() {
        super(ch.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 4096;
        chVar.pathDistanceSignal_ = j;
    }

    public final void i(rh rhVar) {
        d();
        ch chVar = (ch) this.b;
        chVar.getClass();
        chVar.isPhysicalTouch_ = rhVar.a;
        chVar.bitField0_ |= 1024;
    }

    public final void j(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 512;
        chVar.source_ = j;
    }

    public final void l(rh rhVar) {
        d();
        ch chVar = (ch) this.b;
        chVar.getClass();
        chVar.obscured_ = rhVar.a;
        chVar.bitField0_ |= 64;
    }

    public final void m(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 4;
        chVar.tcd_ = j;
    }

    public final void n(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 16;
        chVar.tcp_ = j;
    }

    public final void p(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 128;
        chVar.tctMs_ = j;
    }

    public final n1 q(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 131072;
        chVar.tcxDownSignal_ = j;
        return this;
    }

    public final n1 r(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 1;
        chVar.tcxSignal_ = j;
        return this;
    }

    public final void s(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 262144;
        chVar.tcyDownSignal_ = j;
    }

    public final n1 t(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 2;
        chVar.tcySignal_ = j;
        return this;
    }

    public final void u(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 256;
        chVar.toolType_ = j;
    }

    public final void v(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 32768;
        chVar.viewDxSignal_ = j;
    }

    public final void w(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 65536;
        chVar.viewDySignal_ = j;
    }

    public final n1 x(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 8192;
        chVar.viewXSignal_ = j;
        return this;
    }

    public final n1 y(long j) {
        d();
        ch chVar = (ch) this.b;
        chVar.bitField0_ |= 16384;
        chVar.viewYSignal_ = j;
        return this;
    }
}
