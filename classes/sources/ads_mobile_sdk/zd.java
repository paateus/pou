package ads_mobile_sdk;

import ads_mobile_sdk.gu1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zd implements fc {
    public static int b(int i, Object obj, Object obj2) {
        ju1 ju1Var = (ju1) obj;
        gu1 gu1Var = (gu1) obj2;
        int iA = 0;
        if (ju1Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : ju1Var.entrySet()) {
            iA += gu1Var.a(i, (int) entry.getKey(), entry.getValue());
        }
        return iA;
    }

    public static ju1 c(Object obj, Object obj2) {
        ju1 ju1VarF = (ju1) obj;
        ju1 ju1Var = (ju1) obj2;
        if (!ju1Var.isEmpty()) {
            if (!ju1VarF.d()) {
                ju1VarF = ju1VarF.f();
            }
            ju1VarF.a(ju1Var);
        }
        return ju1VarF;
    }

    @Override // ads_mobile_sdk.fc
    public int a(int i, Object obj, Object obj2) {
        return b(i, obj, obj2);
    }

    @Override // ads_mobile_sdk.fc
    public boolean d(Object obj) {
        return !((ju1) obj).d();
    }

    @Override // ads_mobile_sdk.fc
    public gu1.a e(Object obj) {
        return ((gu1) obj).a();
    }

    @Override // ads_mobile_sdk.fc
    public Object f(Object obj) {
        ((ju1) obj).e();
        return obj;
    }

    @Override // ads_mobile_sdk.fc
    public Map a(Object obj) {
        return (ju1) obj;
    }

    @Override // ads_mobile_sdk.fc
    public Object a(Object obj, Object obj2) {
        return c(obj, obj2);
    }

    @Override // ads_mobile_sdk.fc
    public Map c(Object obj) {
        return (ju1) obj;
    }

    @Override // ads_mobile_sdk.fc
    public Object b(Object obj) {
        return ju1.b().f();
    }
}
