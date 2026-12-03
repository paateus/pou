package defpackage;

import ads_mobile_sdk.ky3;
import ads_mobile_sdk.n34;
import ads_mobile_sdk.wu2;
import java.util.Locale;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rz3 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public rz3(ky3 ky3Var, wu2 wu2Var, long j) {
        int iA = e34.a(((~2143124030) & 85005376) | 430547086, (2143124030 & 878451808) | 1894615585, -1294155075, 737454769) ^ (1747844822 % 1617876982);
        Locale locale = Locale.US;
        Object[] objArr = new Object[iA];
        objArr[0] = Long.valueOf(ky3Var.d());
        objArr[1] = Long.valueOf(wu2Var.e());
        Long lValueOf = Long.valueOf(j);
        objArr[2] = lValueOf;
        super(String.format(locale, n34.a("bk3t6gFTc30="), objArr));
        Optional.of(wu2Var);
        Optional.of(lValueOf);
    }

    public rz3(ky3 ky3Var, Exception exc) {
        super(String.format(Locale.US, n34.a("bk0="), Long.valueOf(ky3Var.d())), exc);
        Optional.empty();
        Optional.empty();
    }
}
