package defpackage;

import ads_mobile_sdk.i01;
import ads_mobile_sdk.ir0;
import ads_mobile_sdk.kk1;
import ads_mobile_sdk.r01;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zy3 {
    public static final SignalError a(i01 i01Var) {
        if (!(i01Var instanceof r01)) {
            return new SignalError(i01Var.a() == kk1.b ? SignalError.ErrorCode.c : SignalError.ErrorCode.b, sp3.a(i01Var));
        }
        SignalError.ErrorCode errorCode = SignalError.ErrorCode.d;
        ir0 ir0Var = ir0.b;
        return new SignalError(errorCode, "Operation timed out.");
    }
}
