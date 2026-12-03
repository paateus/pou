package ads_mobile_sdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xn0 implements z54 {
    public final Context a;

    public xn0(Context context) {
        context.getClass();
        this.a = context;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.DISPLAY_COUNT;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        DisplayManager displayManager = (DisplayManager) this.a.getSystemService(DisplayManager.class);
        return displayManager != null ? new q01(new wn0(displayManager.getDisplays().length)) : new m01("Unable to get display service", kk1.a);
    }
}
