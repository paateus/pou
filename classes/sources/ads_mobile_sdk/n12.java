package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoadResult;
import defpackage.p04;
import defpackage.sd4;
import defpackage.y74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n12 implements nh0 {
    public final /* synthetic */ nh0 a;

    public n12(nh0 nh0Var) {
        this.a = nh0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
    
        if (r6.emit(r8, r0) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, r10 r10Var) throws ok1 {
        m12 m12Var;
        nh0 nh0Var;
        Object failure;
        if (r10Var instanceof m12) {
            m12Var = (m12) r10Var;
            int i = m12Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                m12Var.b = i - Integer.MIN_VALUE;
            } else {
                m12Var = new m12(this, r10Var);
            }
        }
        Object objA = m12Var.a;
        Object objF = xz0.f();
        int i2 = m12Var.b;
        if (i2 == 0) {
            n32.b(objA);
            nh0Var = this.a;
            y74 y74Var = (y74) obj;
            if (y74Var instanceof qx2) {
                failure = new NativeAdLoadResult.Failure(((qx2) y74Var).a);
            } else {
                if (!(y74Var instanceof rx2)) {
                    defpackage.iq3.a();
                    return null;
                }
                sd4 sd4Var = (sd4) ((rx2) y74Var).a;
                if (sd4Var instanceof wz1) {
                    InternalNativeAd internalNativeAd = ((wz1) sd4Var).a;
                    internalNativeAd.getClass();
                    q02 q02Var = internalNativeAd.k().b;
                    int i3 = q02Var == null ? -1 : defpackage.fx3.a[q02Var.ordinal()];
                    failure = i3 != 1 ? i3 != 2 ? new NativeAdLoadResult.Failure(new LoadAdError(LoadAdError.ErrorCode.b, "Invalid native ad response.", null)) : new NativeAdLoadResult.CustomNativeAdSuccess(new nc0(internalNativeAd)) : new NativeAdLoadResult.NativeAdSuccess(new l12(internalNativeAd));
                } else {
                    if (!(sd4Var instanceof vz1)) {
                        defpackage.iq3.a();
                        return null;
                    }
                    p04 p04Var = pm1.b;
                    ck1 ck1Var = ((vz1) sd4Var).a;
                    m12Var.c = nh0Var;
                    m12Var.b = 1;
                    objA = p04Var.a(ck1Var, m12Var);
                }
            }
            m12Var.c = null;
            m12Var.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(objA);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = m12Var.c;
            n32.b(objA);
        }
        failure = (NativeAdLoadResult) objA;
        m12Var.c = null;
        m12Var.b = 2;
    }
}
