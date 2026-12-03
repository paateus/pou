package org.chromium.net;

import android.net.TrafficStats;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ThreadStatsUid {
    private static final Method sClearThreadStatsUid;
    private static final Method sSetThreadStatsUid;

    static {
        try {
            sSetThreadStatsUid = TrafficStats.class.getMethod("setThreadStatsUid", Integer.TYPE);
            sClearThreadStatsUid = TrafficStats.class.getMethod("clearThreadStatsUid", null);
        } catch (NoSuchMethodException | SecurityException e) {
            en3.a("Unable to get TrafficStats methods", e);
        }
    }

    public static void clear() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            sClearThreadStatsUid.invoke(null, null);
        } catch (IllegalAccessException e) {
            en3.a("TrafficStats.clearThreadStatsUid failed", e);
        } catch (InvocationTargetException e2) {
            en3.a("TrafficStats.clearThreadStatsUid failed", e2);
        }
    }

    public static void set(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            sSetThreadStatsUid.invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            en3.a("TrafficStats.setThreadStatsUid failed", e);
        } catch (InvocationTargetException e2) {
            en3.a("TrafficStats.setThreadStatsUid failed", e2);
        }
    }
}
