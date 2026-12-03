package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.j3;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a {
    public final b a;
    public j3 b;
    public boolean c;

    public a(b bVar, j3 j3Var) {
        this.a = bVar;
        this.b = j3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str, String str2, String str3) {
        j3 j3Var;
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        str.getClass();
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdEventListener", "s=" + str + ", value=" + str2 + ", id=" + str3);
        switch (str.hashCode()) {
            case -1912374177:
                if (str.equals("successfulView") && (j3Var = this.b) != null && j3Var.j() && !this.c) {
                    this.c = true;
                    b bVar5 = this.a;
                    if (bVar5 != null) {
                        bVar5.onAdRewarded(str3);
                        break;
                    }
                }
                break;
            case -1627831289:
                if (str.equals("adViewed") && (bVar = this.a) != null) {
                    bVar.onAdImpression(str3);
                    break;
                }
                break;
            case 100571:
                if (str.equals("end") && (bVar2 = this.a) != null) {
                    bVar2.onAdEnd(str3);
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    if (!vz0.a(str2, "adClick")) {
                        if (vz0.a(str2, "adLeftApplication") && (bVar3 = this.a) != null) {
                            bVar3.onAdLeftApplication(str3);
                            break;
                        }
                    } else {
                        b bVar6 = this.a;
                        if (bVar6 != null) {
                            bVar6.onAdClick(str3);
                            break;
                        }
                    }
                }
                break;
            case 109757538:
                if (str.equals("start") && (bVar4 = this.a) != null) {
                    bVar4.onAdStart(str3);
                    break;
                }
                break;
        }
    }

    public final void a(VungleError vungleError, String str) {
        vungleError.getClass();
        b bVar = this.a;
        if (bVar != null) {
            bVar.onFailure(vungleError);
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdEventListener", "AdEventListener#PlayAdCallback " + str, vungleError);
        }
    }
}
