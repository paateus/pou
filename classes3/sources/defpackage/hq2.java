package defpackage;

import java.net.ProtocolException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class hq2 {
    public static final a d = new a(null);
    public final ny1 a;
    public final int b;
    public final String c;

    public hq2(ny1 ny1Var, int i, String str) {
        ny1Var.getClass();
        str.getClass();
        this.a = ny1Var;
        this.b = i;
        this.c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a == ny1.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        return sb.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final hq2 a(String str) throws ProtocolException, NumberFormatException {
            ny1 ny1Var;
            int i;
            String strSubstring;
            str.getClass();
            if (as2.L(str, "HTTP/1.", false, 2, (Object) null)) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(vz0.h("Unexpected status line: ", str));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    ny1Var = ny1.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException(vz0.h("Unexpected status line: ", str));
                    }
                    ny1Var = ny1.HTTP_1_1;
                }
            } else {
                if (!as2.L(str, "ICY ", false, 2, (Object) null)) {
                    throw new ProtocolException(vz0.h("Unexpected status line: ", str));
                }
                ny1Var = ny1.HTTP_1_0;
                i = 4;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException(vz0.h("Unexpected status line: ", str));
            }
            try {
                int i3 = Integer.parseInt(str.substring(i, i2));
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException(vz0.h("Unexpected status line: ", str));
                    }
                    strSubstring = str.substring(i + 4);
                }
                return new hq2(ny1Var, i3, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(vz0.h("Unexpected status line: ", str));
            }
        }

        public a() {
        }
    }
}
