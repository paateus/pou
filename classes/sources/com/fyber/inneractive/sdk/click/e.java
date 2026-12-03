package com.fyber.inneractive.sdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.j0;
import com.fyber.inneractive.sdk.network.f0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e implements f0 {
    public final /* synthetic */ List a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ g c;

    public e(g gVar, List list, Uri uri) {
        this.c = gVar;
        this.a = list;
        this.b = uri;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) {
        c cVar = (c) obj;
        if (this.c.e) {
            return;
        }
        int i = 0;
        if (exc != null || cVar == null) {
            String string = this.b.toString();
            IAConfigManager iAConfigManager = IAConfigManager.Q;
            com.fyber.inneractive.sdk.util.r.b.post(new j0(string, null));
            Uri uri = this.b;
            this.c.getClass();
            b bVarA = r.a(uri.toString(), "IgniteGooglePlay", "failed getting redirects");
            List list = this.a;
            if (list != null) {
                list.add(new j(this.b.toString(), false, q.INTERNAL_REDIRECT, "failed getting redirects. ignite click handler"));
                List list2 = this.a;
                bVarA.f.clear();
                bVarA.f.addAll(list2);
            }
            g gVar = this.c;
            f fVar = gVar.b;
            if (fVar != null) {
                fVar.a(bVarA, gVar.c, gVar.d);
                return;
            }
            return;
        }
        if (cVar.a.size() > 0) {
            ArrayList arrayList = cVar.a;
            String str = (String) arrayList.get(arrayList.size() - 1);
            if (this.a != null) {
                ArrayList arrayList2 = cVar.a;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String str2 = (String) obj2;
                    if (!TextUtils.equals(str2, str)) {
                        this.a.add(new j(str2, true, q.INTERNAL_REDIRECT, null));
                    }
                }
                List list3 = this.a;
                q qVar = q.OPEN_INTERNAL_STORE;
                list3.add(new j(str, true, qVar, null));
                this.c.getClass();
                b bVar = new b(str, qVar, "IgniteGooglePlay", null);
                List list4 = this.a;
                bVar.f.clear();
                bVar.f.addAll(list4);
                g gVar2 = this.c;
                f fVar2 = gVar2.b;
                if (fVar2 != null) {
                    fVar2.a(bVar, gVar2.c, gVar2.d);
                }
            }
            if (str.startsWith("market")) {
                String strReplace = str.replace("market://details?id=", "https://play.google.com/store/apps/details?id=");
                IAConfigManager iAConfigManager2 = IAConfigManager.Q;
                com.fyber.inneractive.sdk.util.r.b.post(new j0(strReplace, null));
            } else {
                String str3 = cVar.b;
                IAConfigManager iAConfigManager3 = IAConfigManager.Q;
                com.fyber.inneractive.sdk.util.r.b.post(new j0(str, str3));
            }
        }
    }
}
