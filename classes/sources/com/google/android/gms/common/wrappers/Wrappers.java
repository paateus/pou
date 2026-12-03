package com.google.android.gms.common.wrappers;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class Wrappers {
    public static final Wrappers b = new Wrappers();
    public PackageManagerWrapper a = null;

    public static PackageManagerWrapper a(Context context) {
        return b.b(context);
    }

    public final synchronized PackageManagerWrapper b(Context context) {
        try {
            if (this.a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.a = new PackageManagerWrapper(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
