package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qx3 extends lt2 implements bn0 {
    public final /* synthetic */ Map a;
    public final /* synthetic */ q41 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx3(Map map, q41 q41Var, r10 r10Var) {
        super(2, r10Var);
        this.a = map;
        this.b = q41Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qx3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new qx3(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        String str = (String) this.a.get("currentTime");
        if (str != null) {
            try {
                this.b.a(Float.parseFloat(str));
            } catch (NumberFormatException e) {
                xs3.a("Could not parse currentTime from timeupdate video GMSG: ".concat(str), e, 4);
            }
            return j03.a;
        }
        xs3.a("CurrentTime parameter missing from timeupdate video GMSG: " + this.a, null, 6);
        return j03.a;
    }
}
