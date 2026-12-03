package ads_mobile_sdk;

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b63 extends lt2 implements bn0 {
    public long a;
    public int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ha2 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ c63 f;
    public final /* synthetic */ Uri g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Map i;
    public final /* synthetic */ v3 j;
    public final /* synthetic */ i2 k;
    public final /* synthetic */ Boolean l;
    public final /* synthetic */ ks3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b63(int i, long j, Uri uri, i2 i2Var, v3 v3Var, ha2 ha2Var, ks3 ks3Var, c63 c63Var, Boolean bool, String str, Map map, r10 r10Var) {
        super(2, r10Var);
        this.c = i;
        this.d = ha2Var;
        this.e = j;
        this.f = c63Var;
        this.g = uri;
        this.h = str;
        this.i = map;
        this.j = v3Var;
        this.k = i2Var;
        this.l = bool;
        this.m = ks3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        int i = this.c;
        ha2 ha2Var = this.d;
        long j = this.e;
        c63 c63Var = this.f;
        Uri uri = this.g;
        String str = this.h;
        Map map = this.i;
        v3 v3Var = this.j;
        return new b63(i, j, uri, this.k, v3Var, ha2Var, this.m, c63Var, this.l, str, map, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r0.a(r3, r2, r7, r4, r6, r7, r8, r9, r10, r11, r15) == r13) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jP;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            if (this.c == 1) {
                a aVar = s80.b;
                jP = u80.s(this.d.b, defpackage.w80.d);
            } else {
                jP = s80.P(this.e, this.d.d);
            }
            this.a = jP;
            this.b = 1;
            if (t50.b(jP, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jP = this.a;
        n32.b(obj);
        long j = jP;
        c63 c63Var = this.f;
        Uri uri = this.g;
        ha2 ha2Var = this.d;
        int i2 = this.c + 1;
        String str = this.h;
        Map map = this.i;
        v3 v3Var = this.j;
        i2 i2Var = this.k;
        Boolean bool = this.l;
        ks3 ks3Var = this.m;
        this.b = 2;
    }
}
