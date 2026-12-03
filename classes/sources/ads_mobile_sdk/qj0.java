package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qj0 extends t71 implements nm0 {
    public final /* synthetic */ ok0 a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj0(ok0 ok0Var, boolean z) {
        super(1);
        this.a = ok0Var;
        this.b = z;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke(Map.Entry entry) {
        String str;
        entry.getClass();
        if (this.a.f.M0() && this.b && (str = (String) entry.getValue()) != null && str.length() > 500) {
            return entry.getKey() + " = [Debug dialog string omitted from screen due to length limit. Please use the Share option or Copy button to retrieve it.]";
        }
        return entry.getKey() + " = " + entry.getValue();
    }
}
