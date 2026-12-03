package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h0 extends vz0.a implements ea4 {
    public h0() {
        super(bi.DEFAULT_INSTANCE);
    }

    public final h0 h(du duVar) {
        d();
        ((bi) this.b).a(duVar);
        return this;
    }

    public final h0 i(ph phVar) {
        d();
        bi biVar = (bi) this.b;
        biVar.getClass();
        biVar.encryptionMethod_ = phVar.a;
        biVar.bitField0_ |= 4;
        return this;
    }

    public final void j(du duVar) {
        d();
        ((bi) this.b).b(duVar);
    }

    public final h0 l() {
        d();
        bi biVar = (bi) this.b;
        biVar.getClass();
        biVar.protoName_ = 4;
        biVar.bitField0_ |= 2;
        return this;
    }
}
