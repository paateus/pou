package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ListenerHolders {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    public static ListenerHolder a(Object obj, Looper looper, String str) {
        Preconditions.j(obj, "Listener must not be null");
        Preconditions.j(looper, "Looper must not be null");
        Preconditions.j(str, "Listener type must not be null");
        return new ListenerHolder(looper, obj, str);
    }

    public static ListenerHolder.ListenerKey b(Object obj, String str) {
        Preconditions.j(obj, "Listener must not be null");
        Preconditions.j(str, "Listener type must not be null");
        Preconditions.g(str, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey(obj, str);
    }

    public final void c() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).a();
        }
        this.a.clear();
    }
}
