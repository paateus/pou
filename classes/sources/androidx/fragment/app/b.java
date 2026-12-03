package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.c;
import androidx.fragment.app.h;
import defpackage.bl0;
import defpackage.dl0;
import defpackage.dq;
import defpackage.fj;
import defpackage.j33;
import defpackage.o33;
import defpackage.ru1;
import defpackage.wm1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b extends androidx.fragment.app.h {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.e.c.values().length];
            a = iArr;
            try {
                iArr[h.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.fragment.app.b$b, reason: collision with other inner class name */
    public class RunnableC0014b implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ h.e b;

        public RunnableC0014b(List list, h.e eVar) {
            this.a = list;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains(this.b)) {
                this.a.remove(this.b);
                b.this.s(this.b);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ View b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ h.e d;
        public final /* synthetic */ k e;

        public c(ViewGroup viewGroup, View view, boolean z, h.e eVar, k kVar) {
            this.a = viewGroup;
            this.b = view;
            this.c = z;
            this.d = eVar;
            this.e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.endViewTransition(this.b);
            if (this.c) {
                this.d.e().a(this.b);
            }
            this.e.a();
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.d + " has ended.");
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements dq.a {
        public final /* synthetic */ Animator a;
        public final /* synthetic */ h.e b;

        public d(Animator animator, h.e eVar) {
            this.a = animator;
            this.b = eVar;
        }

        @Override // dq.a
        public void onCancel() {
            this.a.end();
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.b + " has been canceled.");
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements dq.a {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ k c;
        public final /* synthetic */ h.e d;

        public f(View view, ViewGroup viewGroup, k kVar, h.e eVar) {
            this.a = view;
            this.b = viewGroup;
            this.c = kVar;
            this.d = eVar;
        }

        @Override // dq.a
        public void onCancel() {
            this.a.clearAnimation();
            this.b.endViewTransition(this.a);
            this.c.a();
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.d + " has been cancelled.");
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements Runnable {
        public final /* synthetic */ h.e a;
        public final /* synthetic */ h.e b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ fj d;

        public g(h.e eVar, h.e eVar2, boolean z, fj fjVar) {
            this.a = eVar;
            this.b = eVar2;
            this.c = z;
            this.d = fjVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bl0.a(this.a.f(), this.b.f(), this.c, this.d, false);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements Runnable {
        public final /* synthetic */ dl0 a;
        public final /* synthetic */ View b;
        public final /* synthetic */ Rect c;

        public h(dl0 dl0Var, View view, Rect rect) {
            this.a = dl0Var;
            this.b = view;
            this.c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.h(this.b, this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i implements Runnable {
        public final /* synthetic */ ArrayList a;

        public i(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            bl0.d(this.a, 4);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class j implements Runnable {
        public final /* synthetic */ m a;
        public final /* synthetic */ h.e b;

        public j(m mVar, h.e eVar) {
            this.a = mVar;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.b + "has completed");
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class k extends l {
        public boolean c;
        public boolean d;
        public c.a e;

        public k(h.e eVar, dq dqVar, boolean z) {
            super(eVar, dqVar);
            this.d = false;
            this.c = z;
        }

        public c.a e(Context context) throws Resources.NotFoundException {
            if (this.d) {
                return this.e;
            }
            c.a aVarB = androidx.fragment.app.c.b(context, b().f(), b().e() == h.e.c.VISIBLE, this.c);
            this.e = aVarB;
            this.d = true;
            return aVarB;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class l {
        public final h.e a;
        public final dq b;

        public l(h.e eVar, dq dqVar) {
            this.a = eVar;
            this.b = dqVar;
        }

        public void a() {
            this.a.d(this.b);
        }

        public h.e b() {
            return this.a;
        }

        public dq c() {
            return this.b;
        }

        public boolean d() {
            h.e.c cVarD = h.e.c.d(this.a.f().I);
            h.e.c cVarE = this.a.e();
            if (cVarD == cVarE) {
                return true;
            }
            h.e.c cVar = h.e.c.VISIBLE;
            return (cVarD == cVar || cVarE == cVar) ? false : true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class m extends l {
        public final Object c;
        public final boolean d;
        public final Object e;

        public m(h.e eVar, dq dqVar, boolean z, boolean z2) {
            super(eVar, dqVar);
            if (eVar.e() == h.e.c.VISIBLE) {
                this.c = z ? eVar.f().H() : eVar.f().q();
                this.d = z ? eVar.f().k() : eVar.f().j();
            } else {
                this.c = z ? eVar.f().K() : eVar.f().t();
                this.d = true;
            }
            if (!z2) {
                this.e = null;
            } else if (z) {
                this.e = eVar.f().M();
            } else {
                this.e = eVar.f().L();
            }
        }

        public dl0 e() {
            dl0 dl0VarF = f(this.c);
            dl0 dl0VarF2 = f(this.e);
            if (dl0VarF == null || dl0VarF2 == null || dl0VarF == dl0VarF2) {
                return dl0VarF != null ? dl0VarF : dl0VarF2;
            }
            StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            sb.append(b().f());
            sb.append(" returned Transition ");
            sb.append(this.c);
            hy2.a(sb, " which uses a different Transition  type than its shared element transition ", this.e);
            return null;
        }

        public final dl0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            dl0 dl0Var = bl0.a;
            if (dl0Var != null && dl0Var.e(obj)) {
                return dl0Var;
            }
            dl0 dl0Var2 = bl0.b;
            if (dl0Var2 != null && dl0Var2.e(obj)) {
                return dl0Var2;
            }
            StringBuilder sb = new StringBuilder("Transition ");
            sb.append(obj);
            Fragment fragmentF = b().f();
            sb.append(" for fragment ");
            sb.append(fragmentF);
            sb.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(sb.toString());
        }

        public Object g() {
            return this.e;
        }

        public Object h() {
            return this.c;
        }

        public boolean i() {
            return this.e != null;
        }

        public boolean j() {
            return this.d;
        }
    }

    public b(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    @Override // androidx.fragment.app.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(List list, boolean z) throws Resources.NotFoundException {
        int i2;
        Iterator it = list.iterator();
        h.e eVar = null;
        h.e eVar2 = null;
        while (it.hasNext()) {
            h.e eVar3 = (h.e) it.next();
            h.e.c cVarD = h.e.c.d(eVar3.f().I);
            int i3 = a.a[eVar3.e().ordinal()];
            if (i3 == 1 || i3 == 2 || i3 == 3) {
                if (cVarD == h.e.c.VISIBLE && eVar == null) {
                    eVar = eVar3;
                }
            } else if (i3 == 4 && cVarD != h.e.c.VISIBLE) {
                eVar2 = eVar3;
            }
        }
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Executing operations from " + eVar + " to " + eVar2);
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        y(list);
        Iterator it2 = list.iterator();
        while (true) {
            i2 = 0;
            z = false;
            boolean z2 = false;
            if (!it2.hasNext()) {
                break;
            }
            h.e eVar4 = (h.e) it2.next();
            dq dqVar = new dq();
            eVar4.j(dqVar);
            arrayList.add(new k(eVar4, dqVar, z));
            dq dqVar2 = new dq();
            eVar4.j(dqVar2);
            if (z) {
                if (eVar4 == eVar) {
                    z2 = true;
                }
            } else if (eVar4 == eVar2) {
            }
            arrayList2.add(new m(eVar4, dqVar2, z, z2));
            eVar4.a(new RunnableC0014b(arrayList3, eVar4));
        }
        Map mapX = x(arrayList2, arrayList3, z, eVar, eVar2);
        w(arrayList, arrayList3, mapX.containsValue(Boolean.TRUE), mapX);
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            s((h.e) obj);
        }
        arrayList3.clear();
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + eVar + " to " + eVar2);
        }
    }

    public void s(h.e eVar) {
        eVar.e().a(eVar.f().I);
    }

    public void t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (o33.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    public void u(Map map, View view) {
        String strY = j33.y(view);
        if (strY != null) {
            map.put(strY, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    public void v(fj fjVar, Collection collection) {
        Iterator it = fjVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(j33.y((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    public final void w(List list, List list2, boolean z, Map map) throws Resources.NotFoundException {
        h.e eVar;
        k kVar;
        View view;
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        boolean z2 = false;
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            if (kVar2.d()) {
                kVar2.a();
            } else {
                c.a aVarE = kVar2.e(context);
                if (aVarE == null) {
                    kVar2.a();
                } else {
                    Animator animator = aVarE.b;
                    if (animator == null) {
                        arrayList.add(kVar2);
                    } else {
                        h.e eVarB = kVar2.b();
                        Fragment fragmentF = eVarB.f();
                        if (Boolean.TRUE.equals(map.get(eVarB))) {
                            if (FragmentManager.I0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                            }
                            kVar2.a();
                        } else {
                            boolean z3 = eVarB.e() == h.e.c.GONE;
                            if (z3) {
                                list2.remove(eVarB);
                            }
                            View view2 = fragmentF.I;
                            viewGroupM.startViewTransition(view2);
                            ViewGroup viewGroup = viewGroupM;
                            viewGroupM = viewGroup;
                            animator.addListener(new c(viewGroup, view2, z3, eVarB, kVar2));
                            animator.setTarget(view2);
                            animator.start();
                            if (FragmentManager.I0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + eVarB + " has started.");
                            }
                            kVar2.c().b(new d(animator, eVarB));
                            z2 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            k kVar3 = (k) obj;
            h.e eVarB2 = kVar3.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z) {
                if (FragmentManager.I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Transitions.");
                }
                kVar3.a();
            } else if (z2) {
                if (FragmentManager.I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Animators.");
                }
                kVar3.a();
            } else {
                View view3 = fragmentF2.I;
                Animation animation = (Animation) ru1.f(((c.a) ru1.f(kVar3.e(context))).a);
                if (eVarB2.e() != h.e.c.REMOVED) {
                    view3.startAnimation(animation);
                    kVar3.a();
                    eVar = eVarB2;
                    kVar = kVar3;
                    view = view3;
                } else {
                    viewGroupM.startViewTransition(view3);
                    c.b bVar = new c.b(animation, viewGroupM, view3);
                    eVar = eVarB2;
                    kVar = kVar3;
                    view = view3;
                    bVar.setAnimationListener(new e(eVar, viewGroupM, view, kVar));
                    view.startAnimation(bVar);
                    if (FragmentManager.I0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + eVar + " has started.");
                    }
                }
                kVar.c().b(new f(view, viewGroupM, kVar, eVar));
            }
        }
    }

    public final Map x(List list, List list2, boolean z, h.e eVar, h.e eVar2) {
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        View view;
        View view2;
        Object objK;
        Object objK2;
        String str3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object obj;
        Rect rect;
        h.e eVar3;
        View view3;
        Rect rect2;
        ArrayList arrayList5;
        fj fjVar;
        View view4;
        ArrayList arrayList6;
        int i2;
        View view5;
        boolean z2 = z;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        dl0 dl0Var = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.d()) {
                dl0 dl0VarE = mVar.e();
                if (dl0Var == null) {
                    dl0Var = dl0VarE;
                } else if (dl0VarE != null && dl0Var != dl0VarE) {
                    StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sb.append(mVar.b().f());
                    Object objH = mVar.h();
                    sb.append(" returned Transition ");
                    sb.append(objH);
                    sb.append(" which uses a different Transition  type than other Fragments.");
                    throw new IllegalArgumentException(sb.toString());
                }
            }
        }
        if (dl0Var == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
        } else {
            View view6 = new View(m().getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            fj fjVar2 = new fj();
            Iterator it3 = list.iterator();
            Object obj2 = null;
            View view7 = null;
            boolean z3 = false;
            while (true) {
                str = "FragmentManager";
                if (!it3.hasNext()) {
                    break;
                }
                m mVar3 = (m) it3.next();
                if (!mVar3.i() || eVar == null || eVar2 == null) {
                    view3 = view6;
                    rect2 = rect3;
                    arrayList5 = arrayList7;
                    fjVar = fjVar2;
                    view4 = view7;
                    arrayList6 = arrayList8;
                } else {
                    Object objU = dl0Var.u(dl0Var.f(mVar3.g()));
                    ArrayList arrayListN = eVar2.f().N();
                    ArrayList arrayListN2 = eVar.f().N();
                    ArrayList arrayListO = eVar.f().O();
                    int i3 = 0;
                    while (i3 < arrayListO.size()) {
                        int iIndexOf = arrayListN.indexOf(arrayListO.get(i3));
                        ArrayList arrayList9 = arrayListO;
                        if (iIndexOf != -1) {
                            arrayListN.set(iIndexOf, (String) arrayListN2.get(i3));
                        }
                        i3++;
                        arrayListO = arrayList9;
                    }
                    ArrayList arrayListO2 = eVar2.f().O();
                    if (z2) {
                        eVar.f().r();
                        eVar2.f().u();
                    } else {
                        eVar.f().u();
                        eVar2.f().r();
                    }
                    int i4 = 0;
                    for (int size = arrayListN.size(); i4 < size; size = size) {
                        fjVar2.put((String) arrayListN.get(i4), (String) arrayListO2.get(i4));
                        i4++;
                    }
                    if (FragmentManager.I0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        int i5 = 0;
                        for (int size2 = arrayListO2.size(); i5 < size2; size2 = size2) {
                            Object obj3 = arrayListO2.get(i5);
                            Log.v("FragmentManager", "Name: " + ((String) obj3));
                            i5++;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        int i6 = 0;
                        for (int size3 = arrayListN.size(); i6 < size3; size3 = size3) {
                            Object obj4 = arrayListN.get(i6);
                            Log.v("FragmentManager", "Name: " + ((String) obj4));
                            i6++;
                        }
                    }
                    fj fjVar3 = new fj();
                    u(fjVar3, eVar.f().I);
                    fjVar3.n(arrayListN);
                    fjVar2.n(fjVar3.keySet());
                    fj fjVar4 = new fj();
                    u(fjVar4, eVar2.f().I);
                    fjVar4.n(arrayListO2);
                    fjVar4.n(fjVar2.values());
                    bl0.c(fjVar2, fjVar4);
                    v(fjVar3, fjVar2.keySet());
                    v(fjVar4, fjVar2.values());
                    if (fjVar2.isEmpty()) {
                        arrayList7.clear();
                        arrayList8.clear();
                        view3 = view6;
                        rect2 = rect3;
                        arrayList5 = arrayList7;
                        fjVar = fjVar2;
                        arrayList6 = arrayList8;
                        obj2 = null;
                        z2 = z;
                        arrayList7 = arrayList5;
                        arrayList8 = arrayList6;
                        fjVar2 = fjVar;
                        rect3 = rect2;
                        view6 = view3;
                    } else {
                        fjVar = fjVar2;
                        bl0.a(eVar2.f(), eVar.f(), z2, fjVar3, true);
                        view4 = view7;
                        wm1.a(m(), new g(eVar2, eVar, z2, fjVar4));
                        arrayList7.addAll(fjVar3.values());
                        if (arrayListN.isEmpty()) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                            View view8 = (View) fjVar3.get((String) arrayListN.get(0));
                            dl0Var.p(objU, view8);
                            view4 = view8;
                        }
                        arrayList8.addAll(fjVar4.values());
                        if (!arrayListO2.isEmpty() && (view5 = (View) fjVar4.get((String) arrayListO2.get(i2))) != null) {
                            wm1.a(m(), new h(dl0Var, view5, rect3));
                            z3 = true;
                        }
                        dl0Var.s(objU, view6, arrayList7);
                        rect2 = rect3;
                        ArrayList arrayList10 = arrayList7;
                        view3 = view6;
                        dl0Var.n(objU, null, null, null, null, objU, arrayList8);
                        arrayList6 = arrayList8;
                        Boolean bool = Boolean.TRUE;
                        map.put(eVar, bool);
                        map.put(eVar2, bool);
                        arrayList5 = arrayList10;
                        obj2 = objU;
                    }
                }
                view7 = view4;
                z2 = z;
                arrayList7 = arrayList5;
                arrayList8 = arrayList6;
                fjVar2 = fjVar;
                rect3 = rect2;
                view6 = view3;
            }
            h.e eVar4 = eVar;
            h.e eVar5 = eVar2;
            View view9 = view6;
            ArrayList arrayList11 = arrayList7;
            fj fjVar5 = fjVar2;
            View view10 = view7;
            Rect rect4 = rect3;
            ArrayList arrayList12 = arrayList8;
            ArrayList arrayList13 = new ArrayList();
            Iterator it4 = list.iterator();
            Object obj5 = null;
            Object obj6 = null;
            while (it4.hasNext()) {
                m mVar4 = (m) it4.next();
                if (mVar4.d()) {
                    map.put(mVar4.b(), Boolean.FALSE);
                    mVar4.a();
                } else {
                    Object objF = dl0Var.f(mVar4.h());
                    h.e eVarB = mVar4.b();
                    boolean z4 = obj2 != null && (eVarB == eVar4 || eVarB == eVar5);
                    if (objF == null) {
                        if (!z4) {
                            map.put(eVarB, Boolean.FALSE);
                            mVar4.a();
                        }
                        view = view9;
                        arrayList4 = arrayList11;
                        arrayList2 = arrayList12;
                        rect = rect4;
                        view2 = view10;
                        str3 = str;
                        arrayList3 = arrayList13;
                    } else {
                        Rect rect5 = rect4;
                        ArrayList arrayList14 = new ArrayList();
                        ArrayList arrayList15 = arrayList13;
                        t(arrayList14, eVarB.f().I);
                        if (z4) {
                            if (eVarB == eVar4) {
                                arrayList14.removeAll(arrayList11);
                            } else {
                                arrayList14.removeAll(arrayList12);
                            }
                        }
                        if (arrayList14.isEmpty()) {
                            dl0Var.a(objF, view9);
                            view = view9;
                            arrayList2 = arrayList12;
                            objK2 = obj5;
                            objK = obj6;
                            eVar3 = eVarB;
                            view2 = view10;
                            str3 = str;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = objF;
                            rect = rect5;
                        } else {
                            dl0Var.b(objF, arrayList14);
                            arrayList2 = arrayList12;
                            view = view9;
                            view2 = view10;
                            objK = obj6;
                            objK2 = obj5;
                            str3 = str;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = objF;
                            rect = rect5;
                            dl0Var.n(obj, objF, arrayList14, null, null, null, null);
                            if (eVarB.e() == h.e.c.GONE) {
                                eVar3 = eVarB;
                                list2.remove(eVar3);
                                ArrayList arrayList16 = new ArrayList(arrayList14);
                                arrayList16.remove(eVar3.f().I);
                                dl0Var.m(obj, eVar3.f().I, arrayList16);
                                wm1.a(m(), new i(arrayList14));
                            } else {
                                eVar3 = eVarB;
                            }
                        }
                        if (eVar3.e() == h.e.c.VISIBLE) {
                            arrayList3.addAll(arrayList14);
                            if (z3) {
                                dl0Var.o(obj, rect);
                            }
                        } else {
                            dl0Var.p(obj, view2);
                        }
                        map.put(eVar3, Boolean.TRUE);
                        if (mVar4.j()) {
                            objK2 = dl0Var.k(objK2, obj, null);
                        } else {
                            objK = dl0Var.k(objK, obj, null);
                        }
                        obj5 = objK2;
                        obj6 = objK;
                    }
                    arrayList11 = arrayList4;
                    eVar4 = eVar;
                    eVar5 = eVar2;
                    rect4 = rect;
                    arrayList13 = arrayList3;
                    str = str3;
                    arrayList12 = arrayList2;
                    view10 = view2;
                    view9 = view;
                }
            }
            String str4 = str;
            ArrayList arrayList17 = arrayList11;
            ArrayList arrayList18 = arrayList12;
            ArrayList arrayList19 = arrayList13;
            Object objJ = dl0Var.j(obj5, obj6, obj2);
            if (objJ != null) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    m mVar5 = (m) it5.next();
                    if (!mVar5.d()) {
                        Object objH2 = mVar5.h();
                        h.e eVarB2 = mVar5.b();
                        boolean z5 = obj2 != null && (eVarB2 == eVar || eVarB2 == eVar2);
                        if (objH2 == null && !z5) {
                            str2 = str4;
                        } else if (j33.C(m())) {
                            str2 = str4;
                            dl0Var.q(mVar5.b().f(), objJ, mVar5.c(), new j(mVar5, eVarB2));
                        } else {
                            if (FragmentManager.I0(2)) {
                                str2 = str4;
                                Log.v(str2, "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + eVarB2);
                            } else {
                                str2 = str4;
                            }
                            mVar5.a();
                        }
                        str4 = str2;
                    }
                }
                String str5 = str4;
                if (j33.C(m())) {
                    bl0.d(arrayList19, 4);
                    ArrayList arrayListL = dl0Var.l(arrayList18);
                    if (FragmentManager.I0(2)) {
                        Log.v(str5, ">>>>> Beginning transition <<<<<");
                        Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size4 = arrayList17.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            Object obj7 = arrayList17.get(i7);
                            i7++;
                            View view11 = (View) obj7;
                            Log.v(str5, "View: " + view11 + " Name: " + j33.y(view11));
                        }
                        arrayList = arrayList17;
                        Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
                        int size5 = arrayList18.size();
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj8 = arrayList18.get(i8);
                            i8++;
                            View view12 = (View) obj8;
                            Log.v(str5, "View: " + view12 + " Name: " + j33.y(view12));
                        }
                    } else {
                        arrayList = arrayList17;
                    }
                    dl0Var.c(m(), objJ);
                    dl0Var.r(m(), arrayList, arrayList18, arrayListL, fjVar5);
                    bl0.d(arrayList19, 0);
                    dl0Var.t(obj2, arrayList, arrayList18);
                    return map;
                }
            }
        }
        return map;
    }

    public final void y(List list) {
        Fragment fragmentF = ((h.e) list.get(list.size() - 1)).f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.e eVar = (h.e) it.next();
            eVar.f().L.c = fragmentF.L.c;
            eVar.f().L.d = fragmentF.L.d;
            eVar.f().L.e = fragmentF.L.e;
            eVar.f().L.f = fragmentF.L.f;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements Animation.AnimationListener {
        public final /* synthetic */ h.e a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ View c;
        public final /* synthetic */ k d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.b.endViewTransition(eVar.c);
                e.this.d.a();
            }
        }

        public e(h.e eVar, ViewGroup viewGroup, View view, k kVar) {
            this.a = eVar;
            this.b = viewGroup;
            this.c = view;
            this.d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.b.post(new a());
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.a + " has reached onAnimationStart.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
