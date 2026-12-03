package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.d;
import defpackage.e91;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes.dex */
class ReflectiveGenericLifecycleObserver implements f {
    public final Object a;
    public final a.C0016a b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = a.c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.b.a(e91Var, aVar, this.a);
    }
}
