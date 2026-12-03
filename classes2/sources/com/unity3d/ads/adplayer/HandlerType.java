package com.unity3d.ads.adplayer;

import defpackage.ic0;
import defpackage.jc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HandlerType {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ HandlerType[] $VALUES;
    private final String jsPath;
    public static final HandlerType CALLBACK = new HandlerType("CALLBACK", 0, "handleCallback");
    public static final HandlerType INVOCATION = new HandlerType("INVOCATION", 1, "handleInvocation");
    public static final HandlerType EVENT = new HandlerType("EVENT", 2, "handleEvent");

    private static final /* synthetic */ HandlerType[] $values() {
        return new HandlerType[]{CALLBACK, INVOCATION, EVENT};
    }

    static {
        HandlerType[] handlerTypeArr$values = $values();
        $VALUES = handlerTypeArr$values;
        $ENTRIES = jc0.a(handlerTypeArr$values);
    }

    private HandlerType(String str, int i, String str2) {
        this.jsPath = str2;
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static HandlerType valueOf(String str) {
        return (HandlerType) Enum.valueOf(HandlerType.class, str);
    }

    public static HandlerType[] values() {
        return (HandlerType[]) $VALUES.clone();
    }

    public final String getJsPath() {
        return this.jsPath;
    }
}
