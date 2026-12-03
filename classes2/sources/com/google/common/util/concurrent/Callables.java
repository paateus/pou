package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Callables;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class Callables {
    private Callables() {
    }

    public static /* synthetic */ void a(Supplier supplier, Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zE = e((String) supplier.get(), threadCurrentThread);
        try {
            runnable.run();
        } finally {
            if (zE) {
                e(name, threadCurrentThread);
            }
        }
    }

    public static /* synthetic */ Object b(Supplier supplier, Callable callable) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zE = e((String) supplier.get(), threadCurrentThread);
        try {
            return callable.call();
        } finally {
            if (zE) {
                e(name, threadCurrentThread);
            }
        }
    }

    public static Runnable c(final Runnable runnable, final Supplier supplier) {
        Preconditions.r(supplier);
        Preconditions.r(runnable);
        return new Runnable() { // from class: kp
            @Override // java.lang.Runnable
            public final void run() {
                Callables.a(supplier, runnable);
            }
        };
    }

    public static Callable d(final Callable callable, final Supplier supplier) {
        Preconditions.r(supplier);
        Preconditions.r(callable);
        return new Callable() { // from class: jp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Callables.b(supplier, callable);
            }
        };
    }

    public static boolean e(String str, Thread thread) {
        try {
            thread.setName(str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
