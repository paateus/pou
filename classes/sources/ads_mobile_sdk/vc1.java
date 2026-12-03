package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vc1 {
    public final String a;
    public final o50 b;
    public final String c;
    public final JsonObject d;
    public final String e;
    public final boolean f;

    public vc1(String str, o50 o50Var, String str2, JsonObject jsonObject, String str3, boolean z) {
        this.a = str;
        this.b = o50Var;
        this.c = str2;
        this.d = jsonObject;
        this.e = str3;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc1)) {
            return false;
        }
        vc1 vc1Var = (vc1) obj;
        return vz0.a(this.a, vc1Var.a) && vz0.a(this.b, vc1Var.b) && vz0.a(this.c, vc1Var.c) && vz0.a(this.d, vc1Var.d) && vz0.a(this.e, vc1Var.e) && this.f == vc1Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        o50 o50Var = this.b;
        int iHashCode2 = (iHashCode + (o50Var == null ? 0 : o50Var.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.d;
        int iHashCode4 = (iHashCode3 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z = this.f;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode5 + i;
    }

    public final String toString() {
        return "InlineAd(html=" + this.a + ", bodyDeferred=" + this.b + ", baseUrl=" + this.c + ", adJson=" + this.d + ", adConfigKey=" + this.e + ", hasMultiAdConfigKey=" + this.f + ")";
    }
}
