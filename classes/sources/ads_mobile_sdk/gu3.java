package ads_mobile_sdk;

import android.widget.Toolbar;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gu3 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ Toolbar b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu3(r31 r31Var, Toolbar toolbar, r10 r10Var) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = toolbar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gu3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gu3(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        String url = this.a.getUrl();
        if (url == null) {
            return null;
        }
        this.b.setSubtitle(url);
        return j03.a;
    }
}
