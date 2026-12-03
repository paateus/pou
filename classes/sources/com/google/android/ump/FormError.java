package com.google.android.ump;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class FormError {
    public final int a;
    public final String b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    public FormError(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public String a() {
        return this.b;
    }
}
