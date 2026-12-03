package ads_mobile_sdk;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vl extends pl3 {
    public final Context d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl(Context context) {
        super(s11.CUI_NAME_SDKINIT_INIT_APP_PERMISSIONS);
        context.getClass();
        this.d = context;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.APP_PERMISSIONS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        ?? L;
        List listK0;
        defpackage.wx3 wx3Var = o21.f;
        Context context = this.d;
        context.getClass();
        String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
        if (strArr == null || (listK0 = oj.k0(strArr)) == null) {
            L = tv.l();
        } else {
            L = new ArrayList();
            for (Object obj : listK0) {
                String str = (String) obj;
                defpackage.wx3 wx3Var2 = o21.f;
                str.getClass();
                if (defpackage.wx3.h(context, str)) {
                    L.add(obj);
                }
            }
        }
        return new q01(new ul(L));
    }
}
