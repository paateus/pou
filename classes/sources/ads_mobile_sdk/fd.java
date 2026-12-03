package ads_mobile_sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fd {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();
    public final WeakHashMap i = new WeakHashMap();
    public boolean j;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        Boolean bool;
        String str;
        q9 q9Var = q9.c;
        if (q9Var != null) {
            for (p9 p9Var : Collections.unmodifiableCollection(q9Var.b)) {
                View view = (View) p9Var.c.get();
                if (p9Var.e && !p9Var.f) {
                    String str2 = p9Var.g;
                    if (view != null) {
                        boolean zC = defpackage.eu3.c(view);
                        if (zC) {
                            this.h.add(str2);
                        }
                        if (view.isAttachedToWindow()) {
                            boolean zHasWindowFocus = view.hasWindowFocus();
                            WeakHashMap weakHashMap = this.i;
                            if (zHasWindowFocus) {
                                weakHashMap.remove(view);
                                bool = Boolean.FALSE;
                            } else {
                                boolean zContainsKey = weakHashMap.containsKey(view);
                                WeakHashMap weakHashMap2 = this.i;
                                if (zContainsKey) {
                                    bool = (Boolean) weakHashMap2.get(view);
                                } else {
                                    bool = Boolean.FALSE;
                                    weakHashMap2.put(view, bool);
                                }
                            }
                            if (!bool.booleanValue() || zC) {
                                HashSet hashSet = new HashSet();
                                View view2 = view;
                                while (true) {
                                    if (view2 == null) {
                                        this.d.addAll(hashSet);
                                        str = null;
                                        break;
                                    }
                                    String strA = defpackage.eu3.a(view2);
                                    if (strA != null) {
                                        str = strA;
                                        break;
                                    } else {
                                        hashSet.add(view2);
                                        Object parent = view2.getParent();
                                        view2 = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.e.add(str2);
                            this.a.put(view, str2);
                            ArrayList arrayList = p9Var.b.a;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                sx0 sx0Var = (sx0) obj;
                                View view3 = (View) sx0Var.a.get();
                                if (view3 != null) {
                                    ed edVar = (ed) this.b.get(view3);
                                    if (edVar != null) {
                                        edVar.b.add(p9Var.g);
                                    } else {
                                        this.b.put(view3, new ed(sx0Var, p9Var.g));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f.add(str2);
                            this.c.put(str2, view);
                            this.g.put(str2, str);
                        }
                    } else {
                        this.f.add(str2);
                        this.g.put(str2, "noAdView");
                    }
                }
            }
        }
    }
}
