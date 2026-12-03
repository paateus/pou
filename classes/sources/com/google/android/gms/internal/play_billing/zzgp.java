package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgl;
import com.google.android.gms.internal.play_billing.zzgp;
import defpackage.en3;
import defpackage.nb4;
import defpackage.wh4;
import defpackage.zr3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzgp<MessageType extends zzgp<MessageType, BuilderType>, BuilderType extends zzgl<MessageType, BuilderType>> extends zzfa<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzir zzc = zzir.c();

    public static zzgu A() {
        return zzhz.e();
    }

    public static Object B(Method method, Object obj, Object... objArr) {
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

    public static Object C(zzhr zzhrVar, String str, Object[] objArr) {
        return new zzia(zzhrVar, str, objArr);
    }

    public static void g(Class cls, zzgp zzgpVar) {
        zzgpVar.f();
        zzb.put(cls, zzgpVar);
    }

    public static zzgp l(zzgp zzgpVar, byte[] bArr, int i, int i2, zzgc zzgcVar) throws zzhb {
        if (i2 == 0) {
            return zzgpVar;
        }
        zzgp zzgpVarX = zzgpVar.x();
        try {
            zzib zzibVarB = zzhy.a().b(zzgpVarX.getClass());
            zzibVarB.i(zzgpVarX, bArr, 0, i2, new zzfd(zzgcVar));
            zzibVarB.d(zzgpVarX);
            return zzgpVarX;
        } catch (zzhb e) {
            throw e;
        } catch (zzip e2) {
            throw e2.a();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzhb) {
                throw ((zzhb) e3.getCause());
            }
            throw new zzhb(e3);
        } catch (IndexOutOfBoundsException unused) {
            wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    public static final boolean m(zzgp zzgpVar, boolean z) {
        byte bByteValue = ((Byte) zzgpVar.n(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zF = zzhy.a().b(zzgpVar.getClass()).f(zzgpVar);
        if (z) {
            zzgpVar.n(2, true != zF ? null : zzgpVar, null);
        }
        return zF;
    }

    public static zzgp v(Class cls) throws ClassNotFoundException {
        Map map = zzb;
        zzgp zzgpVar = (zzgp) map.get(cls);
        if (zzgpVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgpVar = (zzgp) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzgpVar != null) {
            return zzgpVar;
        }
        zzgp zzgpVar2 = (zzgp) ((zzgp) zzix.e(cls)).n(6, null, null);
        if (zzgpVar2 != null) {
            map.put(cls, zzgpVar2);
            return zzgpVar2;
        }
        zr3.a();
        return null;
    }

    public static zzgp y(zzgp zzgpVar, byte[] bArr) throws zzhb {
        int length = bArr.length;
        zzgc zzgcVar = zzgc.b;
        int i = zzfc.a;
        zzgp zzgpVarL = l(zzgpVar, bArr, 0, length, zzgc.b);
        if (zzgpVarL == null || m(zzgpVarL, true)) {
            return zzgpVarL;
        }
        throw new zzip(zzgpVarL).a();
    }

    public static zzgt z() {
        return zzgq.f();
    }

    public final void D() {
        zzhy.a().b(getClass()).d(this);
        f();
    }

    @Override // com.google.android.gms.internal.play_billing.zzfa
    public final int b(zzib zzibVar) {
        if (j()) {
            int iB = zzibVar.b(this);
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
        int iB2 = zzibVar.b(this);
        if (iB2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iB2;
            return iB2;
        }
        nb4.a("serialized size must be non-negative, was ", iB2);
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final /* synthetic */ zzhq c() {
        return (zzgl) n(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final void d(zzfx zzfxVar) {
        zzhy.a().b(getClass()).e(this, zzfy.M(zzfxVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhy.a().b(getClass()).h(this, (zzgp) obj);
    }

    public final void f() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void h(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (j()) {
            return s();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iS = s();
        this.zza = iS;
        return iS;
    }

    public final boolean j() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int k(zzib zzibVar) {
        return zzhy.a().b(getClass()).b(this);
    }

    public abstract Object n(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final int p() {
        if (j()) {
            int iK = k(null);
            if (iK >= 0) {
                return iK;
            }
            nb4.a("serialized size must be non-negative, was ", iK);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iK2 = k(null);
        if (iK2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iK2;
            return iK2;
        }
        nb4.a("serialized size must be non-negative, was ", iK2);
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final boolean q() {
        return m(this, true);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final /* synthetic */ zzhr r() {
        return (zzgp) n(6, null, null);
    }

    public final int s() {
        return zzhy.a().b(getClass()).a(this);
    }

    public final zzgl t() {
        return (zzgl) n(5, null, null);
    }

    public final String toString() {
        return zzht.a(this, super.toString());
    }

    public final zzgl u() {
        zzgl zzglVar = (zzgl) n(5, null, null);
        zzglVar.i(this);
        return zzglVar;
    }

    public final zzgp x() {
        return (zzgp) n(4, null, null);
    }
}
