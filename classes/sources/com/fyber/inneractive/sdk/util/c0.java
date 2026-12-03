package com.fyber.inneractive.sdk.util;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class c0 {
    public static String a(int i) {
        if (i <= 0) {
            return "00:00:00.000";
        }
        long j = i;
        long j2 = j / 3600000;
        TimeUnit timeUnit = TimeUnit.HOURS;
        long millis = (j - timeUnit.toMillis(j2)) / 60000;
        long millis2 = j - timeUnit.toMillis(j2);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        long millis3 = (millis2 - timeUnit2.toMillis(millis)) / 1000;
        return String.format("%02d:%02d:%02d.%03d", Long.valueOf(j2), Long.valueOf(millis), Long.valueOf(millis3), Long.valueOf(((j - timeUnit.toMillis(j2)) - timeUnit2.toMillis(millis)) - TimeUnit.SECONDS.toMillis(millis3)));
    }

    public static String a(long j, long j2, long j3) {
        long j4 = (j - j2) - j3;
        long j5 = j4 / 1000;
        long millis = j4 - TimeUnit.SECONDS.toMillis(j5);
        Locale locale = Locale.US;
        return j5 + "." + millis;
    }
}
