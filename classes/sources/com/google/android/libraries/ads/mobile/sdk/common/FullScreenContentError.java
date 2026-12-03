package com.google.android.libraries.ads.mobile.sdk.common;

import defpackage.r14;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class FullScreenContentError extends BaseError<ErrorCode> {
    public final ErrorCode a;
    public final String b;
    public final MediationAdError c;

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
            ErrorCode errorCode2 = new ErrorCode("AD_REUSED", 1, 1);
            c = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("APP_NOT_FOREGROUND", 2, 3);
            d = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("MEDIATION_SHOW_ERROR", 3, 4);
            e = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("H5_SHOW_AD_NOT_LOADED", 4, 5);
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

        public final int d() {
            return this.a;
        }
    }

    public FullScreenContentError(ErrorCode errorCode, String str, MediationAdError mediationAdError) {
        errorCode.getClass();
        str.getClass();
        this.a = errorCode;
        this.b = str;
        this.c = mediationAdError;
    }

    public ErrorCode a() {
        return this.a;
    }

    public final MediationAdError b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FullScreenContentError)) {
            return false;
        }
        FullScreenContentError fullScreenContentError = (FullScreenContentError) obj;
        return this.a == fullScreenContentError.a && vz0.a(this.b, fullScreenContentError.b) && vz0.a(this.c, fullScreenContentError.c);
    }

    public int hashCode() {
        int iA = r14.a(this.b, this.a.hashCode() * 31, 31);
        MediationAdError mediationAdError = this.c;
        return iA + (mediationAdError == null ? 0 : mediationAdError.hashCode());
    }

    public String toString() {
        return "FullScreenContentError(code=" + this.a + ", message=" + this.b + ", mediationAdError=" + this.c + ")";
    }
}
