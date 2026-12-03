package com.unity3d.ads.adplayer.model;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ShowStatus {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ ShowStatus[] $VALUES;
    public static final ShowStatus COMPLETED = new ShowStatus("COMPLETED", 0);
    public static final ShowStatus SKIPPED = new ShowStatus("SKIPPED", 1);
    public static final ShowStatus ERROR = new ShowStatus("ERROR", 2);

    private static final /* synthetic */ ShowStatus[] $values() {
        return new ShowStatus[]{COMPLETED, SKIPPED, ERROR};
    }

    static {
        ShowStatus[] showStatusArr$values = $values();
        $VALUES = showStatusArr$values;
        $ENTRIES = jc0.a(showStatusArr$values);
    }

    private ShowStatus(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static ShowStatus valueOf(String str) {
        return (ShowStatus) Enum.valueOf(ShowStatus.class, str);
    }

    public static ShowStatus[] values() {
        return (ShowStatus[]) $VALUES.clone();
    }
}
