package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class a32 {
    public final Map a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static a d(yg0 yg0Var, String str, int[] iArr, boolean z) {
            Iterator it = yg0Var.b().iterator();
            if (!it.hasNext()) {
                return null;
            }
            ae3.a(it.next());
            if (z) {
                throw null;
            }
            throw null;
        }

        public abstract boolean b();

        public abstract String c();
    }

    public a32(Map map) {
        this.a = map;
    }

    public static int[] b(String str) {
        try {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Version string is empty");
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            int iCountTokens = stringTokenizer.countTokens();
            int[] iArr = new int[iCountTokens];
            for (int i = 0; i < iCountTokens; i++) {
                iArr[i] = Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (RuntimeException e) {
            kq0.a("Unable to parse HTTP flags version string: `", str, "`", e);
            return null;
        }
    }

    public static a32 c(ah0 ah0Var, String str, String str2, boolean z) {
        b72 b72VarA = b72.a("Cronet ResolvedFlags#resolve");
        try {
            int[] iArrB = b(str2);
            HashMap map = new HashMap();
            for (Map.Entry entry : ah0Var.b().entrySet()) {
                try {
                    a.d((yg0) entry.getValue(), str, iArrB, z);
                } catch (RuntimeException e) {
                    throw new IllegalArgumentException("Unable to resolve HTTP flag `" + ((String) entry.getKey()) + "`", e);
                }
            }
            a32 a32Var = new a32(map);
            if (b72VarA != null) {
                b72VarA.close();
            }
            return a32Var;
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public Map a() {
        return Collections.unmodifiableMap(this.a);
    }
}
