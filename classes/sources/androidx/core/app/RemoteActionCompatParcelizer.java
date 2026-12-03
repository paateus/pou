package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.d33;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(d33 d33Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) d33Var.v(remoteActionCompat.a, 1);
        remoteActionCompat.b = d33Var.l(remoteActionCompat.b, 2);
        remoteActionCompat.c = d33Var.l(remoteActionCompat.c, 3);
        remoteActionCompat.d = (PendingIntent) d33Var.r(remoteActionCompat.d, 4);
        remoteActionCompat.e = d33Var.h(remoteActionCompat.e, 5);
        remoteActionCompat.f = d33Var.h(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, d33 d33Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        d33Var.x(false, false);
        d33Var.M(remoteActionCompat.a, 1);
        d33Var.D(remoteActionCompat.b, 2);
        d33Var.D(remoteActionCompat.c, 3);
        d33Var.H(remoteActionCompat.d, 4);
        d33Var.z(remoteActionCompat.e, 5);
        d33Var.z(remoteActionCompat.f, 6);
    }
}
