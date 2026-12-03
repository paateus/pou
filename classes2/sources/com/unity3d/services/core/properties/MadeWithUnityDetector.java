package com.unity3d.services.core.properties;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class MadeWithUnityDetector {
    private static final boolean MADE_WITH_UNITY = detect();
    public static final String UNITY_PLAYER_CLASS_NAME = "com.unity3d.player.UnityPlayer";

    private static boolean detect() throws ClassNotFoundException {
        try {
            Class.forName(UNITY_PLAYER_CLASS_NAME);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean isMadeWithUnity() {
        return MADE_WITH_UNITY;
    }
}
