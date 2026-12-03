package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzpw implements zztb {
    public final zzpv a;

    public zzpw(zzpv zzpvVar) {
        Charset charset = zzqs.a;
        this.a = zzpvVar;
        zzpvVar.a = this;
    }

    public static zzpw K(zzpv zzpvVar) {
        Object obj = zzpvVar.a;
        return obj != null ? (zzpw) obj : new zzpw(zzpvVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.q(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i2 < zzreVar.size()) {
                this.a.q(i, zzreVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzreVar.size(); i6++) {
            zzreVar.d(i6);
            i5 += 8;
        }
        zzpvVar2.B(i5);
        while (i2 < zzreVar.size()) {
            zzpvVar2.r(zzreVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void B(int i, Object obj, zzsa zzsaVar) {
        zzpv zzpvVar = this.a;
        zzpvVar.z(i, 3);
        zzsaVar.f((zzpa) obj, this);
        zzpvVar.z(i, 4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void C(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void D(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzpv zzpvVar = this.a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzpvVar.C(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzpv zzpvVar2 = this.a;
            zzpvVar2.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iE += zzpv.e((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzpvVar2.B(iE);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzpvVar2.D((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i2 < zzreVar.size()) {
                zzpv zzpvVar3 = this.a;
                long jD = zzreVar.d(i2);
                zzpvVar3.C(i, (jD >> 63) ^ (jD + jD));
                i2++;
            }
            return;
        }
        zzpv zzpvVar4 = this.a;
        zzpvVar4.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < zzreVar.size(); i4++) {
            long jD2 = zzreVar.d(i4);
            iE2 += zzpv.e((jD2 >> 63) ^ (jD2 + jD2));
        }
        zzpvVar4.B(iE2);
        while (i2 < zzreVar.size()) {
            long jD3 = zzreVar.d(i2);
            zzpvVar4.D((jD3 >> 63) ^ (jD3 + jD3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void E(int i, long j) {
        this.a.q(i, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void F(int i, long j) {
        this.a.C(i, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void G(int i, int i2) {
        zzpv zzpvVar = this.a;
        zzpvVar.A(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void H(int i, zzri zzriVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            zzpvVar.B(zzrj.b(zzriVar, entry.getKey(), entry.getValue()));
            Object key = entry.getKey();
            Object value = entry.getValue();
            zzqf.i(zzpvVar, zzriVar.a, 1, key);
            zzqf.i(zzpvVar, zzriVar.b, 2, value);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void I(int i, Object obj, zzsa zzsaVar) {
        zzpv zzpvVar = this.a;
        zzpa zzpaVar = (zzpa) obj;
        zzpvVar.z(i, 2);
        zzpvVar.B(zzpaVar.d(zzsaVar));
        zzsaVar.f(zzpaVar, this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void J(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.o(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.p(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzqh zzqhVar = (zzqh) list;
        if (!z) {
            while (i2 < zzqhVar.size()) {
                this.a.o(i, Float.floatToRawIntBits(zzqhVar.d(i2)));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzqhVar.size(); i6++) {
            zzqhVar.d(i6);
            i5 += 4;
        }
        zzpvVar2.B(i5);
        while (i2 < zzqhVar.size()) {
            zzpvVar2.p(Float.floatToRawIntBits(zzqhVar.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void a(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.m(i, (zzpm) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void b(int i, boolean z) {
        this.a.j(i, z);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void c(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzpd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.i(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzpd zzpdVar = (zzpd) list;
        if (!z) {
            while (i2 < zzpdVar.size()) {
                this.a.j(i, zzpdVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzpdVar.size(); i6++) {
            zzpdVar.d(i6);
            i5++;
        }
        zzpvVar2.B(i5);
        while (i2 < zzpdVar.size()) {
            zzpvVar2.i(zzpdVar.d(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void d(int i, double d) {
        this.a.q(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void e(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.C(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += zzpv.e(((Long) list.get(i3)).longValue());
            }
            zzpvVar.B(iE);
            while (i2 < list.size()) {
                zzpvVar.D(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i2 < zzreVar.size()) {
                this.a.C(i, zzreVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < zzreVar.size(); i4++) {
            iE2 += zzpv.e(zzreVar.d(i4));
        }
        zzpvVar2.B(iE2);
        while (i2 < zzreVar.size()) {
            zzpvVar2.D(zzreVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void f(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzpx)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.q(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.r(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzpx zzpxVar = (zzpx) list;
        if (!z) {
            while (i2 < zzpxVar.size()) {
                this.a.q(i, Double.doubleToRawLongBits(zzpxVar.d(i2)));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzpxVar.size(); i6++) {
            zzpxVar.d(i6);
            i5 += 8;
        }
        zzpvVar2.B(i5);
        while (i2 < zzpxVar.size()) {
            zzpvVar2.r(Double.doubleToRawLongBits(zzpxVar.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void g(int i, int i2) {
        this.a.A(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void h(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += zzpv.e(((Integer) list.get(i3)).intValue());
            }
            zzpvVar.B(iE);
            while (i2 < list.size()) {
                zzpvVar.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                this.a.s(i, zzqnVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < zzqnVar.size(); i4++) {
            iE2 += zzpv.e(zzqnVar.d(i4));
        }
        zzpvVar2.B(iE2);
        while (i2 < zzqnVar.size()) {
            zzpvVar2.t(zzqnVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void i(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void j(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += zzpv.e(((Integer) list.get(i3)).intValue());
            }
            zzpvVar.B(iE);
            while (i2 < list.size()) {
                zzpvVar.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                this.a.s(i, zzqnVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < zzqnVar.size(); i4++) {
            iE2 += zzpv.e(zzqnVar.d(i4));
        }
        zzpvVar2.B(iE2);
        while (i2 < zzqnVar.size()) {
            zzpvVar2.t(zzqnVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void k(int i, long j) {
        this.a.C(i, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void l(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.p(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                this.a.o(i, zzqnVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzqnVar.size(); i6++) {
            zzqnVar.d(i6);
            i5 += 4;
        }
        zzpvVar2.B(i5);
        while (i2 < zzqnVar.size()) {
            zzpvVar2.p(zzqnVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void m(int i, String str) {
        this.a.x(i, str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void n(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.C(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += zzpv.e(((Long) list.get(i3)).longValue());
            }
            zzpvVar.B(iE);
            while (i2 < list.size()) {
                zzpvVar.D(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i2 < zzreVar.size()) {
                this.a.C(i, zzreVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < zzreVar.size(); i4++) {
            iE2 += zzpv.e(zzreVar.d(i4));
        }
        zzpvVar2.B(iE2);
        while (i2 < zzreVar.size()) {
            zzpvVar2.D(zzreVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void o(int i, int i2) {
        this.a.s(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void p(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.A(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += zzpv.d(((Integer) list.get(i3)).intValue());
            }
            zzpvVar.B(iD);
            while (i2 < list.size()) {
                zzpvVar.B(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                this.a.A(i, zzqnVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < zzqnVar.size(); i4++) {
            iD2 += zzpv.d(zzqnVar.d(i4));
        }
        zzpvVar2.B(iD2);
        while (i2 < zzqnVar.size()) {
            zzpvVar2.B(zzqnVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void q(int i, int i2) {
        this.a.s(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void r(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.q(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i2 < zzreVar.size()) {
                this.a.q(i, zzreVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzreVar.size(); i6++) {
            zzreVar.d(i6);
            i5 += 8;
        }
        zzpvVar2.B(i5);
        while (i2 < zzreVar.size()) {
            zzpvVar2.r(zzreVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void s(int i, long j) {
        this.a.q(i, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void t(int i, zzpm zzpmVar) {
        this.a.m(i, zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void u(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzpv zzpvVar = this.a;
            zzpvVar.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzpvVar.B(i3);
            while (i2 < list.size()) {
                zzpvVar.p(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                this.a.o(i, zzqnVar.d(i2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar2 = this.a;
        zzpvVar2.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzqnVar.size(); i6++) {
            zzqnVar.d(i6);
            i5 += 4;
        }
        zzpvVar2.B(i5);
        while (i2 < zzqnVar.size()) {
            zzpvVar2.p(zzqnVar.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void v(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzpv zzpvVar = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzpvVar.A(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzpv zzpvVar2 = this.a;
            zzpvVar2.z(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iD += zzpv.d((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzpvVar2.B(iD);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzpvVar2.B((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i2 < zzqnVar.size()) {
                zzpv zzpvVar3 = this.a;
                int iD2 = zzqnVar.d(i2);
                zzpvVar3.A(i, (iD2 >> 31) ^ (iD2 + iD2));
                i2++;
            }
            return;
        }
        zzpv zzpvVar4 = this.a;
        zzpvVar4.z(i, 2);
        int iD3 = 0;
        for (int i4 = 0; i4 < zzqnVar.size(); i4++) {
            int iD4 = zzqnVar.d(i4);
            iD3 += zzpv.d((iD4 >> 31) ^ (iD4 + iD4));
        }
        zzpvVar4.B(iD3);
        while (i2 < zzqnVar.size()) {
            int iD5 = zzqnVar.d(i2);
            zzpvVar4.B((iD5 >> 31) ^ (iD5 + iD5));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void w(int i, List list) {
        int i2 = 0;
        if (!(list instanceof zzrb)) {
            while (i2 < list.size()) {
                this.a.x(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzrb zzrbVar = (zzrb) list;
        while (i2 < list.size()) {
            Object objZza = zzrbVar.zza();
            boolean z = objZza instanceof String;
            zzpv zzpvVar = this.a;
            if (z) {
                zzpvVar.x(i, (String) objZza);
            } else {
                zzpvVar.m(i, (zzpm) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void x(int i, float f) {
        this.a.o(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void y(int i, long j) {
        zzpv zzpvVar = this.a;
        zzpvVar.C(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void z(int i, Object obj) {
        boolean z = obj instanceof zzpm;
        zzpv zzpvVar = this.a;
        if (z) {
            zzpvVar.w(i, (zzpm) obj);
        } else {
            zzpvVar.v(i, (zzrq) obj);
        }
    }
}
