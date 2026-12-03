package com.unity3d.ads.core.data.model.exception;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ExposureException extends Exception {
    private final Object[] parameters;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposureException(String str, Object[] objArr) {
        super(str);
        str.getClass();
        objArr.getClass();
        this.parameters = objArr;
    }

    public final Object[] getParameters() {
        return this.parameters;
    }
}
