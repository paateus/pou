package ads_mobile_sdk;

import defpackage.vf3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class k34 implements defpackage.ek3 {
    public final /* synthetic */ long a;

    public /* synthetic */ k34(long j) {
        this.a = j;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        try {
            ((g44) obj).a.a(l44.a(this.a));
            return Optional.empty();
        } catch (vf3 unused) {
            return Optional.of(wu2.b);
        }
    }
}
