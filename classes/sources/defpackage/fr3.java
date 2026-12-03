package defpackage;

import ads_mobile_sdk.f01;
import ads_mobile_sdk.r31;
import ads_mobile_sdk.u11;
import com.google.common.base.Splitter;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fr3 implements o54 {
    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        Splitter splitter = f01.a;
        f01.b("Received log message: " + map.get("string"), null);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_LOG;
    }
}
