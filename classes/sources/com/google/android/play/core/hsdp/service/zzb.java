package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import com.google.android.play.core.hsdp.service.HsdpPrewarmRequest;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzb extends HsdpPrewarmRequest.Builder {
    public String a;
    public String b;
    public Map c;
    public IBinder d;

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest a() {
        String str;
        Map map;
        String str2 = this.a;
        if (str2 != null && (str = this.b) != null && (map = this.c) != null) {
            return new zzd(str2, str, map, this.d, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" targetAppPackageName");
        }
        if (this.b == null) {
            sb.append(" referrer");
        }
        if (this.c == null) {
            sb.append(" extraQueryParams");
        }
        t72.a("Missing required properties:".concat(sb.toString()));
        return null;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder b(Map map) {
        if (map != null) {
            this.c = map;
            return this;
        }
        vo.a("Null extraQueryParams");
        return null;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder c(String str) {
        if (str != null) {
            this.b = str;
            return this;
        }
        vo.a("Null referrer");
        return null;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder d(String str) {
        if (str != null) {
            this.a = str;
            return this;
        }
        vo.a("Null targetAppPackageName");
        return null;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder e(IBinder iBinder) {
        this.d = iBinder;
        return this;
    }
}
