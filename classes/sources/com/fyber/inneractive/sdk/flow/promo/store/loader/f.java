package com.fyber.inneractive.sdk.flow.promo.store.loader;

import com.fyber.inneractive.sdk.util.r;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ e a;
    public final /* synthetic */ g b;

    public f(g gVar, e eVar) {
        this.b = gVar;
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.flow.promo.store.model.c cVar;
        g gVar = this.b;
        if (gVar.f == null || (cVar = gVar.b) == null) {
            return;
        }
        e eVar = this.a;
        StringBuilder sb = new StringBuilder("\n<script>\n");
        ArrayList arrayList = cVar.a;
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            com.fyber.inneractive.sdk.flow.promo.store.model.a aVar = (com.fyber.inneractive.sdk.flow.promo.store.model.a) obj;
            int i4 = i.a[aVar.a.ordinal()];
            if (i4 == 1) {
                i++;
                String str = j.a;
                String str2 = String.format("app_screen_%d", Integer.valueOf(i));
                sb2.append("var " + str2 + "_el = document.createElement('img');\n" + str2 + "_el.id = '" + str2 + "';\ndocument.getElementById('carousel').appendChild(" + str2 + "_el);\n");
                sb2.append(String.format(j.a, Integer.valueOf(i), aVar.b));
                sb2.append(String.format(j.b, Integer.valueOf(i), Integer.valueOf(i)));
            } else if (i4 == 2) {
                i2++;
                String str3 = j.a;
                String str4 = String.format("app_video_url_%d", Integer.valueOf(i2));
                sb2.append("var " + str4 + "_el = document.createElement('video');\n" + str4 + "_el.id = '" + str4 + "';\ndocument.getElementById('carousel').appendChild(" + str4 + "_el);\n");
                sb2.append(String.format(j.c, Integer.valueOf(i2), aVar.b));
                sb2.append(String.format(j.d, Integer.valueOf(i2), Integer.valueOf(i2)));
            } else if (i4 == 3) {
                sb2.append(String.format(j.e, aVar.b));
                sb2.append(j.f);
            } else if (i4 == 4) {
                sb2.append(String.format(j.q, aVar.b));
                sb2.append(j.r);
            }
        }
        sb.append(sb2.toString());
        sb.append(String.format(j.g, cVar.b.replace("`", "\\`")) + j.h + String.format(j.i, cVar.f.replace("`", "\\`")) + j.j + String.format(j.k, cVar.g.b.replace("`", "\\`")) + j.l + String.format(j.o, cVar.g.a.replace("`", "\\`")) + j.p + String.format(j.m, cVar.g.c.replace("`", "\\`")) + j.n);
        StringBuilder sb3 = new StringBuilder();
        boolean z = Boolean.parseBoolean(cVar.d);
        boolean z2 = Boolean.parseBoolean(cVar.e);
        sb3.append(j.a(z, "in_app_purchases"));
        sb3.append(j.a(z2, "app_contains_ads"));
        sb3.append(j.a(z2 && z, "app_subtitle_separator"));
        sb.append(sb3.toString());
        sb.append("</script>");
        String str5 = cVar.c + sb.toString();
        eVar.getClass();
        r.b.post(new d(eVar, str5));
    }
}
