package ads_mobile_sdk;

import androidx.webkit.Profile;
import defpackage.by1;
import defpackage.d84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o14 extends lt2 implements bn0 {
    public final /* synthetic */ r14 a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o14(r14 r14Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.a = r14Var;
        this.b = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new o14(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new o14(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        try {
            r14 r14Var = this.a;
            d84 d84Var = r14Var.j;
            String str = this.b;
            d84Var.getClass();
            str.getClass();
            Profile orCreateProfile = by1.a().getOrCreateProfile(str);
            orCreateProfile.getClass();
            r14Var.m = orCreateProfile;
        } catch (Throwable unused) {
        }
        return j03.a;
    }
}
