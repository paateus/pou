package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.u04;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qo0 implements defpackage.g44 {
    public final fl1 a;

    public qo0(fl1 fl1Var) {
        fl1Var.getClass();
        this.a = fl1Var;
    }

    @Override // defpackage.bn3
    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        Object objA = this.a.a(jsonObject, "sendMessageToNativeJs", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.bn3
    public final Object a(String str, String str2, r10 r10Var) {
        return this.a.a(str, str2, r10Var);
    }

    @Override // defpackage.g44
    public final u04 a() {
        r31 r31Var = this.a.a;
        r31Var.getClass();
        return r31Var.c();
    }

    @Override // defpackage.g44
    public final Object a(r10 r10Var) {
        Object objC = this.a.c(r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }
}
