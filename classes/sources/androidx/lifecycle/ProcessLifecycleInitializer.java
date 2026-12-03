package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.j;
import defpackage.e91;
import defpackage.pi;
import defpackage.sy0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ProcessLifecycleInitializer implements sy0 {
    @Override // defpackage.sy0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e91 create(Context context) {
        context.getClass();
        pi piVarE = pi.e(context);
        piVarE.getClass();
        if (!piVarE.g(ProcessLifecycleInitializer.class)) {
            t72.a("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        e.a(context);
        j.b bVar = j.i;
        bVar.b(context);
        return bVar.a();
    }

    @Override // defpackage.sy0
    public List dependencies() {
        return tv.l();
    }
}
