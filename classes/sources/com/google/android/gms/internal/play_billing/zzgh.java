package com.google.android.gms.internal.play_billing;

import defpackage.u44;
import defpackage.v44;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzgh {
    public static final zzgh d = new zzgh(true);
    public final zzii a = new zzid();
    public boolean b;
    public boolean c;

    public zzgh(boolean z) {
        g();
        g();
    }

    public static int a(zzjg zzjgVar, int i, Object obj) {
        int iY = zzfx.y(i << 3);
        if (zzjgVar == zzjg.l) {
            iY += iY;
        }
        return iY + b(zzjgVar, obj);
    }

    public static int b(zzjg zzjgVar, Object obj) throws zzjb {
        int iB;
        int iY;
        zzjg zzjgVar2 = zzjg.c;
        zzjh zzjhVar = zzjh.INT;
        switch (zzjgVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return zzfx.z(((Long) obj).longValue());
            case 3:
                return zzfx.z(((Long) obj).longValue());
            case 4:
                return zzfx.z(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                if (!(obj instanceof zzfp)) {
                    int i = zzjc.a;
                    iB = zziz.b((String) obj);
                    iY = zzfx.y(iB);
                    break;
                } else {
                    iB = ((zzfp) obj).f();
                    iY = zzfx.y(iB);
                    break;
                }
            case 9:
                return ((zzhr) obj).p();
            case 10:
                if (!(obj instanceof zzgz)) {
                    return zzfx.x((zzhr) obj);
                }
                iB = ((zzgz) obj).a();
                iY = zzfx.y(iB);
                break;
            case 11:
                if (!(obj instanceof zzfp)) {
                    iB = ((byte[]) obj).length;
                    iY = zzfx.y(iB);
                    break;
                } else {
                    iB = ((zzfp) obj).f();
                    iY = zzfx.y(iB);
                    break;
                }
            case 12:
                return zzfx.y(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzgr ? zzfx.z(((zzgr) obj).zza()) : zzfx.z(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzfx.y((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzfx.z((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                v44.a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iY + iB;
    }

    public static int c(zzgg zzggVar, Object obj) {
        zzjg zzjgVarL = zzggVar.l();
        int iZza = zzggVar.zza();
        if (!zzggVar.g()) {
            return a(zzjgVarL, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzggVar.h()) {
            int iA = 0;
            while (i < size) {
                iA += a(zzjgVarL, iZza, list.get(i));
                i++;
            }
            return iA;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iB = 0;
        while (i < size) {
            iB += b(zzjgVarL, list.get(i));
            i++;
        }
        return zzfx.y(iZza << 3) + iB + zzfx.y(iB);
    }

    public static zzgh e() {
        return d;
    }

    public static void i(zzfx zzfxVar, zzjg zzjgVar, int i, Object obj) {
        if (zzjgVar == zzjg.l) {
            zzfxVar.s(i, 3);
            ((zzhr) obj).d(zzfxVar);
            zzfxVar.s(i, 4);
            return;
        }
        zzfxVar.s(i, zzjgVar.zza());
        zzjh zzjhVar = zzjh.INT;
        switch (zzjgVar.ordinal()) {
            case 0:
                zzfxVar.k(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzfxVar.i(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzfxVar.w(((Long) obj).longValue());
                break;
            case 3:
                zzfxVar.w(((Long) obj).longValue());
                break;
            case 4:
                zzfxVar.m(((Integer) obj).intValue());
                break;
            case 5:
                zzfxVar.k(((Long) obj).longValue());
                break;
            case 6:
                zzfxVar.i(((Integer) obj).intValue());
                break;
            case 7:
                zzfxVar.c(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzfp)) {
                    zzfxVar.r((String) obj);
                    break;
                } else {
                    zzfxVar.g((zzfp) obj);
                    break;
                }
            case 9:
                ((zzhr) obj).d(zzfxVar);
                break;
            case 10:
                zzfxVar.n((zzhr) obj);
                break;
            case 11:
                if (!(obj instanceof zzfp)) {
                    byte[] bArr = (byte[]) obj;
                    zzfxVar.e(bArr, 0, bArr.length);
                    break;
                } else {
                    zzfxVar.g((zzfp) obj);
                    break;
                }
            case 12:
                zzfxVar.u(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzgr)) {
                    zzfxVar.m(((Integer) obj).intValue());
                    break;
                } else {
                    zzfxVar.m(((zzgr) obj).zza());
                    break;
                }
            case 14:
                zzfxVar.i(((Integer) obj).intValue());
                break;
            case 15:
                zzfxVar.k(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzfxVar.u((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzfxVar.w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static boolean k(Map.Entry entry) {
        zzgg zzggVar = (zzgg) entry.getKey();
        if (zzggVar.m() != zzjh.MESSAGE) {
            return true;
        }
        if (!zzggVar.g()) {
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
        if (obj instanceof zzhs) {
            return ((zzhs) obj).q();
        }
        if (obj instanceof zzgz) {
            return true;
        }
        kn.a("Wrong object type used with protocol message reflection.");
        return false;
    }

    public static final int m(Map.Entry entry) {
        int i;
        int iY;
        int iY2;
        zzgg zzggVar = (zzgg) entry.getKey();
        Object value = entry.getValue();
        if (zzggVar.m() != zzjh.MESSAGE || zzggVar.g() || zzggVar.h()) {
            return c(zzggVar, value);
        }
        if (value instanceof zzgz) {
            int iZza = ((zzgg) entry.getKey()).zza();
            int iY3 = zzfx.y(8);
            i = iY3 + iY3;
            iY = zzfx.y(16) + zzfx.y(iZza);
            int iY4 = zzfx.y(24);
            int iA = ((zzgz) value).a();
            iY2 = iY4 + zzfx.y(iA) + iA;
        } else {
            int iZza2 = ((zzgg) entry.getKey()).zza();
            int iY5 = zzfx.y(8);
            i = iY5 + iY5;
            iY = zzfx.y(16) + zzfx.y(iZza2);
            iY2 = zzfx.y(24) + zzfx.x((zzhr) value);
        }
        return i + iY + iY2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void n(zzgg zzggVar, Object obj) {
        boolean z;
        zzggVar.l();
        obj.getClass();
        zzjg zzjgVar = zzjg.c;
        zzjh zzjhVar = zzjh.INT;
        switch (r0.d()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzfp) || (obj instanceof byte[])) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzgr)) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzhr) || (obj instanceof zzgz)) {
                }
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
            default:
                u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzggVar.zza()), zzggVar.l().d(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzgh zzghVar = new zzgh();
        zzii zziiVar = this.a;
        int iD = zziiVar.d();
        for (int i = 0; i < iD; i++) {
            Map.Entry entryH = zziiVar.h(i);
            zzghVar.h(((zzie) entryH).d(), entryH.getValue());
        }
        for (Map.Entry entry : zziiVar.e()) {
            zzghVar.h((zzgg) entry.getKey(), entry.getValue());
        }
        zzghVar.c = this.c;
        return zzghVar;
    }

    public final int d() {
        zzii zziiVar = this.a;
        int iD = zziiVar.d();
        int iM = 0;
        for (int i = 0; i < iD; i++) {
            iM += m(zziiVar.h(i));
        }
        Iterator it = zziiVar.e().iterator();
        while (it.hasNext()) {
            iM += m((Map.Entry) it.next());
        }
        return iM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgh)) {
            return false;
        }
        zzii zziiVar = this.a;
        zzii zziiVar2 = ((zzgh) obj).a;
        if (zziiVar.size() != zziiVar2.size() || !zziiVar.keySet().equals(zziiVar2.keySet())) {
            return false;
        }
        for (Map.Entry entry : zziiVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = zziiVar2.get(key);
            if (!(value == obj2 ? true : (value == null || obj2 == null) ? false : value instanceof zzgz ? value.equals(obj2) : obj2 instanceof zzgz ? obj2.equals(value) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final Iterator f() {
        zzii zziiVar = this.a;
        return zziiVar.isEmpty() ? Collections.emptyIterator() : this.c ? new zzgx(zziiVar.entrySet().iterator()) : zziiVar.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        zzii zziiVar = this.a;
        int iD = zziiVar.d();
        for (int i = 0; i < iD; i++) {
            Object value = zziiVar.h(i).getValue();
            if (value instanceof zzgp) {
                ((zzgp) value).D();
            }
        }
        Iterator it = zziiVar.e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzgp) {
                ((zzgp) value2).D();
            }
        }
        zziiVar.a();
        this.b = true;
    }

    public final void h(zzgg zzggVar, Object obj) {
        if (!zzggVar.g()) {
            n(zzggVar, obj);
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
                n(zzggVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzgz) {
            this.c = true;
        }
        this.a.put(zzggVar, obj);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean j() {
        zzii zziiVar = this.a;
        int iD = zziiVar.d();
        for (int i = 0; i < iD; i++) {
            if (!k(zziiVar.h(i))) {
                return false;
            }
        }
        Iterator it = zziiVar.e().iterator();
        while (it.hasNext()) {
            if (!k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzgh() {
    }
}
