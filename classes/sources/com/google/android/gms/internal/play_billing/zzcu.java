package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzcu<V> extends zzcv<V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zza {
        public static final zza c;
        public static final zza d;
        public final boolean a;
        public final Throwable b;

        static {
            if (zzcv.f) {
                d = null;
                c = null;
            } else {
                d = new zza(false, null);
                c = new zza(true, null);
            }
        }

        public zza(boolean z, Throwable th) {
            this.a = z;
            this.b = th;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzb<V> implements Runnable {
        public final zzcu a;
        public final zzdk b;

        public zzb(zzcu zzcuVar, zzdk zzdkVar) {
            this.a = zzcuVar;
            this.b = zzdkVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.a != this) {
                return;
            }
            if (zzcv.i(this.a, this, zzcu.r(this.b))) {
                zzcu.u(this.a, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzc {
        public static final zzc b = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.play_billing.zzcu.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        public final Throwable a;

        public zzc(Throwable th) {
            th.getClass();
            this.a = th;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    interface zze<V> extends zzdk<V> {
    }

    public static Object k(Object obj) throws ExecutionException {
        if (obj instanceof zza) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((zza) obj).b);
            throw cancellationException;
        }
        if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).a);
        }
        if (obj == zzcv.d) {
            return null;
        }
        return obj;
    }

    public static boolean o(Object obj) {
        return !(obj instanceof zzb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object r(zzdk zzdkVar) {
        Throwable thA;
        if (zzdkVar instanceof zze) {
            Object zzaVar = ((zzcu) zzdkVar).a;
            if (zzaVar instanceof zza) {
                zza zzaVar2 = (zza) zzaVar;
                if (zzaVar2.a) {
                    Throwable th = zzaVar2.b;
                    zzaVar = th != null ? new zza(false, th) : zza.d;
                }
            }
            Objects.requireNonNull(zzaVar);
            return zzaVar;
        }
        if ((zzdkVar instanceof zzdq) && (thA = ((zzdq) zzdkVar).a()) != null) {
            return new zzc(thA);
        }
        boolean zIsCancelled = zzdkVar.isCancelled();
        if ((!zzcv.f) && zIsCancelled) {
            zza zzaVar3 = zza.d;
            Objects.requireNonNull(zzaVar3);
            return zzaVar3;
        }
        try {
            Object objS = s(zzdkVar);
            return zIsCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zzdkVar)))) : objS == null ? zzcv.d : objS;
        } catch (Error | Exception e) {
            return new zzc(e);
        } catch (CancellationException e2) {
            return !zIsCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(zzdkVar)), e2)) : new zza(false, e2);
        } catch (ExecutionException e3) {
            return zIsCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zzdkVar)), e3)) : new zzc(e3.getCause());
        }
    }

    public static Object s(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void u(zzcu zzcuVar, boolean z) {
        zzd zzdVar;
        zzd zzdVar2 = null;
        while (true) {
            zzcuVar.g();
            zzcuVar.n();
            zzd zzdVar3 = zzdVar2;
            zzd zzdVarC = zzcuVar.c(zzd.d);
            zzd zzdVar4 = zzdVar3;
            while (zzdVarC != null) {
                zzd zzdVar5 = zzdVarC.c;
                zzdVarC.c = zzdVar4;
                zzdVar4 = zzdVarC;
                zzdVarC = zzdVar5;
            }
            while (zzdVar4 != null) {
                Runnable runnable = zzdVar4.a;
                zzdVar = zzdVar4.c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzbVar = (zzb) runnable2;
                    zzcuVar = zzbVar.a;
                    if (zzcuVar.a != zzbVar || !zzcv.i(zzcuVar, zzbVar, r(zzbVar.b))) {
                    }
                } else {
                    Executor executor = zzdVar4.b;
                    Objects.requireNonNull(executor);
                    v(runnable2, executor);
                }
                zzdVar4 = zzdVar;
            }
            return;
            zzdVar2 = zzdVar;
        }
    }

    public static void v(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zzcv.e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void N0(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zzbl.c(executor, "Executor was null.");
        if (!isDone() && (zzdVar = this.b) != zzd.d) {
            zzd zzdVar2 = new zzd(runnable, executor);
            do {
                zzdVar2.c = zzdVar;
                if (h(zzdVar, zzdVar2)) {
                    return;
                } else {
                    zzdVar = this.b;
                }
            } while (zzdVar != zzd.d);
        }
        v(runnable, executor);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdq
    public final Throwable a() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof zzc) {
            return ((zzc) obj).a;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0053, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean cancel(boolean z) {
        zza zzaVar;
        Object obj = this.a;
        if (!(obj instanceof zzb) && !(obj == null)) {
            return false;
        }
        if (zzcv.f) {
            zzaVar = new zza(z, new CancellationException("Future.cancel() was called."));
        } else {
            zzaVar = z ? zza.c : zza.d;
            Objects.requireNonNull(zzaVar);
        }
        boolean z2 = false;
        while (true) {
            if (zzcv.i(this, obj, zzaVar)) {
                u(this, z);
                if (!(obj instanceof zzb)) {
                    break;
                }
                zzdk zzdkVar = ((zzb) obj).b;
                if (!(zzdkVar instanceof zze)) {
                    zzdkVar.cancel(z);
                    break;
                }
                this = (zzcu) zzdkVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof zzb)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (o(obj)) {
                    return z2;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return d();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & o(obj);
    }

    public String l() {
        throw null;
    }

    public final boolean p(Throwable th) {
        if (!zzcv.i(this, null, new zzc(th))) {
            return false;
        }
        u(this, false);
        return true;
    }

    public final boolean q(zzdk zzdkVar) {
        zzc zzcVar;
        Object obj = this.a;
        if (obj == null) {
            if (zzdkVar.isDone()) {
                if (!zzcv.i(this, null, r(zzdkVar))) {
                    return false;
                }
                u(this, false);
                return true;
            }
            zzb zzbVar = new zzb(this, zzdkVar);
            if (zzcv.i(this, null, zzbVar)) {
                try {
                    zzdkVar.N0(zzbVar, zzda.INSTANCE);
                } catch (Throwable th) {
                    try {
                        zzcVar = new zzc(th);
                    } catch (Error | Exception unused) {
                        zzcVar = zzc.b;
                    }
                    zzcv.i(this, zzbVar, zzcVar);
                }
                return true;
            }
            obj = this.a;
        }
        if (obj instanceof zza) {
            zzdkVar.cancel(((zza) obj).a);
        }
        return false;
    }

    public final void t(StringBuilder sb) {
        try {
            Object objS = s(this);
            sb.append("SUCCESS, result=[");
            if (objS == null) {
                sb.append("null");
            } else if (objS == this) {
                sb.append("this future");
            } else {
                sb.append(objS.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objS)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof zza) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            t(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof zzb) {
                sb.append(", setFuture=[");
                zzdk zzdkVar = ((zzb) obj).b;
                try {
                    if (zzdkVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(zzdkVar);
                    }
                } catch (Throwable th) {
                    zzdl.a(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = zzbo.a(l());
                } catch (Throwable th2) {
                    zzdl.a(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                t(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return e(j, timeUnit);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    final class zzd {
        public static final zzd d = new zzd();
        public final Runnable a;
        public final Executor b;
        public zzd c;

        public zzd() {
            this.a = null;
            this.b = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.a = runnable;
            this.b = executor;
        }
    }

    public void n() {
    }
}
