package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
interface zzr {
    void a(String str);

    void b(String str, String str2, IBinder iBinder, int i, int i2, boolean z, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener);

    boolean c(String str);

    void d(List list, HsdpDeepLinkService.HsdpPrewarmListener hsdpPrewarmListener);

    boolean u();
}
