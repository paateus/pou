package defpackage;

import android.os.IBinder;
import defpackage.rx0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ox2 {
    public final rx0 a;

    public ox2(rx0 rx0Var) {
        this.a = rx0Var;
    }

    public static ox2 a(IBinder iBinder) {
        rx0 rx0VarX0 = iBinder == null ? null : rx0.a.x0(iBinder);
        if (rx0VarX0 == null) {
            return null;
        }
        return new ox2(rx0VarX0);
    }
}
