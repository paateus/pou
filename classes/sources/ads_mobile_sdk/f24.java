package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.cn1;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f24 implements defpackage.k14 {
    public final o20 a;
    public final Optional b;
    public final zy c;
    public final String d;

    public f24(o20 o20Var, Optional optional, zy zyVar, String str) {
        o20Var.getClass();
        optional.getClass();
        zyVar.getClass();
        str.getClass();
        this.a = o20Var;
        this.b = optional;
        this.c = zyVar;
        this.d = str;
    }

    @Override // defpackage.k14
    public final j03 a(boolean z) {
        r31 r31Var = (r31) cn1.b(this.b);
        if (r31Var == null) {
            return j03.a;
        }
        String str = z ? "1" : "0";
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("isVisible", str);
        zn.d(this.a, (a20) null, (s20) null, new e24(r31Var, jsonObject, z, this, null), 3, (Object) null);
        return j03.a;
    }
}
