package ads_mobile_sdk;

import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f81 {
    public final URL a;
    public final String b;
    public final Map c;
    public final byte[] d;
    public final ss0 e;
    public final defpackage.ep3 f;

    public f81(URL url, String str, Map map, byte[] bArr, ss0 ss0Var, defpackage.ep3 ep3Var) {
        this.a = url;
        this.b = str;
        this.c = map;
        this.d = bArr;
        this.e = ss0Var;
        this.f = ep3Var;
    }

    public final byte[] a() {
        return this.d;
    }

    public final ss0 b() {
        return this.e;
    }

    public final Map c() {
        return this.c;
    }

    public final defpackage.ep3 d() {
        return this.f;
    }

    public final String e() {
        return this.b;
    }

    public final URL f() {
        return this.a;
    }

    public final e81 g() {
        return new e81(this);
    }

    public final t22 h() {
        a aVarQ = new a().q(this.a);
        String str = this.b;
        byte[] bArr = this.d;
        a aVarH = aVarQ.h(str, bArr != null ? a.o(u22.Companion, bArr, (nd1) null, 0, 0, 7, (Object) null) : null);
        for (Map.Entry entry : this.c.entrySet()) {
            aVarH.a((String) entry.getKey(), (String) entry.getValue());
        }
        return aVarH.b();
    }

    public final String toString() {
        return "HttpRequest{method=" + this.b + ", url=" + this.a + ", headers=" + this.c + "}";
    }
}
