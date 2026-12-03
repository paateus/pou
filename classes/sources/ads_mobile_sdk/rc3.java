package ads_mobile_sdk;

import defpackage.v94;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rc3 {
    public static final /* synthetic */ boolean c = true;
    public final List a;
    public final List b;

    public rc3(int i, int i2) {
        this.a = v94.c(i);
        this.b = v94.c(i2);
    }

    public final sc3 a() {
        boolean z = c;
        if (!z && v94.b(this.a)) {
            mn.a("Codegen error?  Duplicates in the provider list");
            return null;
        }
        if (z || !v94.b(this.b)) {
            return new sc3(this.a, this.b);
        }
        mn.a("Codegen error?  Duplicates in the provider list");
        return null;
    }

    public final void a(defpackage.vl3 vl3Var) {
        if (c || vl3Var != null) {
            this.a.add(vl3Var);
        } else {
            mn.a("Codegen error? Null provider");
        }
    }
}
