package defpackage;

import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class pa1 {
    public static ma1 a(ma1 ma1Var, ma1 ma1Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < ma1Var.f() + ma1Var2.f()) {
            Locale localeC = i < ma1Var.f() ? ma1Var.c(i) : ma1Var2.c(i - ma1Var.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i++;
        }
        return ma1.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static ma1 b(ma1 ma1Var, ma1 ma1Var2) {
        return (ma1Var == null || ma1Var.e()) ? ma1.d() : a(ma1Var, ma1Var2);
    }
}
