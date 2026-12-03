package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bb extends vz0.a implements ea4 {
    public bb() {
        super(li.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((li) this.b).timestampMs_ = j;
    }

    public final void i(ki kiVar) {
        d();
        li liVar = (li) this.b;
        liVar.getClass();
        liVar.eventType_ = kiVar.getNumber();
    }
}
