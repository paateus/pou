package com.vungle.ads.internal.model;

import android.util.Base64;
import defpackage.ej;
import defpackage.fu;
import defpackage.g12;
import defpackage.j03;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.vz0;
import defpackage.y61;
import defpackage.yx;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q0 {
    public static final p0 Companion = new p0();
    public final Integer a;
    public final String b;
    public final List c;
    public final v21 d;
    public final i0 e;

    public /* synthetic */ q0(int i, Integer num, String str, List list, i0 i0Var) {
        String strB;
        i0 i0Var2 = null;
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        v21 v21VarB = u31.b(null, o0.a, 1, null);
        this.d = v21VarB;
        if ((i & 8) != 0) {
            this.e = i0Var;
            return;
        }
        if (this.b != null && (strB = b()) != null) {
            y61 y61VarB = s92.b(v21VarB.a(), g12.k(i0.class));
            y61VarB.getClass();
            i0Var2 = (i0) v21VarB.c(y61VarB, strB);
        }
        this.e = i0Var2;
    }

    public static final void a(q0 q0Var, yx yxVar, ns1 ns1Var) {
        i0 i0Var;
        String strB;
        q0Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || q0Var.a != null) {
            yxVar.x(ns1Var, 0, rz0.a, q0Var.a);
        }
        if (yxVar.e(ns1Var, 1) || q0Var.b != null) {
            yxVar.x(ns1Var, 1, nr2.a, q0Var.b);
        }
        if (yxVar.e(ns1Var, 2) || q0Var.c != null) {
            yxVar.x(ns1Var, 2, new ej(nr2.a), q0Var.c);
        }
        if (!yxVar.e(ns1Var, 3)) {
            i0 i0Var2 = q0Var.e;
            if (q0Var.b == null || (strB = q0Var.b()) == null) {
                i0Var = null;
            } else {
                v21 v21Var = q0Var.d;
                y61 y61VarB = s92.b(v21Var.a(), g12.k(i0.class));
                y61VarB.getClass();
                i0Var = (i0) v21Var.c(y61VarB, strB);
            }
            if (vz0.a(i0Var2, i0Var)) {
                return;
            }
        }
        yxVar.x(ns1Var, 3, c.a, q0Var.e);
    }

    public final String b() throws IOException {
        byte[] bArrDecode = Base64.decode(this.b, 0);
        if (bArrDecode == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = gZIPInputStream.read(bArr);
                    if (i == -1) {
                        j03 j03Var = j03.a;
                        fu.a(gZIPInputStream, null);
                        fu.a(byteArrayInputStream, null);
                        String string = byteArrayOutputStream.toString();
                        string.getClass();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } finally {
        }
    }

    public final Integer c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return vz0.a(this.a, q0Var.a) && vz0.a(this.b, q0Var.b) && vz0.a(this.c, q0Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("BidPayload(version=");
        sbA.append(this.a);
        sbA.append(", adunit=");
        sbA.append(this.b);
        sbA.append(", impression=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public final i0 a() {
        return this.e;
    }
}
