package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import defpackage.d94;
import defpackage.ja4;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bm {
    public final Context a;
    public final z94 b;
    public final d94 c;
    public final defpackage.g81 d;

    public bm(Context context, z94 z94Var, d94 d94Var) {
        context.getClass();
        z94Var.getClass();
        d94Var.getClass();
        this.a = context;
        this.b = z94Var;
        this.c = d94Var;
        this.d = i81.a(new yl(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(bm bmVar, r10 r10Var) {
        zl zlVar;
        if (r10Var instanceof zl) {
            zlVar = (zl) r10Var;
            int i = zlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zlVar.d = i - Integer.MIN_VALUE;
            } else {
                zlVar = new zl(bmVar, r10Var);
            }
        }
        Object objA = zlVar.b;
        Object objF = xz0.f();
        int i2 = zlVar.d;
        try {
            if (i2 == 0) {
                n32.b(objA);
                zlVar.a = bmVar;
                zlVar.d = 1;
                zp zpVar = new zp(wz0.c(zlVar), 1);
                zpVar.G();
                ((AppSetIdClient) bmVar.d.getValue()).a().b(new am(bmVar, zpVar));
                objA = zpVar.A();
                if (objA == xz0.f()) {
                    t40.c(zlVar);
                }
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bmVar = zlVar.a;
                n32.b(objA);
            }
            return (ja4) objA;
        } catch (Exception e) {
            ((as3) bmVar.b).a("Exception while getting AppSet Id", (Throwable) e);
            return new j01(e, null, null, 6);
        }
    }
}
