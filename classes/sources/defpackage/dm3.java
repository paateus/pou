package defpackage;

import ads_mobile_sdk.f81;
import ads_mobile_sdk.ja2;
import ads_mobile_sdk.m8;
import ads_mobile_sdk.sl1;
import ads_mobile_sdk.ss0;
import ads_mobile_sdk.uv;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface dm3 {
    static /* synthetic */ Object a(dm3 dm3Var, URL url, Map map, r10 r10Var, int i) {
        if ((i & 4) != 0) {
            map = null;
        }
        return dm3Var.a(url, (s80) null, map, false, (i & 16) != 0, r10Var);
    }

    static /* synthetic */ Object b(dm3 dm3Var, f81 f81Var, s80 s80Var, boolean z, r10 r10Var, int i) {
        if ((i & 2) != 0) {
            s80Var = null;
        }
        return dm3Var.a(f81Var, s80Var, (Map) null, (i & 8) != 0 ? false : z, (i & 16) != 0, r10Var);
    }

    Object a(int i, long j, m8 m8Var);

    Object a(f81 f81Var, s80 s80Var, ja2 ja2Var);

    Object a(f81 f81Var, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var);

    Object a(sl1 sl1Var);

    Object a(String str, Map map, r10 r10Var);

    Object a(URL url, ss0 ss0Var, r10 r10Var);

    Object a(URL url, r10 r10Var);

    Object a(URL url, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var);

    void a(ab4 ab4Var);

    void a(uv uvVar);
}
