package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import defpackage.c3;
import defpackage.d3;
import defpackage.e91;
import defpackage.v2;
import defpackage.x2;
import defpackage.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ActivityResultRegistry {
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient Map e = new HashMap();
    public final Map f = new HashMap();
    public final Bundle g = new Bundle();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends c3 {
        public final /* synthetic */ String a;
        public final /* synthetic */ y2 b;

        public a(String str, y2 y2Var) {
            this.a = str;
            this.b = y2Var;
        }

        @Override // defpackage.c3
        public void b(Object obj, v2 v2Var) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.b.get(this.a);
            if (num == null) {
                d3.a("Attempting to launch an unregistered ActivityResultLauncher with contract ", this.b, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            ActivityResultRegistry.this.d.add(this.a);
            try {
                ActivityResultRegistry.this.f(num.intValue(), this.b, obj, v2Var);
            } catch (Exception e) {
                ActivityResultRegistry.this.d.remove(this.a);
                throw e;
            }
        }

        @Override // defpackage.c3
        public void c() {
            ActivityResultRegistry.this.l(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends c3 {
        public final /* synthetic */ String a;
        public final /* synthetic */ y2 b;

        public b(String str, y2 y2Var) {
            this.a = str;
            this.b = y2Var;
        }

        @Override // defpackage.c3
        public void b(Object obj, v2 v2Var) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.b.get(this.a);
            if (num == null) {
                d3.a("Attempting to launch an unregistered ActivityResultLauncher with contract ", this.b, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                return;
            }
            ActivityResultRegistry.this.d.add(this.a);
            try {
                ActivityResultRegistry.this.f(num.intValue(), this.b, obj, v2Var);
            } catch (Exception e) {
                ActivityResultRegistry.this.d.remove(this.a);
                throw e;
            }
        }

        @Override // defpackage.c3
        public void c() {
            ActivityResultRegistry.this.l(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public final x2 a;
        public final y2 b;

        public c(x2 x2Var, y2 y2Var) {
            this.a = x2Var;
            this.b = y2Var;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public final androidx.lifecycle.d a;
        public final ArrayList b = new ArrayList();

        public d(androidx.lifecycle.d dVar) {
            this.a = dVar;
        }

        public void a(f fVar) {
            this.a.a(fVar);
            this.b.add(fVar);
        }

        public void b() {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.a.d((f) obj);
            }
            this.b.clear();
        }
    }

    public final void a(int i, String str) {
        this.a.put(Integer.valueOf(i), str);
        this.b.put(str, Integer.valueOf(i));
    }

    public final boolean b(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        d(str, i2, intent, (c) this.e.get(str));
        return true;
    }

    public final boolean c(int i, Object obj) {
        x2 x2Var;
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.e.get(str);
        if (cVar == null || (x2Var = cVar.a) == null) {
            this.g.remove(str);
            this.f.put(str, obj);
            return true;
        }
        if (!this.d.remove(str)) {
            return true;
        }
        x2Var.onActivityResult(obj);
        return true;
    }

    public final void d(String str, int i, Intent intent, c cVar) {
        if (cVar == null || cVar.a == null || !this.d.contains(str)) {
            this.f.remove(str);
            this.g.putParcelable(str, new ActivityResult(i, intent));
        } else {
            cVar.a.onActivityResult(cVar.b.c(i, intent));
            this.d.remove(str);
        }
    }

    public final int e() {
        int iG = d02.a.g(2147418112);
        while (true) {
            int i = iG + 65536;
            if (!this.a.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iG = d02.a.g(2147418112);
        }
    }

    public abstract void f(int i, y2 y2Var, Object obj, v2 v2Var);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.b.containsKey(str)) {
                Integer num = (Integer) this.b.remove(str);
                if (!this.g.containsKey(str)) {
                    this.a.remove(num);
                }
            }
            a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.g.clone());
    }

    public final c3 i(String str, y2 y2Var, x2 x2Var) {
        k(str);
        this.e.put(str, new c(x2Var, y2Var));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            x2Var.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.g.getParcelable(str);
        if (activityResult != null) {
            this.g.remove(str);
            x2Var.onActivityResult(y2Var.c(activityResult.b(), activityResult.a()));
        }
        return new b(str, y2Var);
    }

    public final c3 j(final String str, e91 e91Var, final y2 y2Var, final x2 x2Var) {
        androidx.lifecycle.d lifecycle = e91Var.getLifecycle();
        if (lifecycle.b().e(d.b.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(e91Var);
            d.b bVarB = lifecycle.b();
            sb.append(" is attempting to register while current state is ");
            sb.append(bVarB);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        k(str);
        d dVar = (d) this.c.get(str);
        if (dVar == null) {
            dVar = new d(lifecycle);
        }
        dVar.a(new f() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.f
            public void onStateChanged(e91 e91Var2, d.a aVar) {
                if (!d.a.ON_START.equals(aVar)) {
                    if (d.a.ON_STOP.equals(aVar)) {
                        ActivityResultRegistry.this.e.remove(str);
                        return;
                    } else {
                        if (d.a.ON_DESTROY.equals(aVar)) {
                            ActivityResultRegistry.this.l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.e.put(str, new c(x2Var, y2Var));
                if (ActivityResultRegistry.this.f.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f.get(str);
                    ActivityResultRegistry.this.f.remove(str);
                    x2Var.onActivityResult(obj);
                }
                ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.g.getParcelable(str);
                if (activityResult != null) {
                    ActivityResultRegistry.this.g.remove(str);
                    x2Var.onActivityResult(y2Var.c(activityResult.b(), activityResult.a()));
                }
            }
        });
        this.c.put(str, dVar);
        return new a(str, y2Var);
    }

    public final void k(String str) {
        if (((Integer) this.b.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final void l(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.g.getParcelable(str));
            this.g.remove(str);
        }
        d dVar = (d) this.c.get(str);
        if (dVar != null) {
            dVar.b();
            this.c.remove(str);
        }
    }
}
