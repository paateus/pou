package com.vungle.ads.internal.task;

import android.os.Bundle;
import defpackage.tv;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a {
    public static e a(String str, List list, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            list = tv.l();
        }
        list.getClass();
        e eVarH = new e("CleanupJob").h();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("AD_ID_KEY", str);
        }
        if (str == null) {
            bundle.putStringArrayList("STALE_DIRS_KEY", new ArrayList<>(list));
        }
        return eVarH.a(bundle).a(str == null);
    }
}
