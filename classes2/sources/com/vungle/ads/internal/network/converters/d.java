package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.j;
import defpackage.fu;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.x41;
import defpackage.z61;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d implements a {
    public static final v21 b = u31.b(null, c.a, 1, null);
    public final z61 a;

    public d(z61 z61Var) {
        z61Var.getClass();
        this.a = z61Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IOException {
        try {
            InputStream inputStreamByteStream = jVar.byteStream();
            if (inputStreamByteStream == null) {
                fu.a(jVar, null);
                return null;
            }
            Object objA = x41.a(b, s92.b(v21.d.a(), this.a), inputStreamByteStream);
            fu.a(jVar, null);
            return objA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fu.a(jVar, th);
                throw th2;
            }
        }
    }
}
