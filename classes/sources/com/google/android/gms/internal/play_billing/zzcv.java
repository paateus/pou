package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.play_billing.zzcu;
import com.google.android.gms.internal.play_billing.zzcv;
import defpackage.en3;
import defpackage.m;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzcv<V> extends zzdq implements zzdk<V> {
    public static final Object d = new Object();
    public static final zzdj e = new zzdj(zzcu.class);
    public static final boolean f;
    public static final zza g;
    public volatile Object a;
    public volatile zzcu.zzd b;
    public volatile zze c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    abstract class zza {
        public /* synthetic */ zza(zzcz zzczVar) {
        }

        public abstract zzcu.zzd a(zzcv zzcvVar, zzcu.zzd zzdVar);

        public abstract zze b(zzcv zzcvVar, zze zzeVar);

        public abstract void c(zze zzeVar, zze zzeVar2);

        public abstract void d(zze zzeVar, Thread thread);

        public abstract boolean e(zzcv zzcvVar, zzcu.zzd zzdVar, zzcu.zzd zzdVar2);

        public abstract boolean f(zzcv zzcvVar, Object obj, Object obj2);

        public abstract boolean g(zzcv zzcvVar, zze zzeVar, zze zzeVar2);
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zzcz zzczVar = null;
        if (property == null || property.contains("Android")) {
            try {
                zzcVar = new zzd(zzczVar);
            } catch (Error | Exception e2) {
                try {
                    zzcVar = new zzb(zzczVar);
                    th = null;
                    th2 = e2;
                } catch (Error | Exception e3) {
                    th = e3;
                    th2 = e2;
                    zzcVar = new zzc(zzczVar);
                }
            }
        } else {
            try {
                zzcVar = new zzb(zzczVar);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(zzczVar);
            }
        }
        th = null;
        th2 = null;
        g = zzcVar;
        if (th != null) {
            zzdj zzdjVar = e;
            Logger loggerA = zzdjVar.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzdjVar.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public static /* synthetic */ void f(zze zzeVar, Thread thread) {
        g.d(zzeVar, thread);
    }

    public static boolean i(zzcv zzcvVar, Object obj, Object obj2) {
        return g.f(zzcvVar, obj, obj2);
    }

    public final void b(zze zzeVar) {
        zzeVar.a = null;
        while (true) {
            zze zzeVar2 = this.c;
            if (zzeVar2 != zze.c) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.b;
                    if (zzeVar2.a != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.b = zzeVar4;
                        if (zzeVar3.a == null) {
                            break;
                        }
                    } else if (!g.g(this, zzeVar2, zzeVar4)) {
                        break;
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public final zzcu.zzd c(zzcu.zzd zzdVar) {
        return g.a(this, zzdVar);
    }

    public final Object d() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.a;
        if ((obj2 != null) && zzcu.o(obj2)) {
            return zzcu.k(obj2);
        }
        zze zzeVar = this.c;
        if (zzeVar != zze.c) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = g;
                zzaVar.c(zzeVar2, zzeVar);
                if (zzaVar.g(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            b(zzeVar2);
                            throw new InterruptedException();
                        }
                        obj = this.a;
                    } while (!((obj != null) & zzcu.o(obj)));
                    return zzcu.k(obj);
                }
                zzeVar = this.c;
            } while (zzeVar != zze.c);
        }
        Object obj3 = this.a;
        Objects.requireNonNull(obj3);
        return zzcu.k(obj3);
    }

    public final Object e(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        boolean z = true;
        if ((obj != null) && zzcu.o(obj)) {
            return zzcu.k(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.c;
            if (zzeVar != zze.c) {
                zze zzeVar2 = new zze();
                do {
                    zza zzaVar = g;
                    zzaVar.c(zzeVar2, zzeVar);
                    if (zzaVar.g(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                b(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && zzcu.o(obj2)) {
                                return zzcu.k(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        b(zzeVar2);
                    } else {
                        zzeVar = this.c;
                    }
                } while (zzeVar != zze.c);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return zzcu.k(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.a;
            if ((obj4 != null) && zzcu.o(obj4)) {
                return zzcu.k(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        m.a(strConcat, string);
        return null;
    }

    public final void g() {
        for (zze zzeVarB = g.b(this, zze.c); zzeVarB != null; zzeVarB = zzeVarB.b) {
            Thread thread = zzeVarB.a;
            if (thread != null) {
                zzeVarB.a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final boolean h(zzcu.zzd zzdVar, zzcu.zzd zzdVar2) {
        return g.e(this, zzdVar, zzdVar2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzb extends zza {
        public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "a");
        public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "b");
        public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, zze.class, "c");
        public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, zzcu.zzd.class, "b");
        public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, Object.class, "a");

        public /* synthetic */ zzb(zzcz zzczVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zzcu.zzd a(zzcv zzcvVar, zzcu.zzd zzdVar) {
            return (zzcu.zzd) d.getAndSet(zzcvVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zze b(zzcv zzcvVar, zze zzeVar) {
            return (zze) c.getAndSet(zzcvVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void c(zze zzeVar, zze zzeVar2) {
            b.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void d(zze zzeVar, Thread thread) {
            a.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean e(zzcv zzcvVar, zzcu.zzd zzdVar, zzcu.zzd zzdVar2) {
            return zzcw.a(d, zzcvVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean f(zzcv zzcvVar, Object obj, Object obj2) {
            return zzcw.a(e, zzcvVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean g(zzcv zzcvVar, zze zzeVar, zze zzeVar2) {
            return zzcw.a(c, zzcvVar, zzeVar, zzeVar2);
        }

        private zzb() {
            throw null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzc extends zza {
        public /* synthetic */ zzc(zzcz zzczVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zzcu.zzd a(zzcv zzcvVar, zzcu.zzd zzdVar) {
            zzcu.zzd zzdVar2;
            synchronized (zzcvVar) {
                try {
                    zzdVar2 = zzcvVar.b;
                    if (zzdVar2 != zzdVar) {
                        zzcvVar.b = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zze b(zzcv zzcvVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzcvVar) {
                try {
                    zzeVar2 = zzcvVar.c;
                    if (zzeVar2 != zzeVar) {
                        zzcvVar.c = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void c(zze zzeVar, zze zzeVar2) {
            zzeVar.b = zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void d(zze zzeVar, Thread thread) {
            zzeVar.a = thread;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean e(zzcv zzcvVar, zzcu.zzd zzdVar, zzcu.zzd zzdVar2) {
            synchronized (zzcvVar) {
                try {
                    if (zzcvVar.b != zzdVar) {
                        return false;
                    }
                    zzcvVar.b = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean f(zzcv zzcvVar, Object obj, Object obj2) {
            synchronized (zzcvVar) {
                try {
                    if (zzcvVar.a != obj) {
                        return false;
                    }
                    zzcvVar.a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean g(zzcv zzcvVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzcvVar) {
                try {
                    if (zzcvVar.c != zzeVar) {
                        return false;
                    }
                    zzcvVar.c = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private zzc() {
            throw null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzd extends zza {
        public static final Unsafe a;
        public static final long b;
        public static final long c;
        public static final long d;
        public static final long e;
        public static final long f;

        static {
            Unsafe unsafeH;
            try {
                try {
                    unsafeH = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    try {
                        unsafeH = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.zzcy
                            @Override // java.security.PrivilegedExceptionAction
                            public final Object run() {
                                return zzcv.zzd.h();
                            }
                        });
                    } catch (Exception unused2) {
                        unsafeH = h();
                        Unsafe unsafe = unsafeH;
                    }
                }
                try {
                    c = unsafeH.objectFieldOffset(zzcv.class.getDeclaredField("c"));
                    b = unsafeH.objectFieldOffset(zzcv.class.getDeclaredField("b"));
                    d = unsafeH.objectFieldOffset(zzcv.class.getDeclaredField("a"));
                    e = unsafeH.objectFieldOffset(zze.class.getDeclaredField("a"));
                    f = unsafeH.objectFieldOffset(zze.class.getDeclaredField("b"));
                    a = unsafeH;
                } catch (NoSuchFieldException e2) {
                    cx0.a(e2);
                }
            } catch (Exception e3) {
                en3.a("Could not initialize intrinsics", e3);
            }
        }

        public /* synthetic */ zzd(zzcz zzczVar) {
            super(null);
        }

        public static /* synthetic */ Unsafe h() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zzcu.zzd a(zzcv zzcvVar, zzcu.zzd zzdVar) {
            zzcu.zzd zzdVar2;
            do {
                zzdVar2 = zzcvVar.b;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!e(zzcvVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final zze b(zzcv zzcvVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzcvVar.c;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!g(zzcvVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void c(zze zzeVar, zze zzeVar2) {
            a.putObject(zzeVar, f, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final void d(zze zzeVar, Thread thread) {
            a.putObject(zzeVar, e, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean e(zzcv zzcvVar, zzcu.zzd zzdVar, zzcu.zzd zzdVar2) {
            return zzcx.a(a, zzcvVar, b, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean f(zzcv zzcvVar, Object obj, Object obj2) {
            return zzcx.a(a, zzcvVar, d, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        public final boolean g(zzcv zzcvVar, zze zzeVar, zze zzeVar2) {
            return zzcx.a(a, zzcvVar, c, zzeVar, zzeVar2);
        }

        private zzd() {
            throw null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zze {
        public static final zze c = new zze(false);
        public volatile Thread a;
        public volatile zze b;

        public zze() {
            zzcv.f(this, Thread.currentThread());
        }

        public zze(boolean z) {
        }
    }
}
