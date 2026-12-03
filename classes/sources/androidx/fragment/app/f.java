package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ga1;
import defpackage.uk0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class f {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public uk0 d;

    public void A(uk0 uk0Var) {
        this.d = uk0Var;
    }

    public FragmentState B(String str, FragmentState fragmentState) {
        HashMap map = this.c;
        return fragmentState != null ? (FragmentState) map.put(str, fragmentState) : (FragmentState) map.remove(str);
    }

    public void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            h31.a("Fragment already added: ", fragment);
            return;
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.l = true;
    }

    public void b() {
        this.b.values().removeAll(Collections.singleton(null));
    }

    public boolean c(String str) {
        return this.b.get(str) != null;
    }

    public void d(int i) {
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                eVar.t(i);
            }
        }
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (e eVar : this.b.values()) {
                printWriter.print(str);
                if (eVar != null) {
                    Fragment fragmentK = eVar.k();
                    printWriter.println(fragmentK);
                    fragmentK.f(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) this.a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    public Fragment f(String str) {
        e eVar = (e) this.b.get(str);
        if (eVar != null) {
            return eVar.k();
        }
        return null;
    }

    public Fragment g(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.a.get(size);
            if (fragment != null && fragment.x == i) {
                return fragment;
            }
        }
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                Fragment fragmentK = eVar.k();
                if (fragmentK.x == i) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.a.get(size);
                if (fragment != null && str.equals(fragment.z)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                Fragment fragmentK = eVar.k();
                if (str.equals(fragmentK.z)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    public Fragment i(String str) {
        Fragment fragmentH;
        for (e eVar : this.b.values()) {
            if (eVar != null && (fragmentH = eVar.k().h(str)) != null) {
                return fragmentH;
            }
        }
        return null;
    }

    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.H;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.a.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = (Fragment) this.a.get(i);
            if (fragment2.H == viewGroup && (view2 = fragment2.I) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.a.get(iIndexOf);
            if (fragment3.H == viewGroup && (view = fragment3.I) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public List k() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    public List l() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                arrayList.add(eVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public ArrayList m() {
        return new ArrayList(this.c.values());
    }

    public e n(String str) {
        return (e) this.b.get(str);
    }

    public List o() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public uk0 p() {
        return this.d;
    }

    public FragmentState q(String str) {
        return (FragmentState) this.c.get(str);
    }

    public void r(e eVar) {
        Fragment fragmentK = eVar.k();
        if (c(fragmentK.f)) {
            return;
        }
        this.b.put(fragmentK.f, eVar);
        if (fragmentK.D) {
            boolean z = fragmentK.C;
            uk0 uk0Var = this.d;
            if (z) {
                uk0Var.f(fragmentK);
            } else {
                uk0Var.p(fragmentK);
            }
            fragmentK.D = false;
        }
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    public void s(e eVar) {
        Fragment fragmentK = eVar.k();
        if (fragmentK.C) {
            this.d.p(fragmentK);
        }
        if (((e) this.b.put(fragmentK.f, null)) != null && FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    public void t() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) this.b.get(((Fragment) obj).f);
            if (eVar != null) {
                eVar.m();
            }
        }
        for (e eVar2 : this.b.values()) {
            if (eVar2 != null) {
                eVar2.m();
                Fragment fragmentK = eVar2.k();
                if (fragmentK.m && !fragmentK.c0()) {
                    if (fragmentK.n && !this.c.containsKey(fragmentK.f)) {
                        eVar2.r();
                    }
                    s(eVar2);
                }
            }
        }
    }

    public void u(Fragment fragment) {
        synchronized (this.a) {
            this.a.remove(fragment);
        }
        fragment.l = false;
    }

    public void v() {
        this.b.clear();
    }

    public void w(List list) {
        this.a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    ga1.a("No instantiated fragment for (", str, ")");
                    return;
                }
                if (FragmentManager.I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    public void x(ArrayList arrayList) {
        this.c.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            FragmentState fragmentState = (FragmentState) obj;
            this.c.put(fragmentState.b, fragmentState);
        }
    }

    public ArrayList y() {
        ArrayList arrayList = new ArrayList(this.b.size());
        for (e eVar : this.b.values()) {
            if (eVar != null) {
                Fragment fragmentK = eVar.k();
                eVar.r();
                arrayList.add(fragmentK.f);
                if (FragmentManager.I0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.b);
                }
            }
        }
        return arrayList;
    }

    public ArrayList z() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.a.size());
                ArrayList arrayList2 = this.a;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.f);
                    if (FragmentManager.I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
