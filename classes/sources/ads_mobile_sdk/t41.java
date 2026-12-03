package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.lg4;
import defpackage.o54;
import defpackage.u04;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t41 implements lg4 {
    public final Map a;

    public t41(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(u04 u04Var, r10 r10Var) {
        s41 s41Var;
        Iterator it;
        if (r10Var instanceof s41) {
            s41Var = (s41) r10Var;
            int i = s41Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                s41Var.e = i - Integer.MIN_VALUE;
            } else {
                s41Var = new s41(this, r10Var);
            }
        }
        Object obj = s41Var.c;
        Object objF = xz0.f();
        int i2 = s41Var.e;
        if (i2 == 0) {
            n32.b(obj);
            it = this.a.entrySet().iterator();
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = s41Var.b;
            u04Var = s41Var.a;
            n32.b(obj);
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            o54 o54Var = (o54) entry.getValue();
            Splitter splitter = f01.a;
            f01.b("Installing gmsg handler for [" + str + "] adKey: [" + o54Var.k() + "]", null);
            s41Var.a = u04Var;
            s41Var.b = it;
            s41Var.e = 1;
            if (u04Var.a(str, o54Var, (r10) s41Var) == objF) {
                return objF;
            }
        }
        return j03.a;
    }

    @Override // defpackage.lg4
    public final /* bridge */ /* synthetic */ Object a(Object obj, or1 or1Var) {
        return a((u04) obj, (r10) or1Var);
    }
}
