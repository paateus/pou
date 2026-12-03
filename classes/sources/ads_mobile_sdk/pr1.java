package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.lg4;
import defpackage.u04;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class pr1 {
    public final Map a;

    public pr1(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(u04 u04Var, r10 r10Var) {
        or1 or1Var;
        Iterator it;
        Object obj;
        if (r10Var instanceof or1) {
            or1Var = (or1) r10Var;
            int i = or1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                or1Var.e = i - Integer.MIN_VALUE;
            } else {
                or1Var = new or1(this, r10Var);
            }
        }
        Object obj2 = or1Var.c;
        Object objF = xz0.f();
        int i2 = or1Var.e;
        if (i2 == 0) {
            n32.b(obj2);
            it = this.a.entrySet().iterator();
            obj = u04Var;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = or1Var.b;
            Object obj3 = or1Var.a;
            n32.b(obj2);
            obj = obj3;
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            lg4 lg4Var = (lg4) entry.getValue();
            Splitter splitter = f01.a;
            f01.b("Configuring JsContext with modifier [" + str + "]", null);
            or1Var.a = obj;
            or1Var.b = it;
            or1Var.e = 1;
            if (lg4Var.a(obj, or1Var) == objF) {
                return objF;
            }
        }
        return j03.a;
    }
}
