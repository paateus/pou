package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzd extends HsdpPrewarmRequest {
    public final String a;
    public final String b;
    public final Map c;
    public final IBinder d;

    public /* synthetic */ zzd(String str, String str2, Map map, IBinder iBinder, zzc zzcVar) {
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = iBinder;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final Map b() {
        return this.c;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final String c() {
        return this.b;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final String d() {
        return this.a;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final IBinder e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        IBinder iBinder;
        if (obj == this) {
            return true;
        }
        if (obj instanceof HsdpPrewarmRequest) {
            HsdpPrewarmRequest hsdpPrewarmRequest = (HsdpPrewarmRequest) obj;
            if (this.a.equals(hsdpPrewarmRequest.d()) && this.b.equals(hsdpPrewarmRequest.c()) && this.c.equals(hsdpPrewarmRequest.b()) && ((iBinder = this.d) != null ? iBinder.equals(hsdpPrewarmRequest.e()) : hsdpPrewarmRequest.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        IBinder iBinder = this.d;
        return (iBinder == null ? 0 : iBinder.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        IBinder iBinder = this.d;
        return "HsdpPrewarmRequest{targetAppPackageName=" + this.a + ", referrer=" + this.b + ", extraQueryParams=" + this.c.toString() + ", windowToken=" + String.valueOf(iBinder) + "}";
    }
}
