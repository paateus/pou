package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gl extends vz0.a implements ea4 {
    public gl() {
        super(u00.DEFAULT_INSTANCE);
    }

    public final void h(s00 s00Var) {
        d();
        ((u00) this.b).a(s00Var);
    }

    public final void i(ArrayList arrayList) {
        d();
        u00 u00Var = (u00) this.b;
        yh1.c cVar = u00Var.allowedApis_;
        if (!cVar.b()) {
            u00Var.allowedApis_ = vz0.a(cVar);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u00Var.allowedApis_.b(((s00) obj).getNumber());
        }
    }

    public final yh1.d j() {
        u00 u00Var = (u00) this.b;
        u00Var.getClass();
        return new yh1.d(u00Var.allowedApis_, u00.allowedApis_converter_);
    }
}
