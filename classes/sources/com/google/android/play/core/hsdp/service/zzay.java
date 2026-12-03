package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzay {
    public int a = 1;
    public HsdpDeepLinkService.HsdpDeepLinkServiceListener b;
    public final String c;

    public zzay(String str, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener) {
        this.c = str;
        this.b = hsdpDeepLinkServiceListener;
    }

    public final HsdpDeepLinkService.HsdpDeepLinkServiceListener a() {
        return this.b;
    }

    public final void b(HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener) {
        this.b = hsdpDeepLinkServiceListener;
    }

    public final boolean c() {
        return this.a == 2;
    }

    public final boolean d(int i) {
        int i2 = this.a;
        if (i2 == i) {
            Log.w("HsdpOverlay", "targetPackage: " + this.c + " status was already set to " + i);
            return false;
        }
        if (i2 == 4) {
            Log.w("HsdpOverlay", "targetPackage: " + this.c + " status was destroyed so cannot be updated");
            return false;
        }
        if (Log.isLoggable("HsdpOverlay", 4)) {
            Log.i("HsdpOverlay", "targetPackage: " + this.c + " status: " + this.a + "->" + i);
        }
        if (i == 2) {
            Bundle bundle = new Bundle();
            bundle.putString("targetPackage", this.c);
            this.b.onShown(bundle);
        } else if (i == 3) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("targetPackage", this.c);
            this.b.onDismissed(bundle2);
        } else if (i != 4) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("targetPackage", this.c);
            bundle3.putBoolean("dldpRedirect", true);
            this.b.onDismissed(bundle3);
        } else if (this.a == 2) {
            Bundle bundle4 = new Bundle();
            bundle4.putString("targetPackage", this.c);
            bundle4.putString("errorMessage", "HSDP overlay destroyed");
            this.b.onDismissed(bundle4);
        }
        this.a = i;
        return true;
    }

    public final String toString() {
        return "HsdpOverlay{'" + this.c + "': " + this.a + ", " + String.valueOf(this.b) + "}";
    }
}
