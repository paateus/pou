package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.R;
import com.vungle.ads.internal.omsdk.c;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.dv2;
import defpackage.fu;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c {
    public final Context a;
    public final Handler b;
    public AtomicReference c;
    public AtomicReference d;

    public c(Context context) {
        context.getClass();
        this.a = context;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
    }

    public final void a(File file) throws IOException {
        FileWriter fileWriter;
        file.getClass();
        ArrayList arrayList = new ArrayList();
        File file2 = new File(file, "omsdk.js");
        if (!file2.exists()) {
            boolean z = u.a;
            StringBuilder sbA = l.a("injecting omsdk.js to ");
            sbA.append(file2.getAbsolutePath());
            t.a("OMInjector", sbA.toString());
            String strA = a();
            if (strA != null) {
                fileWriter = new FileWriter(file2);
                try {
                    fileWriter.write(strA);
                    fileWriter.flush();
                    fu.a(fileWriter, null);
                } finally {
                }
            }
            arrayList.add(file2);
        }
        File file3 = new File(file, "omsdk-session.js");
        if (file3.exists()) {
            return;
        }
        boolean z2 = u.a;
        StringBuilder sbA2 = l.a("injecting omsdk-session.js to ");
        sbA2.append(file3.getAbsolutePath());
        t.a("OMInjector", sbA2.toString());
        String strA2 = (String) this.d.get();
        if (strA2 == null) {
            strA2 = a(R.raw.omid_session_client_v1_6_9);
            this.d.set(strA2);
        }
        if (strA2 != null) {
            fileWriter = new FileWriter(file3);
            try {
                fileWriter.write(strA2);
                fileWriter.flush();
                fu.a(fileWriter, null);
            } finally {
            }
        }
        arrayList.add(file3);
    }

    public final void b() {
        this.b.post(new Runnable() { // from class: ph3
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.a);
            }
        });
    }

    public static final void a(c cVar) {
        Object objB;
        cVar.getClass();
        try {
            l32.a aVar = l32.b;
            if (!Omid.isActive()) {
                Omid.activate(cVar.a);
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z = u.a;
            StringBuilder sbA = l.a("error: ");
            sbA.append(thE.getLocalizedMessage());
            t.b("OMInjector", sbA.toString());
        }
    }

    public final String a() {
        String str = (String) this.c.get();
        if (str != null) {
            return str;
        }
        String strA = a(R.raw.omsdk_v1_6_9);
        this.c.set(strA);
        return strA;
    }

    public final String a(int i) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            InputStream inputStreamOpenRawResource = this.a.getResources().openRawResource(i);
            inputStreamOpenRawResource.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, zs.b), 8192);
            try {
                String strE = dv2.e(bufferedReader);
                fu.a(bufferedReader, null);
                objB = l32.b(strE);
            } finally {
            }
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return (String) (l32.g(objB) ? null : objB);
    }
}
