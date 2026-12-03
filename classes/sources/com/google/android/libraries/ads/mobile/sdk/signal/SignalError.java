package com.google.android.libraries.ads.mobile.sdk.signal;

import com.google.android.libraries.ads.mobile.sdk.common.BaseError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SignalError extends BaseError<ErrorCode> {
    public final ErrorCode a;
    public final String b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ErrorCode {
        public static final ErrorCode b;
        public static final ErrorCode c;
        public static final ErrorCode d;
        public static final /* synthetic */ ErrorCode[] e;
        public final int a;

        static {
            ErrorCode errorCode = new ErrorCode("INTERNAL_ERROR", 0, 0);
            b = errorCode;
            ErrorCode errorCode2 = new ErrorCode("INVALID_REQUEST", 1, 1);
            c = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("TIMEOUT", 2, 2);
            d = errorCode3;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3};
            e = errorCodeArr;
            jc0.a(errorCodeArr);
        }

        public ErrorCode(String str, int i, int i2) {
            this.a = i2;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) e.clone();
        }
    }

    public SignalError(ErrorCode errorCode, String str) {
        errorCode.getClass();
        str.getClass();
        this.a = errorCode;
        this.b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignalError)) {
            return false;
        }
        SignalError signalError = (SignalError) obj;
        return this.a == signalError.a && vz0.a(this.b, signalError.b);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return "SignalError(code=" + this.a + ", message=" + this.b + ")";
    }
}
