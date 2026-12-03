package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k {
    public final Map a;

    public k(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ac3 ac3Var, r10 r10Var) {
        j jVar;
        k kVar;
        Iterator it;
        defpackage.cy3 cy3Var;
        if (r10Var instanceof j) {
            jVar = (j) r10Var;
            int i = jVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jVar.e = i - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, r10Var);
            }
        }
        Object obj = jVar.c;
        Object objF = xz0.f();
        int i2 = jVar.e;
        if (i2 == 0) {
            n32.b(obj);
            Iterator it2 = ac3Var.c.iterator();
            kVar = this;
            it = it2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = jVar.b;
            kVar = jVar.a;
            n32.b(obj);
        }
        while (it.hasNext()) {
            yb3 yb3Var = (yb3) it.next();
            JsonObject jsonObject = yb3Var.b;
            if (jsonObject != null && (cy3Var = (defpackage.cy3) kVar.a.get(yb3Var.a)) != null) {
                jVar.a = kVar;
                jVar.b = it;
                jVar.e = 1;
                if (cy3Var.a(jsonObject, jVar) == objF) {
                    return objF;
                }
            }
        }
        return j03.a;
    }
}
