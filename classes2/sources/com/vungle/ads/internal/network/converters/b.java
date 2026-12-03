package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.j;
import defpackage.fu;
import defpackage.j03;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b implements a {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IOException {
        try {
            jVar.close();
            j03 j03Var = j03.a;
            fu.a(jVar, null);
            return null;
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
