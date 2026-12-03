package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vf extends vz0.a implements ea4 {
    public vf() {
        super(o6.DEFAULT_INSTANCE);
    }

    public final int A() {
        return ((o6) this.b).appBackgroundTimestampsMs_.size();
    }

    public final List B() {
        return Collections.unmodifiableList(((o6) this.b).appBackgroundTimestampsMs_);
    }

    public final long C() {
        return ((o6) this.b).totalDurationSpentOutsideAppInMs_;
    }

    public final void D() {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 4;
        o6Var.isAdQuit_ = true;
    }

    public final void E() {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 8;
        o6Var.isOsKill_ = true;
    }

    public final vf h(String str) {
        d();
        ((o6) this.b).b(str);
        return this;
    }

    public final void i(int i) {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 2;
        o6Var.adBounceCount_ = i;
    }

    public final void j(long j) {
        d();
        o6 o6Var = (o6) this.b;
        yh1.e eVar = o6Var.adClickTimestampsMs_;
        if (!eVar.b()) {
            o6Var.adClickTimestampsMs_ = vz0.a(eVar);
        }
        o6Var.adClickTimestampsMs_.a(j);
    }

    public final void l(List list) {
        d();
        o6 o6Var = (o6) this.b;
        yh1.f fVar = o6Var.adQualityUrls_;
        if (!fVar.b()) {
            o6Var.adQualityUrls_ = vz0.a(fVar);
        }
        f.a(list, o6Var.adQualityUrls_);
    }

    public final void m(long j) {
        d();
        o6 o6Var = (o6) this.b;
        yh1.e eVar = o6Var.appBackgroundTimestampsMs_;
        if (!eVar.b()) {
            o6Var.appBackgroundTimestampsMs_ = vz0.a(eVar);
        }
        o6Var.appBackgroundTimestampsMs_.a(j);
    }

    public final void n(long j) {
        d();
        o6 o6Var = (o6) this.b;
        yh1.e eVar = o6Var.appForegroundTimestampsMs_;
        if (!eVar.b()) {
            o6Var.appForegroundTimestampsMs_ = vz0.a(eVar);
        }
        o6Var.appForegroundTimestampsMs_.a(j);
    }

    public final void p(long j) {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 64;
        o6Var.adClosedTimestampMs_ = j;
    }

    public final void q(long j) {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 1;
        o6Var.adDurationInMs_ = j;
    }

    public final vf r(long j) {
        d();
        ((o6) this.b).adStartTimestampMs_ = j;
        return this;
    }

    public final void s(long j) {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 32;
        o6Var.appKillTimestampMs_ = j;
    }

    public final void t() {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.getClass();
        o6Var.adClickTimestampsMs_ = vz0.j();
    }

    public final void u(long j) {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.bitField0_ |= 16;
        o6Var.totalDurationSpentOutsideAppInMs_ = j;
    }

    public final vf v() {
        d();
        o6 o6Var = (o6) this.b;
        o6Var.getClass();
        o6Var.adQualityUrls_ = vz0.k();
        return this;
    }

    public final int w() {
        return ((o6) this.b).adBounceCount_;
    }

    public final int x() {
        return ((o6) this.b).adClickTimestampsMs_.size();
    }

    public final List y() {
        return Collections.unmodifiableList(((o6) this.b).adClickTimestampsMs_);
    }

    public final long z() {
        return ((o6) this.b).adStartTimestampMs_;
    }
}
