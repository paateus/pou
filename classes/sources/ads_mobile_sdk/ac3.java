package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ac3 {
    public final List a;
    public final zy b;
    public final List c;
    public JsonObject d;

    public ac3(ArrayList arrayList, zy zyVar, ArrayList arrayList2) {
        arrayList.getClass();
        zyVar.getClass();
        arrayList2.getClass();
        this.a = arrayList;
        this.b = zyVar;
        this.c = arrayList2;
    }

    public final JsonObject a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac3)) {
            return false;
        }
        ac3 ac3Var = (ac3) obj;
        return vz0.a(this.a, ac3Var.a) && vz0.a(this.b, ac3Var.b) && vz0.a(this.c, ac3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ServerResponse(adConfigurations=" + this.a + ", commonConfiguration=" + this.b + ", actions=" + this.c + ")";
    }
}
