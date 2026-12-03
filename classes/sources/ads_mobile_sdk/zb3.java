package ads_mobile_sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.ed4;
import defpackage.la4;
import defpackage.oc4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zb3 extends t71 implements lm0 {
    public final /* synthetic */ JsonObject a;
    public final /* synthetic */ ex0 b;
    public final /* synthetic */ o50 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb3(ex0 ex0Var, JsonObject jsonObject, o50 o50Var) {
        super(0);
        this.a = jsonObject;
        this.b = ex0Var;
        this.c = o50Var;
    }

    /* JADX WARN: Finally extract failed */
    public final Object invoke() {
        s11 s11Var = s11.CUI_NAME_ADREQUEST_PARSERESPONSE;
        List listL = tv.l();
        JsonObject jsonObject = this.a;
        ex0 ex0Var = this.b;
        o50 o50Var = this.c;
        rr3 rr3VarA = hs3.a(s11Var, listL, true);
        try {
            JsonArray jsonArrayF = jsonObject.F("responses");
            int i = 0;
            JsonObject jsonObjectI = !jsonArrayF.isEmpty() ? jsonArrayF.B(0).i() : null;
            ds1 ds1Var = ds1.a;
            JsonArray jsonArrayF2 = jsonObjectI != null ? jsonObjectI.F("ad_configs") : null;
            ArrayList arrayList = new ArrayList();
            if (jsonArrayF2 != null) {
                Iterator<JsonElement> it = jsonArrayF2.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    List list = i2.J0;
                    JsonObject jsonObjectI2 = jsonElement.i();
                    jsonObjectI2.getClass();
                    i2 i2VarB = defpackage.hi3.b(jsonObjectI2, i2, o50Var);
                    if (i2VarB != null) {
                        arrayList.add(i2VarB);
                    }
                    i2 = i3;
                }
            }
            zy zyVarA = oc4.a(jsonObjectI != null ? jsonObjectI.H("common") : null, ex0Var);
            ds1 ds1Var2 = ds1.a;
            JsonElement jsonElementE = jsonObject.E("actions");
            JsonArray jsonArrayH = jsonElementE != null ? jsonElementE.h() : null;
            ArrayList arrayList2 = new ArrayList();
            if (jsonArrayH != null) {
                Iterator<JsonElement> it2 = jsonArrayH.iterator();
                while (it2.hasNext()) {
                    JsonElement next2 = it2.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement2 = next2;
                    jsonElement2.getClass();
                    JsonObject jsonObjectI3 = jsonElement2.i();
                    jsonObjectI3.getClass();
                    yb3 yb3VarA = ed4.a(jsonObjectI3);
                    if (yb3VarA != null) {
                        arrayList2.add(yb3VarA);
                    }
                    i = i4;
                }
            }
            ac3 ac3Var = new ac3(arrayList, zyVarA, arrayList2);
            fu.a(rr3VarA, (Throwable) null);
            return ac3Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    fu.a(rr3VarA, th2);
                    throw th3;
                }
            }
        }
    }
}
