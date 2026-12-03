package com.google.android.libraries.ads.mobile.sdk.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdInspectorError extends BaseError<ErrorCode> {
    public final ErrorCode a;
    public final String b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ErrorCode {
        public static final ErrorCode b;
        public static final ErrorCode c;
        public static final ErrorCode d;
        public static final ErrorCode e;
        public static final ErrorCode f;
        public static final /* synthetic */ ErrorCode[] g;
        public final int a;

        static {
            ErrorCode errorCode = new ErrorCode("INTERNAL_ERROR", 0, 0);
            b = errorCode;
            ErrorCode errorCode2 = new ErrorCode("FAILED_TO_LOAD", 1, 1);
            c = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("NOT_IN_TEST_MODE", 2, 2);
            d = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("ALREADY_OPEN", 3, 3);
            e = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("DISABLED", 4, 4);
            f = errorCode5;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5};
            g = errorCodeArr;
            jc0.a(errorCodeArr);
        }

        public ErrorCode(String str, int i, int i2) {
            this.a = i2;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) g.clone();
        }
    }

    public AdInspectorError(ErrorCode errorCode, String str) {
        errorCode.getClass();
        str.getClass();
        this.a = errorCode;
        this.b = str;
    }

    public String a() {
        return this.b;
    }
}
