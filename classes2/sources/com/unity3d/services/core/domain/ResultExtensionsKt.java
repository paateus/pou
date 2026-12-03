package com.unity3d.services.core.domain;

import com.unity3d.ads.core.data.model.exception.InitializationException;
import defpackage.l32;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ResultExtensionsKt {
    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrNull(Object obj) {
        Throwable thE = l32.e(obj);
        vz0.e(3, "E");
        if (thE instanceof Exception) {
            return (E) thE;
        }
        return null;
    }

    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrThrow(Object obj) {
        Throwable thE = l32.e(obj);
        vz0.e(3, "E");
        if (thE instanceof Exception) {
            return (E) thE;
        }
        kn.a("Wrong Exception type found");
        return null;
    }

    public static final InitializationException getInitializationExceptionOrNull(Object obj) {
        Throwable thE = l32.e(obj);
        if (thE instanceof InitializationException) {
            return (InitializationException) thE;
        }
        return null;
    }

    public static final InitializationException getInitializationExceptionOrThrow(Object obj) {
        Throwable thE = l32.e(obj);
        if (thE instanceof InitializationException) {
            return (InitializationException) thE;
        }
        kn.a("Wrong Exception type found");
        return null;
    }
}
