package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a5 extends vz0.a implements ea4 {
    public a5() {
        super(eh.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        eh ehVar = (eh) this.b;
        ehVar.bitField0_ |= 32;
        ehVar.displayDensity_ = j;
    }

    public final a5 i(long j) {
        d();
        eh ehVar = (eh) this.b;
        ehVar.bitField0_ |= 4;
        ehVar.minAlphaSignal_ = j;
        return this;
    }

    public final a5 j(long j) {
        d();
        eh ehVar = (eh) this.b;
        ehVar.bitField0_ |= 1;
        ehVar.percentAdOnScreen_ = j;
        return this;
    }

    public final a5 l(long j) {
        d();
        eh ehVar = (eh) this.b;
        ehVar.bitField0_ |= 8;
        ehVar.viewHeight_ = j;
        return this;
    }

    public final a5 m(long j) {
        d();
        eh ehVar = (eh) this.b;
        ehVar.bitField0_ |= 16;
        ehVar.viewWidth_ = j;
        return this;
    }
}
