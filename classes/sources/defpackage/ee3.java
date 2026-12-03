package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.j01;
import ads_mobile_sdk.l01;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.r01;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ee3 {
    public static bs0 a(ja4 ja4Var) {
        ja4Var.getClass();
        if (ja4Var instanceof q01) {
            return bs0.c;
        }
        if (ja4Var instanceof r01) {
            return bs0.e;
        }
        if (ja4Var instanceof j01) {
            return ((j01) ja4Var).c instanceof CancellationException ? bs0.g : bs0.h;
        }
        if (!(ja4Var instanceof l01)) {
            return bs0.i;
        }
        int iIntValue = ((l01) ja4Var).c.a().intValue();
        return iIntValue == LoadAdError.ErrorCode.h.d() ? bs0.f : iIntValue == LoadAdError.ErrorCode.e.d() ? bs0.d : bs0.i;
    }
}
