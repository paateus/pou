package com.google.android.gms.common;

import com.google.android.gms.internal.common.zzah;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class GmsSignatureVerifier {
    public static final zzab a;
    public static final zzab b;
    public static final HashMap c;

    static {
        zzaa zzaaVar = new zzaa();
        zzaaVar.a("com.google.android.gms");
        zzaaVar.b(204200000L);
        zzm zzmVar = zzo.f;
        zzaaVar.c(zzah.v(zzmVar.K1(), zzo.d.K1(), zzo.b.K1()));
        zzm zzmVar2 = zzo.e;
        byte[] bArrK1 = zzmVar2.K1();
        zzm zzmVar3 = zzo.c;
        zzaaVar.d(zzah.v(bArrK1, zzmVar3.K1(), zzo.a.K1()));
        a = zzaaVar.e();
        zzaa zzaaVar2 = new zzaa();
        zzaaVar2.a("com.android.vending");
        zzaaVar2.b(82240000L);
        zzaaVar2.c(zzah.r(zzmVar.K1()));
        zzaaVar2.d(zzah.s(zzmVar2.K1(), zzmVar3.K1()));
        b = zzaaVar2.e();
        c = new HashMap();
    }
}
