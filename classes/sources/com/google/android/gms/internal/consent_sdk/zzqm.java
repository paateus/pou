package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzqj;
import com.google.android.gms.internal.consent_sdk.zzqm;
import defpackage.en3;
import defpackage.nb4;
import defpackage.zr3;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzqm<MessageType extends zzqm<MessageType, BuilderType>, BuilderType extends zzqj<MessageType, BuilderType>> extends zzpa<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzsq zzc = zzsq.c();

    public static final boolean j(zzqm zzqmVar, boolean z) {
        byte bByteValue = ((Byte) zzqmVar.i(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = zzrx.a().b(zzqmVar.getClass()).g(zzqmVar);
        if (z) {
            zzqmVar.i(2, true != zG ? null : zzqmVar, null);
        }
        return zG;
    }

    public static zzqm m(Class cls) throws ClassNotFoundException {
        Map map = zzb;
        zzqm zzqmVar = (zzqm) map.get(cls);
        if (zzqmVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzqmVar = (zzqm) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzqmVar != null) {
            return zzqmVar;
        }
        zzqm zzqmVar2 = (zzqm) ((zzqm) zzsw.j(cls)).i(6, null, null);
        if (zzqmVar2 != null) {
            map.put(cls, zzqmVar2);
            return zzqmVar2;
        }
        zr3.a();
        return null;
    }

    public static zzqq s() {
        return zzqn.e();
    }

    public static zzqr t() {
        return zzry.d();
    }

    public static Object u(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            en3.a("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            en3.a("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object v(zzrq zzrqVar, String str, Object[] objArr) {
        return new zzrz(zzrqVar, str, objArr);
    }

    public static void y(Class cls, zzqm zzqmVar) {
        zzqmVar.x();
        zzb.put(cls, zzqmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final void a(zzpv zzpvVar) {
        zzrx.a().b(getClass()).f(this, zzpw.K(zzpvVar));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final /* synthetic */ zzrp c() {
        return (zzqj) i(5, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpa
    public final int d(zzsa zzsaVar) {
        if (g()) {
            int iB = zzsaVar.b(this);
            if (iB >= 0) {
                return iB;
            }
            nb4.a("serialized size must be non-negative, was ", iB);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iB2 = zzsaVar.b(this);
        if (iB2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iB2;
            return iB2;
        }
        nb4.a("serialized size must be non-negative, was ", iB2);
        return 0;
    }

    public final void e(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzrx.a().b(getClass()).c(this, (zzqm) obj);
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int h(zzsa zzsaVar) {
        return zzrx.a().b(getClass()).b(this);
    }

    public final int hashCode() {
        if (g()) {
            return k();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iK = k();
        this.zza = iK;
        return iK;
    }

    public abstract Object i(int i, Object obj, Object obj2);

    public final int k() {
        return zzrx.a().b(getClass()).a(this);
    }

    public final zzqj l() {
        return (zzqj) i(5, null, null);
    }

    public final zzqm n() {
        return (zzqm) i(4, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final int p() {
        if (g()) {
            int iH = h(null);
            if (iH >= 0) {
                return iH;
            }
            nb4.a("serialized size must be non-negative, was ", iH);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iH2 = h(null);
        if (iH2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iH2;
            return iH2;
        }
        nb4.a("serialized size must be non-negative, was ", iH2);
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final boolean q() {
        return j(this, true);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final /* synthetic */ zzrq r() {
        return (zzqm) i(6, null, null);
    }

    public final String toString() {
        return zzrs.a(this, super.toString());
    }

    public final void w() {
        zzrx.a().b(getClass()).d(this);
        x();
    }

    public final void x() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
