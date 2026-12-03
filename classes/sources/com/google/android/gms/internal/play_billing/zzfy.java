package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzfy implements zzji {
    public final zzfx a;

    public zzfy(zzfx zzfxVar) {
        this.a = zzfxVar;
        zzfxVar.a = this;
    }

    public static zzfy M(zzfx zzfxVar) {
        Object obj = zzfxVar.a;
        return obj != null ? (zzfy) obj : new zzfy(zzfxVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzhj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.k(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzhj zzhjVar = (zzhj) list;
        if (!z) {
            while (i2 < zzhjVar.size()) {
                this.a.j(i, zzhjVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhjVar.size(); i6++) {
            zzhjVar.e(i6);
            i5 += 8;
        }
        zzfxVar2.u(i5);
        while (i2 < zzhjVar.size()) {
            zzfxVar2.k(zzhjVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void B(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzhj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.v(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += zzfx.z(((Long) list.get(i3)).longValue());
            }
            zzfxVar.u(iZ);
            while (i2 < list.size()) {
                zzfxVar.w(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzhj zzhjVar = (zzhj) list;
        if (!z) {
            while (i2 < zzhjVar.size()) {
                this.a.v(i, zzhjVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < zzhjVar.size(); i4++) {
            iZ2 += zzfx.z(zzhjVar.e(i4));
        }
        zzfxVar2.u(iZ2);
        while (i2 < zzhjVar.size()) {
            zzfxVar2.w(zzhjVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void C(int i, long j) {
        zzfx zzfxVar = this.a;
        zzfxVar.v(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void D(int i, List list) {
        int i2 = 0;
        if (!(list instanceof zzhd)) {
            while (i2 < list.size()) {
                this.a.q(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzhd zzhdVar = (zzhd) list;
        while (i2 < list.size()) {
            Object objZza = zzhdVar.zza();
            boolean z = objZza instanceof String;
            zzfx zzfxVar = this.a;
            if (z) {
                zzfxVar.q(i, (String) objZza);
            } else {
                zzfxVar.f(i, (zzfp) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void E(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void F(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.h(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.i(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzgj zzgjVar = (zzgj) list;
        if (!z) {
            while (i2 < zzgjVar.size()) {
                this.a.h(i, Float.floatToRawIntBits(zzgjVar.e(i2)));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgjVar.size(); i6++) {
            zzgjVar.e(i6);
            i5 += 4;
        }
        zzfxVar2.u(i5);
        while (i2 < zzgjVar.size()) {
            zzfxVar2.i(Float.floatToRawIntBits(zzgjVar.e(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void G(int i, zzhk zzhkVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            zzfxVar.u(zzhl.b(zzhkVar, entry.getKey(), entry.getValue()));
            zzhl.e(zzfxVar, zzhkVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void H(int i, long j) {
        this.a.j(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void I(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzfx zzfxVar = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzfxVar.t(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzfx zzfxVar2 = this.a;
            zzfxVar2.s(i, 2);
            int iY = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iY += zzfx.y((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzfxVar2.u(iY);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzfxVar2.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                zzfx zzfxVar3 = this.a;
                int iE = zzgqVar.e(i2);
                zzfxVar3.t(i, (iE >> 31) ^ (iE + iE));
                i2++;
            }
            return;
        }
        zzfx zzfxVar4 = this.a;
        zzfxVar4.s(i, 2);
        int iY2 = 0;
        for (int i4 = 0; i4 < zzgqVar.size(); i4++) {
            int iE2 = zzgqVar.e(i4);
            iY2 += zzfx.y((iE2 >> 31) ^ (iE2 + iE2));
        }
        zzfxVar4.u(iY2);
        while (i2 < zzgqVar.size()) {
            int iE3 = zzgqVar.e(i2);
            zzfxVar4.u((iE3 >> 31) ^ (iE3 + iE3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void J(int i, Object obj, zzib zzibVar) {
        zzfx zzfxVar = this.a;
        zzfa zzfaVar = (zzfa) obj;
        zzfxVar.s(i, 2);
        zzfxVar.u(zzfaVar.b(zzibVar));
        zzibVar.e(zzfaVar, this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void K(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzhj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.v(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += zzfx.z(((Long) list.get(i3)).longValue());
            }
            zzfxVar.u(iZ);
            while (i2 < list.size()) {
                zzfxVar.w(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzhj zzhjVar = (zzhj) list;
        if (!z) {
            while (i2 < zzhjVar.size()) {
                this.a.v(i, zzhjVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < zzhjVar.size(); i4++) {
            iZ2 += zzfx.z(zzhjVar.e(i4));
        }
        zzfxVar2.u(iZ2);
        while (i2 < zzhjVar.size()) {
            zzfxVar2.w(zzhjVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void L(int i, int i2) {
        zzfx zzfxVar = this.a;
        zzfxVar.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void a(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.f(i, (zzfp) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void b(int i, boolean z) {
        this.a.d(i, z);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void c(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzff)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.d(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.c(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzff zzffVar = (zzff) list;
        if (!z) {
            while (i2 < zzffVar.size()) {
                this.a.d(i, zzffVar.f(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzffVar.size(); i6++) {
            zzffVar.f(i6);
            i5++;
        }
        zzfxVar2.u(i5);
        while (i2 < zzffVar.size()) {
            zzfxVar2.c(zzffVar.f(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void d(int i, double d) {
        this.a.j(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void e(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.t(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int iY = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iY += zzfx.y(((Integer) list.get(i3)).intValue());
            }
            zzfxVar.u(iY);
            while (i2 < list.size()) {
                zzfxVar.u(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                this.a.t(i, zzgqVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int iY2 = 0;
        for (int i4 = 0; i4 < zzgqVar.size(); i4++) {
            iY2 += zzfx.y(zzgqVar.e(i4));
        }
        zzfxVar2.u(iY2);
        while (i2 < zzgqVar.size()) {
            zzfxVar2.u(zzgqVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void f(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfz)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.k(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        if (!z) {
            while (i2 < zzfzVar.size()) {
                this.a.j(i, Double.doubleToRawLongBits(zzfzVar.e(i2)));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfzVar.size(); i6++) {
            zzfzVar.e(i6);
            i5 += 8;
        }
        zzfxVar2.u(i5);
        while (i2 < zzfzVar.size()) {
            zzfxVar2.k(Double.doubleToRawLongBits(zzfzVar.e(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void g(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                this.a.h(i, zzgqVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgqVar.size(); i6++) {
            zzgqVar.e(i6);
            i5 += 4;
        }
        zzfxVar2.u(i5);
        while (i2 < zzgqVar.size()) {
            zzfxVar2.i(zzgqVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void h(int i, Object obj, zzib zzibVar) {
        zzfx zzfxVar = this.a;
        zzfxVar.s(i, 3);
        zzibVar.e((zzfa) obj, this);
        zzfxVar.s(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void i(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzhj)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzfx zzfxVar = this.a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzfxVar.v(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzfx zzfxVar2 = this.a;
            zzfxVar2.s(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZ += zzfx.z((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzfxVar2.u(iZ);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzfxVar2.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzhj zzhjVar = (zzhj) list;
        if (!z) {
            while (i2 < zzhjVar.size()) {
                zzfx zzfxVar3 = this.a;
                long jE = zzhjVar.e(i2);
                zzfxVar3.v(i, (jE >> 63) ^ (jE + jE));
                i2++;
            }
            return;
        }
        zzfx zzfxVar4 = this.a;
        zzfxVar4.s(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < zzhjVar.size(); i4++) {
            long jE2 = zzhjVar.e(i4);
            iZ2 += zzfx.z((jE2 >> 63) ^ (jE2 + jE2));
        }
        zzfxVar4.u(iZ2);
        while (i2 < zzhjVar.size()) {
            long jE3 = zzhjVar.e(i2);
            zzfxVar4.w((jE3 >> 63) ^ (jE3 + jE3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void j(int i, int i2) {
        this.a.h(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void k(int i, long j) {
        this.a.j(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void l(int i, long j) {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void m(int i, int i2) {
        this.a.h(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void n(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                this.a.h(i, zzgqVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgqVar.size(); i6++) {
            zzgqVar.e(i6);
            i5 += 4;
        }
        zzfxVar2.u(i5);
        while (i2 < zzgqVar.size()) {
            zzfxVar2.i(zzgqVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void o(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += zzfx.z(((Integer) list.get(i3)).intValue());
            }
            zzfxVar.u(iZ);
            while (i2 < list.size()) {
                zzfxVar.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                this.a.l(i, zzgqVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < zzgqVar.size(); i4++) {
            iZ2 += zzfx.z(zzgqVar.e(i4));
        }
        zzfxVar2.u(iZ2);
        while (i2 < zzgqVar.size()) {
            zzfxVar2.m(zzgqVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void p(int i) {
        this.a.s(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void q(int i, int i2) {
        this.a.l(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void r(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzgq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += zzfx.z(((Integer) list.get(i3)).intValue());
            }
            zzfxVar.u(iZ);
            while (i2 < list.size()) {
                zzfxVar.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgq zzgqVar = (zzgq) list;
        if (!z) {
            while (i2 < zzgqVar.size()) {
                this.a.l(i, zzgqVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < zzgqVar.size(); i4++) {
            iZ2 += zzfx.z(zzgqVar.e(i4));
        }
        zzfxVar2.u(iZ2);
        while (i2 < zzgqVar.size()) {
            zzfxVar2.m(zzgqVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void s(int i, String str) {
        this.a.q(i, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void t(int i, int i2) {
        this.a.l(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void u(int i, long j) {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void v(int i, zzfp zzfpVar) {
        this.a.f(i, zzfpVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void w(int i, Object obj) {
        boolean z = obj instanceof zzfp;
        zzfx zzfxVar = this.a;
        if (z) {
            zzfxVar.p(i, (zzfp) obj);
        } else {
            zzfxVar.o(i, (zzhr) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void x(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzhj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfx zzfxVar = this.a;
            zzfxVar.s(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzfxVar.u(i3);
            while (i2 < list.size()) {
                zzfxVar.k(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzhj zzhjVar = (zzhj) list;
        if (!z) {
            while (i2 < zzhjVar.size()) {
                this.a.j(i, zzhjVar.e(i2));
                i2++;
            }
            return;
        }
        zzfx zzfxVar2 = this.a;
        zzfxVar2.s(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhjVar.size(); i6++) {
            zzhjVar.e(i6);
            i5 += 8;
        }
        zzfxVar2.u(i5);
        while (i2 < zzhjVar.size()) {
            zzfxVar2.k(zzhjVar.e(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void y(int i, float f) {
        this.a.h(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzji
    public final void z(int i) {
        this.a.s(i, 3);
    }
}
