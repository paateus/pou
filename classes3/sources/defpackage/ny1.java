package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public enum ny1 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final a b = new a(null);
    public final String a;

    ny1(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final ny1 a(String str) throws IOException {
            str.getClass();
            ny1 ny1Var = ny1.HTTP_1_0;
            if (vz0.a(str, ny1Var.a)) {
                return ny1Var;
            }
            ny1 ny1Var2 = ny1.HTTP_1_1;
            if (vz0.a(str, ny1Var2.a)) {
                return ny1Var2;
            }
            ny1 ny1Var3 = ny1.H2_PRIOR_KNOWLEDGE;
            if (vz0.a(str, ny1Var3.a)) {
                return ny1Var3;
            }
            ny1 ny1Var4 = ny1.HTTP_2;
            if (vz0.a(str, ny1Var4.a)) {
                return ny1Var4;
            }
            ny1 ny1Var5 = ny1.SPDY_3;
            if (vz0.a(str, ny1Var5.a)) {
                return ny1Var5;
            }
            ny1 ny1Var6 = ny1.QUIC;
            if (vz0.a(str, ny1Var6.a)) {
                return ny1Var6;
            }
            uq0.a(vz0.h("Unexpected protocol: ", str));
            return null;
        }

        public a() {
        }
    }
}
