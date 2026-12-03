package defpackage;

import java.util.Arrays;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class ru2 {
    public static final String b(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " \u00b5s";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " \u00b5s";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        jr2 jr2Var = jr2.a;
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final void c(mu2 mu2Var, tu2 tu2Var, String str) {
        Logger loggerA = uu2.h.a();
        StringBuilder sb = new StringBuilder();
        sb.append(tu2Var.f());
        sb.append(' ');
        jr2 jr2Var = jr2.a;
        sb.append(String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)));
        sb.append(": ");
        sb.append(mu2Var.b());
        loggerA.fine(sb.toString());
    }
}
