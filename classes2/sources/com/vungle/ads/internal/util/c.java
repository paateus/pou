package com.vungle.ads.internal.util;

import android.content.Intent;
import defpackage.vz0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c {
    public final WeakReference a;
    public final Intent b;
    public final Intent c;
    public final com.vungle.ads.internal.ui.m d;

    public c(WeakReference weakReference, Intent intent, Intent intent2, com.vungle.ads.internal.ui.m mVar) {
        weakReference.getClass();
        this.a = weakReference;
        this.b = intent;
        this.c = intent2;
        this.d = mVar;
    }

    public final com.vungle.ads.internal.ui.m a() {
        return this.d;
    }

    public final WeakReference b() {
        return this.a;
    }

    public final Intent c() {
        return this.b;
    }

    public final Intent d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return vz0.a(this.a, cVar.a) && vz0.a(this.b, cVar.b) && vz0.a(this.c, cVar.c) && vz0.a(this.d, cVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Intent intent = this.b;
        int iHashCode2 = (iHashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        Intent intent2 = this.c;
        int iHashCode3 = (iHashCode2 + (intent2 == null ? 0 : intent2.hashCode())) * 31;
        com.vungle.ads.internal.ui.m mVar = this.d;
        return iHashCode3 + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("TargetActivityInfo(context=");
        sbA.append(this.a);
        sbA.append(", deepLinkOverrideIntent=");
        sbA.append(this.b);
        sbA.append(", defaultIntent=");
        sbA.append(this.c);
        sbA.append(", adOpenCallback=");
        sbA.append(this.d);
        sbA.append(')');
        return sbA.toString();
    }
}
