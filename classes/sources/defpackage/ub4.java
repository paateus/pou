package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ub4 extends er3 implements cd4 {
    public static cd4 x0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.prewarm.protocol.IPrewarmService");
        return iInterfaceQueryLocalInterface instanceof cd4 ? (cd4) iInterfaceQueryLocalInterface : new ua4(iBinder);
    }
}
