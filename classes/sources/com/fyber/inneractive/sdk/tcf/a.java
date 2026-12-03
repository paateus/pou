package com.fyber.inneractive.sdk.tcf;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public String b;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public final b a = new b();
    public boolean c = false;

    public final void a() {
        b bVar = this.a;
        bVar.b += 78;
        this.d = bVar.a(12);
        this.e = this.a.a(12);
        this.a.b += 50;
        boolean[] zArr = new boolean[24];
        for (int i = 0; i < 24; i++) {
            zArr[i] = this.a.a();
        }
        boolean z = zArr[0];
        this.g = !z;
        this.a.b += 37;
        ArrayList arrayList = new ArrayList();
        int iA = this.a.a(16);
        if (this.a.a()) {
            int iA2 = this.a.a(12);
            for (int i2 = 0; i2 < iA2; i2++) {
                boolean zA = this.a.a();
                int iA3 = this.a.a(16);
                if (zA) {
                    int iA4 = this.a.a(16);
                    while (iA3 <= iA4) {
                        arrayList.add(Integer.valueOf(iA3));
                        iA3++;
                    }
                } else {
                    arrayList.add(Integer.valueOf(iA3));
                }
            }
        } else {
            for (int i3 = 1; i3 <= iA; i3++) {
                if (this.a.a()) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
        }
        this.f = arrayList.contains(262);
    }

    public final String toString() {
        return "GppTcf{mCmpVersion=" + this.e + ", mCmpId=" + this.d + ", mConsentStatus=" + this.f + ", mIsPurpose1Disabled=" + this.g + '}';
    }
}
