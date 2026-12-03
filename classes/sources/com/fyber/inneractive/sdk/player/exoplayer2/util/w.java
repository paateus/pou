package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.os.Trace;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class w {
    public static void a(String str) {
        if (z.a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void a() {
        if (z.a >= 18) {
            Trace.endSection();
        }
    }
}
