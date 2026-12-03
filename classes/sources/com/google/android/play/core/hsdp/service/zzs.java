package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzs {
    public static zzr a;

    public static synchronized zzr a(Intent intent, Context context) {
        try {
            if (a == null) {
                zzai zzaiVar = new zzai(intent, context.getApplicationContext());
                zzaiVar.n();
                a = zzaiVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
