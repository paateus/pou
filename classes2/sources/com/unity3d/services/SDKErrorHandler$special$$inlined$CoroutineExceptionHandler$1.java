package com.unity3d.services;

import com.unity3d.services.core.log.DeviceLog;
import defpackage.a20;
import defpackage.h;
import defpackage.i20;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1 extends h implements i20 {
    public SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1(i20.b bVar) {
        super(bVar);
    }

    @Override // defpackage.i20
    public void handleException(a20 a20Var, Throwable th) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DeviceLog.error("SDKErrorHandler encountered an exception: %s", th);
    }
}
