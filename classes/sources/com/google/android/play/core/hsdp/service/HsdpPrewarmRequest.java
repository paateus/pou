package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class HsdpPrewarmRequest {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Builder {
        public abstract HsdpPrewarmRequest a();

        public abstract Builder b(Map map);

        public abstract Builder c(String str);

        public abstract Builder d(String str);

        public abstract Builder e(IBinder iBinder);
    }

    public static Builder a() {
        zzb zzbVar = new zzb();
        zzbVar.b(Collections.EMPTY_MAP);
        return zzbVar;
    }

    public abstract Map b();

    public abstract String c();

    public abstract String d();

    public abstract IBinder e();
}
