package androidx.work;

import android.content.Context;
import androidx.work.a;
import defpackage.sy0;
import defpackage.wa1;
import defpackage.y93;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class WorkManagerInitializer implements sy0 {
    public static final String a = wa1.f("WrkMgrInitializer");

    @Override // defpackage.sy0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public y93 create(Context context) {
        wa1.c().a(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        y93.e(context, new a.b().a());
        return y93.d(context);
    }

    @Override // defpackage.sy0
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
