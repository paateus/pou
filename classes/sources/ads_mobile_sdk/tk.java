package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tk extends vz0.a implements ea4 {
    public tk() {
        super(ts.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        d();
        ((ts) this.b).b(str);
    }

    public final void i(String str, String str2) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(str2);
        d();
        ts tsVar = (ts) this.b;
        if (!tsVar.serverParameters_.d()) {
            tsVar.serverParameters_ = tsVar.serverParameters_.f();
        }
        tsVar.serverParameters_.put(str, str2);
    }

    public final void j(Map map) {
        d();
        ts tsVar = (ts) this.b;
        if (!tsVar.serverParameters_.d()) {
            tsVar.serverParameters_ = tsVar.serverParameters_.f();
        }
        tsVar.serverParameters_.putAll(map);
    }

    public final void l(boolean z) {
        d();
        ts tsVar = (ts) this.b;
        tsVar.bitField0_ |= 4;
        tsVar.shouldCollectSignalsOnFullApp_ = z;
    }

    public final void m(String str) {
        d();
        ((ts) this.b).c(str);
    }

    public final void n(boolean z) {
        d();
        ts tsVar = (ts) this.b;
        tsVar.bitField0_ |= 2;
        tsVar.shouldGatherSignals_ = z;
    }

    public final Map p() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((ts) this.b).serverParameters_));
    }
}
