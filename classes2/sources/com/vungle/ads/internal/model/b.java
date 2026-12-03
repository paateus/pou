package com.vungle.ads.internal.model;

import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public a e;
    public long f;

    public b(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = a.NEW;
    }

    public final void a(a aVar) {
        aVar.getClass();
        this.e = aVar;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return vz0.a(this.a, "VUNGLE_AI_LABEL_ICON_URL");
    }

    public final boolean e() {
        return this.e == a.DOWNLOAD_SUCCESS;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !vz0.a(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        if (this.e == bVar.e && this.f == bVar.f && this.d == bVar.d && vz0.a(this.a, bVar.a) && vz0.a(this.b, bVar.b)) {
            return vz0.a(this.c, bVar.c);
        }
        return false;
    }

    public final boolean f() {
        return vz0.a(this.a, "vmURL");
    }

    public final boolean g() {
        return vz0.a(this.a, "MAIN_IMAGE") || vz0.a(this.a, "MAIN_VIDEO");
    }

    public final boolean h() {
        return vz0.a(this.a, "MAIN_VIDEO");
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        long j = this.f;
        return Boolean.hashCode(this.d) + ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final boolean i() {
        return vz0.a(this.a, "VUNGLE_PRIVACY_ICON_URL");
    }

    public final boolean j() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdAsset(adIdentifier=");
        sbA.append(this.a);
        sbA.append(", serverPath=");
        sbA.append(this.b);
        sbA.append(", localPath=");
        sbA.append(this.c);
        sbA.append(", status=");
        sbA.append(this.e);
        sbA.append(", fileSize=");
        sbA.append(this.f);
        sbA.append(", isRequired=");
        sbA.append(this.d);
        sbA.append(')');
        return sbA.toString();
    }

    public final String a() {
        return this.a;
    }

    public final void a(long j) {
        this.f = j;
    }
}
