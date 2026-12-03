package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.of4;
import defpackage.ud4;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zy {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final JsonObject e;
    public final JsonObject f;
    public final et g;
    public final String h;
    public final JsonObject i;
    public final boolean j;
    public final long k;
    public final int l;
    public final List m;
    public final long n;
    public final long o;
    public final int p;
    public final JsonObject q;
    public final String r;
    public final boolean s;
    public final JsonObject t;
    public final boolean u;
    public final yy v;
    public final String w;

    public zy(String str, String str2, String str3, String str4, JsonObject jsonObject, JsonObject jsonObject2, et etVar, String str5, JsonObject jsonObject3, boolean z, long j, int i, ArrayList arrayList, long j2, long j3, int i2, JsonObject jsonObject4, String str6, boolean z2, JsonObject jsonObject5, boolean z3, yy yyVar, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        jsonObject.getClass();
        jsonObject2.getClass();
        str5.getClass();
        jsonObject3.getClass();
        arrayList.getClass();
        jsonObject4.getClass();
        str6.getClass();
        yyVar.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jsonObject;
        this.f = jsonObject2;
        this.g = etVar;
        this.h = str5;
        this.i = jsonObject3;
        this.j = z;
        this.k = j;
        this.l = i;
        this.m = arrayList;
        this.n = j2;
        this.o = j3;
        this.p = i2;
        this.q = jsonObject4;
        this.r = str6;
        this.s = z2;
        this.t = jsonObject5;
        this.u = z3;
        this.v = yyVar;
        this.w = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy)) {
            return false;
        }
        zy zyVar = (zy) obj;
        return vz0.a(this.a, zyVar.a) && vz0.a(this.b, zyVar.b) && vz0.a(this.c, zyVar.c) && vz0.a(this.d, zyVar.d) && vz0.a(this.e, zyVar.e) && vz0.a(this.f, zyVar.f) && vz0.a(this.g, zyVar.g) && vz0.a(this.h, zyVar.h) && vz0.a(this.i, zyVar.i) && this.j == zyVar.j && this.k == zyVar.k && this.l == zyVar.l && vz0.a(this.m, zyVar.m) && s80.s(this.n, zyVar.n) && s80.s(this.o, zyVar.o) && this.p == zyVar.p && vz0.a(this.q, zyVar.q) && vz0.a(this.r, zyVar.r) && this.s == zyVar.s && vz0.a(this.t, zyVar.t) && this.u == zyVar.u && this.v == zyVar.v && vz0.a(this.w, zyVar.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = of4.a(this.f, of4.a(this.e, defpackage.r14.a(this.d, defpackage.r14.a(this.c, defpackage.r14.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
        et etVar = this.g;
        int iA2 = of4.a(this.i, defpackage.r14.a(this.h, (iA + (etVar == null ? 0 : etVar.hashCode())) * 31, 31), 31);
        boolean z = this.j;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA3 = defpackage.r14.a(this.r, of4.a(this.q, ud4.a(this.p, (s80.G(this.o) + ((s80.G(this.n) + defpackage.eq3.a(this.m, ud4.a(this.l, (Long.hashCode(this.k) + ((iA2 + i) * 31)) * 31, 31), 31)) * 31)) * 31, 31), 31), 31);
        boolean z2 = this.s;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (iA3 + i2) * 31;
        JsonObject jsonObject = this.t;
        int iHashCode = (i3 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31;
        boolean z3 = this.u;
        return this.w.hashCode() + ((this.v.hashCode() + ((iHashCode + (z3 ? 1 : z3 ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "CommonConfiguration(adapterResponseReplacementKey=" + this.a + ", adRequestPostBody=" + this.b + ", adRequestUrl=" + this.c + ", adResponseBody=" + this.d + ", adResponseHeaders=" + this.e + ", biddingData=" + this.f + ", bowResponseError=" + this.g + ", gwsQueryId=" + this.h + ", inspectorExtras=" + this.i + ", isIdless=" + this.j + ", latency=" + this.k + ", maxParallelRenderers=" + this.l + ", noFillUrls=" + this.m + ", refreshInterval=" + s80.U(this.n) + ", proactiveRefreshLoadDelayInterval=" + s80.U(this.o) + ", responseCode=" + this.p + ", responseInfoExtras=" + this.q + ", scionQueryEventId=" + this.r + ", isPersistentAdEnabled=" + this.s + ", throttleConfiguration=" + this.t + ", isCrossProcessAdEnabled=" + this.u + ", fullscreenOnShowAfmaTrigger=" + this.v + ", responseId=" + this.w + ")";
    }
}
