package com.google.android.gms.internal.consent_sdk;

import defpackage.u44;
import defpackage.v44;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzqf {
    public static final zzqf d = new zzqf(true);
    public final zzsi a = new zzsd();
    public boolean b;
    public boolean c;

    public zzqf(boolean z) {
        g();
        g();
    }

    public static int a(zzsz zzszVar, int i, Object obj) {
        int iD = zzpv.d(i << 3);
        if (zzszVar == zzsz.l) {
            iD += iD;
        }
        return iD + b(zzszVar, obj);
    }

    public static int b(zzsz zzszVar, Object obj) {
        int iF;
        int iD;
        zzsz zzszVar2 = zzsz.c;
        zzta zztaVar = zzta.INT;
        switch (zzszVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = zzpv.b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = zzpv.b;
                return 4;
            case 2:
                return zzpv.e(((Long) obj).longValue());
            case 3:
                return zzpv.e(((Long) obj).longValue());
            case 4:
                return zzpv.e(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = zzpv.b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = zzpv.b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = zzpv.b;
                return 1;
            case 8:
                if (!(obj instanceof zzpm)) {
                    return zzpv.c((String) obj);
                }
                Logger logger6 = zzpv.b;
                iF = ((zzpm) obj).f();
                iD = zzpv.d(iF);
                break;
            case 9:
                return ((zzrq) obj).p();
            case 10:
                if (!(obj instanceof zzqz)) {
                    return zzpv.b((zzrq) obj);
                }
                iF = ((zzqz) obj).a();
                iD = zzpv.d(iF);
                break;
            case 11:
                if (!(obj instanceof zzpm)) {
                    Logger logger7 = zzpv.b;
                    iF = ((byte[]) obj).length;
                    iD = zzpv.d(iF);
                    break;
                } else {
                    Logger logger8 = zzpv.b;
                    iF = ((zzpm) obj).f();
                    iD = zzpv.d(iF);
                    break;
                }
            case 12:
                return zzpv.d(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzqo ? zzpv.e(((zzqo) obj).zza()) : zzpv.e(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = zzpv.b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = zzpv.b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzpv.d((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzpv.e((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                v44.a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iD + iF;
    }

    public static int c(zzqe zzqeVar, Object obj) {
        zzsz zzszVarL = zzqeVar.l();
        int iZza = zzqeVar.zza();
        if (!zzqeVar.g()) {
            return a(zzszVarL, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzqeVar.h()) {
            int iA = 0;
            while (i < size) {
                iA += a(zzszVarL, iZza, list.get(i));
                i++;
            }
            return iA;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iB = 0;
        while (i < size) {
            iB += b(zzszVarL, list.get(i));
            i++;
        }
        return zzpv.d(iZza << 3) + iB + zzpv.d(iB);
    }

    public static zzqf e() {
        return d;
    }

    public static void i(zzpv zzpvVar, zzsz zzszVar, int i, Object obj) {
        if (zzszVar == zzsz.l) {
            zzpvVar.z(i, 3);
            ((zzrq) obj).a(zzpvVar);
            zzpvVar.z(i, 4);
            return;
        }
        zzpvVar.z(i, zzszVar.zza());
        zzta zztaVar = zzta.INT;
        switch (zzszVar.ordinal()) {
            case 0:
                zzpvVar.r(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzpvVar.p(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzpvVar.D(((Long) obj).longValue());
                break;
            case 3:
                zzpvVar.D(((Long) obj).longValue());
                break;
            case 4:
                zzpvVar.t(((Integer) obj).intValue());
                break;
            case 5:
                zzpvVar.r(((Long) obj).longValue());
                break;
            case 6:
                zzpvVar.p(((Integer) obj).intValue());
                break;
            case 7:
                zzpvVar.i(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzpm)) {
                    zzpvVar.y((String) obj);
                    break;
                } else {
                    zzpvVar.n((zzpm) obj);
                    break;
                }
            case 9:
                ((zzrq) obj).a(zzpvVar);
                break;
            case 10:
                zzpvVar.u((zzrq) obj);
                break;
            case 11:
                if (!(obj instanceof zzpm)) {
                    byte[] bArr = (byte[]) obj;
                    zzpvVar.k(bArr, 0, bArr.length);
                    break;
                } else {
                    zzpvVar.n((zzpm) obj);
                    break;
                }
            case 12:
                zzpvVar.B(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzqo)) {
                    zzpvVar.t(((Integer) obj).intValue());
                    break;
                } else {
                    zzpvVar.t(((zzqo) obj).zza());
                    break;
                }
            case 14:
                zzpvVar.p(((Integer) obj).intValue());
                break;
            case 15:
                zzpvVar.r(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzpvVar.B((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzpvVar.D((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static boolean k(Map.Entry entry) {
        zzqe zzqeVar = (zzqe) entry.getKey();
        if (zzqeVar.m() != zzta.MESSAGE) {
            return true;
        }
        if (!zzqeVar.g()) {
            return l(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!l(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(Object obj) {
        if (obj instanceof zzrr) {
            return ((zzrr) obj).q();
        }
        if (obj instanceof zzqz) {
            return true;
        }
        kn.a("Wrong object type used with protocol message reflection.");
        return false;
    }

    public static final int m(Map.Entry entry) {
        int i;
        int iD;
        int iD2;
        zzqe zzqeVar = (zzqe) entry.getKey();
        Object value = entry.getValue();
        if (zzqeVar.m() != zzta.MESSAGE || zzqeVar.g() || zzqeVar.h()) {
            return c(zzqeVar, value);
        }
        if (value instanceof zzqz) {
            int iZza = ((zzqe) entry.getKey()).zza();
            int iD3 = zzpv.d(8);
            i = iD3 + iD3;
            iD = zzpv.d(16) + zzpv.d(iZza);
            int iD4 = zzpv.d(24);
            int iA = ((zzqz) value).a();
            iD2 = iD4 + zzpv.d(iA) + iA;
        } else {
            int iZza2 = ((zzqe) entry.getKey()).zza();
            int iD5 = zzpv.d(8);
            i = iD5 + iD5;
            iD = zzpv.d(16) + zzpv.d(iZza2);
            iD2 = zzpv.d(24) + zzpv.b((zzrq) value);
        }
        return i + iD + iD2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void n(zzqe zzqeVar, Object obj) {
        boolean z;
        zzqeVar.l();
        Charset charset = zzqs.a;
        obj.getClass();
        zzsz zzszVar = zzsz.c;
        zzta zztaVar = zzta.INT;
        switch (r0.d()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzpm) || (obj instanceof byte[])) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzqo)) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzrq) || (obj instanceof zzqz)) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
            default:
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzqeVar.zza()), zzqeVar.l().d(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzqf zzqfVar = new zzqf();
        zzsi zzsiVar = this.a;
        int iD = zzsiVar.d();
        for (int i = 0; i < iD; i++) {
            Map.Entry entryH = zzsiVar.h(i);
            zzqfVar.h((zzqe) ((zzse) entryH).d(), entryH.getValue());
        }
        for (Map.Entry entry : zzsiVar.e()) {
            zzqfVar.h((zzqe) entry.getKey(), entry.getValue());
        }
        zzqfVar.c = this.c;
        return zzqfVar;
    }

    public final int d() {
        zzsi zzsiVar = this.a;
        int iD = zzsiVar.d();
        int iM = 0;
        for (int i = 0; i < iD; i++) {
            iM += m(zzsiVar.h(i));
        }
        Iterator it = zzsiVar.e().iterator();
        while (it.hasNext()) {
            iM += m((Map.Entry) it.next());
        }
        return iM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzqf) {
            return this.a.equals(((zzqf) obj).a);
        }
        return false;
    }

    public final Iterator f() {
        zzsi zzsiVar = this.a;
        return zzsiVar.isEmpty() ? Collections.emptyIterator() : this.c ? new zzqx(zzsiVar.entrySet().iterator()) : zzsiVar.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        zzsi zzsiVar = this.a;
        int iD = zzsiVar.d();
        for (int i = 0; i < iD; i++) {
            Object value = zzsiVar.h(i).getValue();
            if (value instanceof zzqm) {
                ((zzqm) value).w();
            }
        }
        Iterator it = zzsiVar.e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzqm) {
                ((zzqm) value2).w();
            }
        }
        zzsiVar.a();
        this.b = true;
    }

    public final void h(zzqe zzqeVar, Object obj) {
        if (!zzqeVar.g()) {
            n(zzqeVar, obj);
        } else {
            if (!(obj instanceof List)) {
                kn.a("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                n(zzqeVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzqz) {
            this.c = true;
        }
        this.a.put(zzqeVar, obj);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean j() {
        zzsi zzsiVar = this.a;
        int iD = zzsiVar.d();
        for (int i = 0; i < iD; i++) {
            if (!k(zzsiVar.h(i))) {
                return false;
            }
        }
        Iterator it = zzsiVar.e().iterator();
        while (it.hasNext()) {
            if (!k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzqf() {
    }
}
