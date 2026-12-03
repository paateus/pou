package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.gl1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class il1 {
    public static final Object a = new Object();
    public static final Object b = new Object();

    public static Bundle a(gl1.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatD = aVar.d();
        bundle.putInt("icon", iconCompatD != null ? iconCompatD.c() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    public static Bundle b(l12 l12Var) {
        new Bundle();
        throw null;
    }

    public static Bundle[] c(l12[] l12VarArr) {
        if (l12VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[l12VarArr.length];
        for (int i = 0; i < l12VarArr.length; i++) {
            l12 l12Var = l12VarArr[i];
            bundleArr[i] = b(null);
        }
        return bundleArr;
    }
}
