package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.of4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g32 {
    public final JsonObject a;
    public final JsonObject b;
    public final JsonObject c;
    public final JsonObject d;
    public final JsonObject e;

    public g32(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, JsonObject jsonObject4, JsonObject jsonObject5) {
        jsonObject.getClass();
        jsonObject2.getClass();
        jsonObject3.getClass();
        jsonObject4.getClass();
        jsonObject5.getClass();
        this.a = jsonObject;
        this.b = jsonObject2;
        this.c = jsonObject3;
        this.d = jsonObject4;
        this.e = jsonObject5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g32)) {
            return false;
        }
        g32 g32Var = (g32) obj;
        return vz0.a(this.a, g32Var.a) && vz0.a(this.b, g32Var.b) && vz0.a(this.c, g32Var.c) && vz0.a(this.d, g32Var.d) && vz0.a(this.e, g32Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + of4.a(this.d, of4.a(this.c, of4.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NativeAdSignals(assetViewsSignal=" + this.a + ", nativeAdViewSignal=" + this.b + ", scrollViewSignal=" + this.c + ", lockScreenSignal=" + this.d + ", adScreenSignal=" + this.e + ")";
    }
}
