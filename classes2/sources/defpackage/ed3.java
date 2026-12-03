package defpackage;

import android.app.UiModeManager;
import android.content.Context;

/* loaded from: /content/classes2.dex */
public abstract class ed3 {
    public static UiModeManager a;

    public static d60 a() {
        UiModeManager uiModeManager = a;
        if (uiModeManager == null) {
            return d60.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? d60.OTHER : d60.CTV : d60.MOBILE;
    }

    public static void b(Context context) {
        if (context != null) {
            a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
