package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yk0 {
    public static final yk0 a = new yk0();
    public static c b = c.d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface b {
    }

    public static final void d(String str, j43 j43Var) {
        j43Var.getClass();
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, j43Var);
        throw j43Var;
    }

    public static final void f(Fragment fragment, String str) {
        fragment.getClass();
        str.getClass();
        wk0 wk0Var = new wk0(fragment, str);
        yk0 yk0Var = a;
        yk0Var.e(wk0Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_REUSE) && yk0Var.o(cVarB, fragment.getClass(), wk0Var.getClass())) {
            yk0Var.c(cVarB, wk0Var);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        al0 al0Var = new al0(fragment, viewGroup);
        yk0 yk0Var = a;
        yk0Var.e(al0Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && yk0Var.o(cVarB, fragment.getClass(), al0Var.getClass())) {
            yk0Var.c(cVarB, al0Var);
        }
    }

    public static final void h(Fragment fragment) {
        fragment.getClass();
        lp0 lp0Var = new lp0(fragment);
        yk0 yk0Var = a;
        yk0Var.e(lp0Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && yk0Var.o(cVarB, fragment.getClass(), lp0Var.getClass())) {
            yk0Var.c(cVarB, lp0Var);
        }
    }

    public static final void i(Fragment fragment) {
        fragment.getClass();
        mp0 mp0Var = new mp0(fragment);
        yk0 yk0Var = a;
        yk0Var.e(mp0Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && yk0Var.o(cVarB, fragment.getClass(), mp0Var.getClass())) {
            yk0Var.c(cVarB, mp0Var);
        }
    }

    public static final void j(Fragment fragment) {
        fragment.getClass();
        np0 np0Var = new np0(fragment);
        yk0 yk0Var = a;
        yk0Var.e(np0Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && yk0Var.o(cVarB, fragment.getClass(), np0Var.getClass())) {
            yk0Var.c(cVarB, np0Var);
        }
    }

    public static final void k(Fragment fragment) {
        fragment.getClass();
        sj2 sj2Var = new sj2(fragment);
        yk0 yk0Var = a;
        yk0Var.e(sj2Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && yk0Var.o(cVarB, fragment.getClass(), sj2Var.getClass())) {
            yk0Var.c(cVarB, sj2Var);
        }
    }

    public static final void l(Fragment fragment, boolean z) {
        fragment.getClass();
        tj2 tj2Var = new tj2(fragment, z);
        yk0 yk0Var = a;
        yk0Var.e(tj2Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && yk0Var.o(cVarB, fragment.getClass(), tj2Var.getClass())) {
            yk0Var.c(cVarB, tj2Var);
        }
    }

    public static final void m(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        viewGroup.getClass();
        cb3 cb3Var = new cb3(fragment, viewGroup);
        yk0 yk0Var = a;
        yk0Var.e(cb3Var);
        c cVarB = yk0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && yk0Var.o(cVarB, fragment.getClass(), cb3Var.getClass())) {
            yk0Var.c(cVarB, cb3Var);
        }
    }

    public final c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.Z()) {
                FragmentManager fragmentManagerC = fragment.C();
                fragmentManagerC.getClass();
                if (fragmentManagerC.B0() != null) {
                    c cVarB0 = fragmentManagerC.B0();
                    cVarB0.getClass();
                    return cVarB0;
                }
            }
            fragment = fragment.B();
        }
        return b;
    }

    public final void c(c cVar, final j43 j43Var) {
        Fragment fragmentA = j43Var.a();
        final String name = fragmentA.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), j43Var);
        }
        cVar.b();
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            n(fragmentA, new Runnable() { // from class: xk0
                @Override // java.lang.Runnable
                public final void run() {
                    yk0.d(name, j43Var);
                }
            });
        }
    }

    public final void e(j43 j43Var) {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(j43Var.a().getClass().getName()), j43Var);
        }
    }

    public final void n(Fragment fragment, Runnable runnable) {
        if (!fragment.Z()) {
            runnable.run();
            return;
        }
        Handler handlerG = fragment.C().v0().g();
        handlerG.getClass();
        if (vz0.a(handlerG.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerG.post(runnable);
        }
    }

    public final boolean o(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (vz0.a(cls2.getSuperclass(), j43.class) || !bw.P(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c {
        public static final a c = new a(null);
        public static final c d = new c(vj2.e(), null, dc1.i());
        public final Set a;
        public final Map b;

        public c(Set set, b bVar, Map map) {
            set.getClass();
            map.getClass();
            this.a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.b = linkedHashMap;
        }

        public final Set a() {
            return this.a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.b;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {
            public /* synthetic */ a(d50 d50Var) {
                this();
            }

            public a() {
            }
        }
    }
}
