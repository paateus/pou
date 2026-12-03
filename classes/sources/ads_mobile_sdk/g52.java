package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g52 {
    public final v42 a;

    public g52(v42 v42Var) {
        v42Var.getClass();
        this.a = v42Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (r10 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r10 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0086 -> B:33:0x0089). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        d52 d52Var;
        Collection arrayList;
        Iterator it;
        if (r10Var instanceof d52) {
            d52Var = (d52) r10Var;
            int i = d52Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d52Var.e = i - Integer.MIN_VALUE;
            } else {
                d52Var = new d52(this, r10Var);
            }
        }
        Object objE = d52Var.c;
        Object objF = xz0.f();
        int i2 = d52Var.e;
        if (i2 == 0) {
            n32.b(objE);
            JsonArray jsonArrayE = ds1.e(jsonObject, str);
            if (jsonArrayE == null) {
                return tv.l();
            }
            if (jsonArrayE.isEmpty()) {
                return tv.l();
            }
            f52 f52Var = new f52(jsonArrayE, this, null);
            d52Var.e = 1;
            objE = p20.e(f52Var, d52Var);
        } else if (i2 == 1) {
            n32.b(objE);
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = d52Var.b;
            arrayList = d52Var.a;
            n32.b(objE);
            defpackage.vn3 vn3Var = (defpackage.vn3) objE;
            if (vn3Var != null) {
                arrayList.add(vn3Var);
            }
            if (it.hasNext()) {
                return (List) arrayList;
            }
            o50 o50Var = (o50) it.next();
            d52Var.a = arrayList;
            d52Var.b = it;
            d52Var.e = 2;
            objE = o50Var.G(d52Var);
        }
        arrayList = new ArrayList();
        it = ((List) objE).iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(g52 g52Var, JsonObject jsonObject, r10 r10Var) throws ok1 {
        c52 c52Var;
        String str;
        g52Var.getClass();
        if (r10Var instanceof c52) {
            c52Var = (c52) r10Var;
            int i = c52Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c52Var.d = i - Integer.MIN_VALUE;
            } else {
                c52Var = new c52(g52Var, r10Var);
            }
        }
        Object obj = c52Var.b;
        Object objF = xz0.f();
        int i2 = c52Var.d;
        if (i2 == 0) {
            n32.b(obj);
            String strA = ds1.a(jsonObject, "name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            if (strA.length() != 0) {
                String strA2 = ds1.a(jsonObject, "type", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                if (vz0.a(strA2, "string")) {
                    return new ec0(strA, ds1.a(jsonObject, "string_value", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED));
                }
                if (vz0.a(strA2, "image")) {
                    v42 v42Var = g52Var.a;
                    c52Var.a = strA;
                    c52Var.d = 1;
                    v42Var.getClass();
                    Object objA = v42Var.a(ds1.a(jsonObject, "image_value", (JsonObject) null), v42Var.a.c(), (r10) c52Var);
                    if (objA == objF) {
                        return objF;
                    }
                    obj = objA;
                    str = strA;
                }
            }
            return null;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = c52Var.a;
        n32.b(obj);
        km1 km1Var = (km1) obj;
        if (km1Var != null) {
            return new dc0(str, km1Var);
        }
        return null;
    }
}
