package com.unity3d.ads.core.log;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LogLevelInternal {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ LogLevelInternal[] $VALUES;
    private final int level;
    public static final LogLevelInternal DISABLED = new LogLevelInternal("DISABLED", 0, 0);
    public static final LogLevelInternal ERROR = new LogLevelInternal("ERROR", 1, 1);
    public static final LogLevelInternal INFO = new LogLevelInternal("INFO", 2, 2);
    public static final LogLevelInternal DEBUG = new LogLevelInternal("DEBUG", 3, 3);
    public static final LogLevelInternal TRACE = new LogLevelInternal("TRACE", 4, 4);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevelInternal.values().length];
            try {
                iArr[LogLevelInternal.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevelInternal.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevelInternal.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevelInternal.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevelInternal.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ LogLevelInternal[] $values() {
        return new LogLevelInternal[]{DISABLED, ERROR, INFO, DEBUG, TRACE};
    }

    static {
        LogLevelInternal[] logLevelInternalArr$values = $values();
        $VALUES = logLevelInternalArr$values;
        $ENTRIES = jc0.a(logLevelInternalArr$values);
    }

    private LogLevelInternal(String str, int i, int i2) {
        this.level = i2;
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static LogLevelInternal valueOf(String str) {
        return (LogLevelInternal) Enum.valueOf(LogLevelInternal.class, str);
    }

    public static LogLevelInternal[] values() {
        return (LogLevelInternal[]) $VALUES.clone();
    }

    public final int getLevel$unity_ads_defaultRelease() {
        return this.level;
    }

    public final int toAndroidLogLevel() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return Integer.MAX_VALUE;
        }
        if (i == 2) {
            return 6;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 2;
        }
        iq3.a();
        return 0;
    }
}
