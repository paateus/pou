package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gv extends vz0.a implements ea4 {
    public gv() {
        super(ab.DEFAULT_INSTANCE);
    }

    public final gv h(long j) {
        d();
        ab abVar = (ab) this.b;
        abVar.bitField0_ |= 2;
        abVar.apiLevel_ = j;
        return this;
    }

    public final gv i(du duVar) {
        d();
        ((ab) this.b).a(duVar);
        return this;
    }

    public final gv j(j61 j61Var) {
        d();
        ab abVar = (ab) this.b;
        abVar.getClass();
        abVar.hostType_ = j61Var.getNumber();
        abVar.bitField0_ |= 128;
        return this;
    }

    public final gv l(String str) {
        d();
        ((ab) this.b).b(str);
        return this;
    }

    public final gv m(long j) {
        d();
        ab abVar = (ab) this.b;
        abVar.bitField0_ |= 16;
        abVar.appVersionCode_ = j;
        return this;
    }

    public final gv n(String str) {
        d();
        ((ab) this.b).c(str);
        return this;
    }

    public final gv p(String str) {
        d();
        ((ab) this.b).d(str);
        return this;
    }

    public final gv q() {
        mh2 mh2Var = mh2.ANDROID;
        d();
        ab abVar = (ab) this.b;
        abVar.getClass();
        abVar.osType_ = mh2Var.getNumber();
        abVar.bitField0_ |= 64;
        return this;
    }
}
