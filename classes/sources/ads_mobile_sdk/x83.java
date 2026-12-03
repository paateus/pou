package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentAdConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x83 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ b93 b;
    public final /* synthetic */ BaseRequest c;
    public final /* synthetic */ j53 d;
    public final /* synthetic */ AdSize e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x83(b93 b93Var, BaseRequest baseRequest, j53 j53Var, AdSize adSize, r10 r10Var) {
        super(1, r10Var);
        this.b = b93Var;
        this.c = baseRequest;
        this.d = j53Var;
        this.e = adSize;
    }

    public final r10 create(r10 r10Var) {
        return new x83(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
    
        if (r2 == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0155, code lost:
    
        if (xj.c(r5, r18) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0157, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120 A[LOOP:0: B:43:0x011a->B:45:0x0120, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Map linkedHashMap;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            b93 b93Var = this.b;
            ParentAdConfig parentAdConfig = b93Var.j.a;
            JsonArray jsonArray = parentAdConfig != null ? parentAdConfig.n : null;
            if (jsonArray != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    JsonObject jsonObjectI = it.next().i();
                    JsonArray jsonArrayF = jsonObjectI.F("rtb_adapters");
                    String strR = (jsonArrayF == null || jsonArrayF.size() <= 0) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : ((JsonElement) bw.T(jsonArrayF)).r();
                    strR.getClass();
                    if (strR.length() != 0) {
                        tk tkVarY = ts.y();
                        tkVarY.getClass();
                        tkVarY.getClass();
                        tkVarY.h(strR);
                        tkVarY.n(true);
                        tkVarY.l(true);
                        JsonElement jsonElementE = jsonObjectI.E("data");
                        JsonObject jsonObjectI2 = jsonElementE != null ? jsonElementE.i() : null;
                        if (jsonObjectI2 != null) {
                            for (Map.Entry entry : jsonObjectI2.entrySet()) {
                                Map mapP = tkVarY.p();
                                mapP.getClass();
                                new no0(mapP);
                                Object key = entry.getKey();
                                key.getClass();
                                String str = (String) key;
                                String strR2 = ((JsonElement) entry.getValue()).r();
                                strR2.getClass();
                                str.getClass();
                                strR2.getClass();
                                tkVarY.i(str, strR2);
                            }
                        }
                        vz0 vz0VarB = tkVarY.b();
                        vz0VarB.getClass();
                        linkedHashMap.put(strR, (ts) vz0VarB);
                    }
                }
                Map map = linkedHashMap;
                defpackage.dx dxVarB = at2.b((b21) null, 1, (Object) null);
                b93 b93Var2 = this.b;
                BaseRequest baseRequest = this.c;
                j53 j53Var = this.d;
                AdSize adSize = this.e;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry2 : map.entrySet()) {
                    o20 o20Var = b93Var2.f;
                    w83 w83Var = new w83(b93Var2, entry2, baseRequest, map, j53Var, adSize, null);
                    AdSize adSize2 = adSize;
                    o20Var.getClass();
                    dxVarB.getClass();
                    defpackage.dx dxVar = dxVarB;
                    arrayList.add(zn.d(o20Var, dxVar, (s20) null, new ws3(w83Var, null), 2, (Object) null));
                    j53Var = j53Var;
                    dxVarB = dxVar;
                    adSize = adSize2;
                }
                this.a = 2;
            } else {
                pn pnVar = b93Var.c;
                String strS = this.c.s();
                String str2 = this.d.a;
                this.a = 1;
                objA = pnVar.a(strS, str2, (r10) this);
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objA = obj;
        }
        linkedHashMap = (Map) objA;
        Map map2 = linkedHashMap;
        defpackage.dx dxVarB2 = at2.b((b21) null, 1, (Object) null);
        b93 b93Var22 = this.b;
        BaseRequest baseRequest2 = this.c;
        j53 j53Var2 = this.d;
        AdSize adSize3 = this.e;
        ArrayList arrayList2 = new ArrayList(map2.size());
        while (r17.hasNext()) {
        }
        this.a = 2;
    }
}
