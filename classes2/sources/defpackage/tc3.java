package defpackage;

import android.app.UiModeManager;
import android.content.Context;

/* loaded from: /content/classes2.dex */
public abstract class tc3 {
    public static UiModeManager a;

    public static e60 a() {
        UiModeManager uiModeManager = a;
        if (uiModeManager == null) {
            return e60.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? e60.OTHER : e60.CTV : e60.MOBILE;
    }

    public static void b(Context context) {
        if (context != null) {
            a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
