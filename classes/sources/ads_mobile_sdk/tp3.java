package ads_mobile_sdk;

import android.view.View;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.c34;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tp3 extends lt2 implements bn0 {
    public final /* synthetic */ vp3 a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp3(vp3 vp3Var, Map map, View view, r10 r10Var) {
        super(2, r10Var);
        this.a = vp3Var;
        this.b = map;
        this.c = view;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new tp3(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008e A[Catch: RuntimeException -> 0x0031, LOOP:1: B:27:0x0088->B:29:0x008e, LOOP_END, TryCatch #1 {RuntimeException -> 0x0031, blocks: (B:26:0x0077, B:27:0x0088, B:29:0x008e, B:30:0x009c, B:32:0x00a6), top: B:55:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6 A[Catch: RuntimeException -> 0x0031, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0031, blocks: (B:26:0x0077, B:27:0x0088, B:29:0x008e, B:30:0x009c, B:32:0x00a6), top: B:55:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        View view;
        Class<?> cls;
        Iterator<JsonElement> it;
        int size;
        int i;
        xz0.f();
        n32.b(obj);
        vp3 vp3Var = this.a;
        Map map = this.b;
        if (vp3Var.k.m0.isEmpty()) {
            z = true;
        } else {
            Set<String> setJ = vp3Var.k.m0.J();
            setJ.getClass();
            if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                loop0: for (String str : setJ) {
                    ds1 ds1Var = ds1.a;
                    JsonObject jsonObject = vp3Var.k.m0;
                    str.getClass();
                    JsonArray jsonArrayE = ds1.e(jsonObject, str);
                    if (jsonArrayE != null) {
                        z = false;
                        if (!str.equals("3010")) {
                            WeakReference weakReference = (WeakReference) map.get(str);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                cls = view.getClass();
                                k32 k32Var = vp3Var.l;
                                ArrayList arrayList = new ArrayList(uv.w(jsonArrayE, 10));
                                it = jsonArrayE.iterator();
                                while (it.hasNext()) {
                                }
                                k32Var.getClass();
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                }
                                break loop0;
                                break loop0;
                            }
                            break;
                        }
                        View viewA = vp3Var.i.a();
                        if (viewA == null) {
                            break;
                        }
                        cls = viewA.getClass();
                        try {
                            k32 k32Var2 = vp3Var.l;
                            ArrayList arrayList2 = new ArrayList(uv.w(jsonArrayE, 10));
                            it = jsonArrayE.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(it.next().r());
                            }
                            k32Var2.getClass();
                            size = arrayList2.size();
                            i = 0;
                            while (i < size) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                if (Class.forName((String) obj2, false, k32Var2.a.getClassLoader()).isAssignableFrom(cls)) {
                                    break;
                                }
                            }
                            break loop0;
                        } catch (RuntimeException unused) {
                            continue;
                        }
                    }
                }
                z = true;
            }
        }
        vp3Var.m = z;
        View view2 = this.c;
        if (view2 != null) {
            vp3 vp3Var2 = this.a;
            Map map2 = this.b;
            c34 c34Var = vp3Var2.i;
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : map2.entrySet()) {
                String str2 = (String) entry.getKey();
                View view3 = (View) ((WeakReference) entry.getValue()).get();
                defpackage.lo1 lo1VarA = view3 != null ? xx2.a(str2, view3) : null;
                if (lo1VarA != null) {
                    arrayList3.add(lo1VarA);
                }
            }
            c34Var.a(view2, dc1.t(arrayList3), dc1.i());
        }
        return j03.a;
    }
}
