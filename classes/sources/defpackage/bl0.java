package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class bl0 {
    public static final dl0 a = new cl0();
    public static final dl0 b = b();

    public static void a(Fragment fragment, Fragment fragment2, boolean z, fj fjVar, boolean z2) {
        if (z) {
            fragment2.r();
        } else {
            fragment.r();
        }
    }

    public static dl0 b() {
        try {
            return (dl0) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(fj fjVar, fj fjVar2) {
        for (int size = fjVar.size() - 1; size >= 0; size--) {
            if (!fjVar2.containsKey((String) fjVar.j(size))) {
                fjVar.h(size);
            }
        }
    }

    public static void d(ArrayList arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
