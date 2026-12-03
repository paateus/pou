package defpackage;

import ads_mobile_sdk.j53;
import ads_mobile_sdk.qv1;
import ads_mobile_sdk.rc2;
import ads_mobile_sdk.u83;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l64 {
    public static du3 a(l64 l64Var, String str, boolean z, boolean z2, j53 j53Var, int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            j53Var = j53.d;
        }
        l64Var.getClass();
        str.getClass();
        j53Var.getClass();
        try {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            if (!z) {
                if (objNewInstance instanceof MediationAdapter) {
                    MediationAdapter mediationAdapter = (MediationAdapter) objNewInstance;
                    if (((j53Var == j53.f && (mediationAdapter instanceof MediationBannerAdapter)) || ((j53Var == j53.h && (mediationAdapter instanceof MediationInterstitialAdapter)) || (j53Var == j53.i && (mediationAdapter instanceof MediationNativeAdapter)))) && !z2) {
                        return new rc2((MediationAdapter) objNewInstance);
                    }
                }
                if (objNewInstance instanceof Adapter) {
                    return new qv1((Adapter) objNewInstance);
                }
            } else if (objNewInstance instanceof RtbAdapter) {
                return new u83((RtbAdapter) objNewInstance);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
