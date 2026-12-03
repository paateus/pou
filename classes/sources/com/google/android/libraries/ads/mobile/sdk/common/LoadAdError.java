package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import defpackage.r14;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LoadAdError extends BaseError<ErrorCode> {

    @SerializedName("Code")
    private final ErrorCode a;

    @SerializedName("Message")
    private final String b;

    @SerializedName("Response Info")
    private final ResponseInfo c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ErrorCode {
        public static final ErrorCode b;
        public static final ErrorCode c;
        public static final ErrorCode d;
        public static final ErrorCode e;
        public static final ErrorCode f;
        public static final ErrorCode g;
        public static final ErrorCode h;
        public static final ErrorCode i;
        public static final ErrorCode j;
        public static final ErrorCode k;
        public static final ErrorCode l;
        public static final /* synthetic */ ErrorCode[] m;
        public final int a;

        static {
            ErrorCode errorCode = new ErrorCode("INTERNAL_ERROR", 0, 0);
            b = errorCode;
            ErrorCode errorCode2 = new ErrorCode("INVALID_REQUEST", 1, 1);
            c = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("NETWORK_ERROR", 2, 2);
            d = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("NO_FILL", 3, 3);
            e = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("TIMEOUT", 4, 4);
            f = errorCode5;
            ErrorCode errorCode6 = new ErrorCode("CANCELLED", 5, 5);
            g = errorCode6;
            ErrorCode errorCode7 = new ErrorCode("NOT_FOUND", 6, 7);
            h = errorCode7;
            ErrorCode errorCode8 = new ErrorCode("APP_ID_MISSING", 7, 8);
            i = errorCode8;
            ErrorCode errorCode9 = new ErrorCode("REQUEST_ID_MISMATCH", 8, 10);
            j = errorCode9;
            ErrorCode errorCode10 = new ErrorCode("INVALID_AD_RESPONSE", 9, 11);
            k = errorCode10;
            ErrorCode errorCode11 = new ErrorCode("AD_RESPONSE_ALREADY_USED", 10, 12);
            l = errorCode11;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5, errorCode6, errorCode7, errorCode8, errorCode9, errorCode10, errorCode11};
            m = errorCodeArr;
            jc0.a(errorCodeArr);
        }

        public ErrorCode(String str, int i2, int i3) {
            this.a = i3;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) m.clone();
        }

        public final int d() {
            return this.a;
        }
    }

    public LoadAdError(ErrorCode errorCode, String str, ResponseInfo responseInfo) {
        errorCode.getClass();
        str.getClass();
        this.a = errorCode;
        this.b = str;
        this.c = responseInfo;
    }

    public static final JsonElement b(ErrorCode errorCode, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive(errorCode.name() + " (" + errorCode.d() + ")");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadAdError)) {
            return false;
        }
        LoadAdError loadAdError = (LoadAdError) obj;
        return this.a == loadAdError.a && vz0.a(this.b, loadAdError.b) && vz0.a(this.c, loadAdError.c);
    }

    public int hashCode() {
        int iA = r14.a(this.b, this.a.hashCode() * 31, 31);
        ResponseInfo responseInfo = this.c;
        return iA + (responseInfo == null ? 0 : responseInfo.hashCode());
    }

    public String toString() {
        String json = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).registerTypeAdapter(ErrorCode.class, new JsonSerializer() { // from class: ha1
            public final JsonElement a(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
                return LoadAdError.b((LoadAdError.ErrorCode) obj, type, jsonSerializationContext);
            }
        }).setPrettyPrinting().serializeNulls().create().toJson(this);
        json.getClass();
        return json;
    }
}
