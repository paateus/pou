package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ListenerHolder<L> {
    public final Executor a;
    public volatile Object b;
    public volatile ListenerKey c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ListenerKey<L> {
        public final Object a;
        public final String b;

        public ListenerKey(Object obj, String str) {
            this.a = obj;
            this.b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerKey)) {
                return false;
            }
            ListenerKey listenerKey = (ListenerKey) obj;
            return this.a == listenerKey.a && this.b.equals(listenerKey.b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 31) + this.b.hashCode();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Notifier<L> {
        void a(Object obj);

        void b();
    }

    public ListenerHolder(Looper looper, Object obj, String str) {
        this.a = new HandlerExecutor(looper);
        this.b = Preconditions.j(obj, "Listener must not be null");
        this.c = new ListenerKey(obj, Preconditions.f(str));
    }

    public void a() {
        this.b = null;
        this.c = null;
    }

    public ListenerKey b() {
        return this.c;
    }

    public void c(final Notifier notifier) {
        Preconditions.j(notifier, "Notifier must not be null");
        this.a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(notifier);
            }
        });
    }

    public final void d(Notifier notifier) {
        Object obj = this.b;
        if (obj == null) {
            notifier.b();
            return;
        }
        try {
            notifier.a(obj);
        } catch (RuntimeException e) {
            notifier.b();
            throw e;
        }
    }
}
