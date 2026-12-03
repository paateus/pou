package com.fyber.inneractive.sdk.flow.nativead.mainasset;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.response.nativead.i;
import com.fyber.inneractive.sdk.response.nativead.j;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class e {
    public static d a(r rVar, j jVar, InneractiveAdRequest inneractiveAdRequest, i iVar, String str, com.fyber.inneractive.sdk.flow.nativead.f fVar) {
        com.fyber.inneractive.sdk.response.nativead.c cVar;
        String str2;
        ArrayList arrayList = iVar.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = iVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                com.fyber.inneractive.sdk.response.nativead.f fVar2 = (com.fyber.inneractive.sdk.response.nativead.f) obj;
                if (fVar2.a == 3 && jVar.S.d()) {
                    return new f(fVar2, rVar, jVar, inneractiveAdRequest, str, fVar);
                }
                if (fVar2.a == 2 && (cVar = fVar2.d) != null && (str2 = cVar.a) != null && !str2.trim().isEmpty()) {
                    return new b(fVar2, fVar, jVar, rVar);
                }
            }
        }
        return null;
    }
}
