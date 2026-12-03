package com.fyber.inneractive.sdk.flow.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.model.vast.a0;
import com.fyber.inneractive.sdk.model.vast.k;
import com.fyber.inneractive.sdk.model.vast.l;
import com.fyber.inneractive.sdk.model.vast.m;
import com.fyber.inneractive.sdk.model.vast.o;
import com.fyber.inneractive.sdk.model.vast.q;
import com.fyber.inneractive.sdk.model.vast.r;
import com.fyber.inneractive.sdk.model.vast.s;
import com.fyber.inneractive.sdk.model.vast.t;
import com.fyber.inneractive.sdk.model.vast.v;
import com.fyber.inneractive.sdk.model.vast.w;
import com.fyber.inneractive.sdk.model.vast.x;
import com.fyber.inneractive.sdk.player.n;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.i0;
import defpackage.oh3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c {
    public final boolean a;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public boolean e = false;
    public boolean f = false;
    public final LinkedHashMap g = new LinkedHashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();

    public c(boolean z) {
        this.a = true;
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(com.fyber.inneractive.sdk.model.vast.b bVar, com.fyber.inneractive.sdk.model.vast.g gVar) throws NumberFormatException {
        ArrayList arrayList;
        int i;
        int i2;
        String[] strArrSplit;
        int i3;
        f fVar;
        Integer num;
        HashMap map;
        List list;
        IAlog.a("%sprocessing ad element: %s", "VastProcessor: ", gVar);
        ArrayList arrayList2 = gVar.b;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                String str = (String) obj;
                IAlog.a("%sadding impression url: %s", "VastProcessor: ", str);
                x xVar = x.EVENT_IMPRESSION;
                if (!i0.f(str)) {
                    throw new h("VastErrorUnsecure", "found unsecure tracking event: " + xVar.a());
                }
                bVar.a(xVar, str);
            }
        }
        String str2 = gVar.a;
        if (!TextUtils.isEmpty(str2)) {
            IAlog.a("%sadding error url: %s", "VastProcessor: ", str2);
            bVar.a(x.EVENT_ERROR, str2);
        }
        if (IAConfigManager.Q.L != null) {
            ArrayList arrayList3 = gVar.d;
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                com.fyber.inneractive.sdk.measurement.h hVar = (com.fyber.inneractive.sdk.measurement.h) obj2;
                if (hVar.b()) {
                    bVar.e.add(hVar);
                } else {
                    x xVar2 = x.EVENT_VERIFICATION_NOT_EXECUTED;
                    if (((xVar2 == null || (map = hVar.c) == null || (list = (List) map.get(xVar2)) == null) ? 0 : list.size()) > 0) {
                        n.a(new com.fyber.inneractive.sdk.measurement.g(hVar.a(xVar2), com.fyber.inneractive.sdk.measurement.i.VERIFICATION_NOT_SUPPORTED), xVar2);
                    }
                    this.k.add(hVar);
                }
            }
        }
        ArrayList arrayList4 = gVar.c;
        int size3 = arrayList4.size();
        int i6 = 0;
        while (i6 < size3) {
            int i7 = i6 + 1;
            m mVar = (m) arrayList4.get(i6);
            q qVar = mVar.a;
            if (qVar != null) {
                ArrayList arrayList5 = qVar.a;
                if (arrayList5 != null) {
                    bVar.j = arrayList5.size();
                    int size4 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = arrayList5.get(i8);
                        i8++;
                        r rVar = (r) obj3;
                        String str3 = rVar.a;
                        s sVar = s.progressive;
                        ArrayList arrayList6 = arrayList4;
                        if (str3.equals(sVar.a())) {
                            i3 = size3;
                            if (this.c > -1 && (num = rVar.e) != null && num.intValue() != 0) {
                                int iIntValue = rVar.e.intValue();
                                int i9 = this.b;
                                if (iIntValue < i9) {
                                    fVar = new f(e.BITRATE_NOT_IN_RANGE, Integer.valueOf(i9));
                                } else {
                                    int iIntValue2 = rVar.e.intValue();
                                    int i10 = this.c;
                                    if (iIntValue2 > i10) {
                                        fVar = new f(e.BITRATE_NOT_IN_RANGE, Integer.valueOf(i10));
                                    }
                                }
                            } else if (t.a(rVar.d) == t.UNKNOWN) {
                                fVar = new f(e.UNSUPPORTED_MIME_TYPE);
                            } else if (!this.e || rVar.b.intValue() < rVar.c.intValue()) {
                                String str4 = rVar.f;
                                fVar = (str4 != null && this.f && str4.equalsIgnoreCase("VPAID")) ? new f(e.FILTERED_BY_APP_OR_UNIT) : TextUtils.isEmpty(rVar.g) ? new f(e.NO_CONTENT) : !i0.f(rVar.g) ? new f(e.UNSECURED_VIDEO_URL) : null;
                            } else {
                                fVar = new f(e.VERTICAL_VIDEO_EXPECTED);
                            }
                        } else {
                            i3 = size3;
                            fVar = new f(e.UNSUPPORTED_DELIVERY, sVar.a());
                        }
                        if (fVar != null) {
                            IAlog.a("%smedia file filtered!: %s", "VastProcessor: ", rVar);
                            IAlog.a("%s-- %s", "VastProcessor: ", rVar);
                            IAlog.a("%s-- %s", "VastProcessor: ", fVar);
                            this.g.put(rVar, fVar);
                        } else {
                            IAlog.a("%sadding media file: %s", "VastProcessor: ", rVar);
                            bVar.d.add(rVar);
                            bVar.k.add(rVar);
                            bVar.i++;
                        }
                        arrayList4 = arrayList6;
                        size3 = i3;
                    }
                }
                arrayList = arrayList4;
                i = size3;
                i2 = 0;
                ArrayList arrayList7 = qVar.d;
                if (arrayList7 != null) {
                    int size5 = arrayList7.size();
                    int i11 = 0;
                    while (i11 < size5) {
                        Object obj4 = arrayList7.get(i11);
                        i11++;
                        String str5 = (String) obj4;
                        x xVar3 = x.EVENT_CLICK;
                        if (!i0.f(str5)) {
                            throw new h("VastErrorUnsecure", "found unsecure tracking event: " + xVar3.a());
                        }
                        bVar.a(xVar3, str5);
                    }
                }
                ArrayList arrayList8 = qVar.b;
                if (arrayList8 != null) {
                    int size6 = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        Object obj5 = arrayList8.get(i12);
                        i12++;
                        w wVar = (w) obj5;
                        x xVarA = x.a(wVar.a);
                        if (xVarA != x.UNKNOWN) {
                            bVar.a(xVarA, wVar.b);
                        }
                        if (xVarA == x.EVENT_PROGRESS) {
                            String str6 = wVar.b;
                            String str7 = wVar.c;
                            com.fyber.inneractive.sdk.model.vast.e eVar = new com.fyber.inneractive.sdk.model.vast.e(str6, str7);
                            if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7) && eVar.d != 0) {
                                bVar.m.add(eVar);
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(qVar.c)) {
                    bVar.b = qVar.c;
                }
                String str8 = qVar.e;
                if (!TextUtils.isEmpty(str8) && (strArrSplit = str8.split(":")) != null && strArrSplit.length <= 3) {
                    if (strArrSplit.length == 1) {
                        try {
                            Integer.parseInt(str8);
                        } catch (NumberFormatException unused) {
                        }
                    } else if (strArrSplit.length == 2) {
                        Integer.parseInt(strArrSplit[1]);
                        Integer.parseInt(strArrSplit[0]);
                    } else {
                        Integer.parseInt(strArrSplit[2]);
                        Integer.parseInt(strArrSplit[1]);
                        Integer.parseInt(strArrSplit[0]);
                    }
                }
            } else {
                arrayList = arrayList4;
                i = size3;
                i2 = 0;
            }
            if (this.a) {
                o oVar = gVar.e;
                if (oVar != null) {
                    bVar.f = oVar;
                }
                v vVar = gVar.g;
                if (vVar != null) {
                    bVar.p = vVar;
                }
                com.fyber.inneractive.sdk.model.vast.j jVar = mVar.b;
                ArrayList arrayList9 = jVar == null ? null : jVar.a;
                if (arrayList9 != null) {
                    int size7 = arrayList9.size();
                    int i13 = i2;
                    while (i13 < size7) {
                        int i14 = i13 + 1;
                        com.fyber.inneractive.sdk.model.vast.h hVar2 = (com.fyber.inneractive.sdk.model.vast.h) arrayList9.get(i13);
                        try {
                            a(bVar, hVar2, gVar.f);
                        } catch (b e) {
                            IAlog.a("Failed processing companion ad: %s error = %s", hVar2, e.getMessage());
                            hVar2.i = e;
                            this.h.add(hVar2);
                        }
                        i13 = i14;
                    }
                }
                ArrayList arrayList10 = gVar.h;
                String str9 = !arrayList10.isEmpty() ? ((com.fyber.inneractive.sdk.model.vast.n) arrayList10.get(i2)).a : null;
                if (!TextUtils.isEmpty(str9)) {
                    bVar.n = str9;
                }
            }
            i6 = i7;
            arrayList4 = arrayList;
            size3 = i;
        }
    }

    public final com.fyber.inneractive.sdk.model.vast.b a(com.fyber.inneractive.sdk.model.vast.f fVar, List list, String str) throws NumberFormatException {
        int iD = com.fyber.inneractive.sdk.util.o.d();
        int iC = com.fyber.inneractive.sdk.util.o.c();
        IAlog.a("%sprocess started", "VastProcessor: ");
        if (fVar != null && fVar.c != null) {
            com.fyber.inneractive.sdk.model.vast.b bVar = new com.fyber.inneractive.sdk.model.vast.b(new g(this.d, iD, iC), new d(iD, iC));
            bVar.a = str;
            ArrayList arrayList = fVar.c.c;
            if (arrayList != null) {
                List list2 = list;
                if (!arrayList.isEmpty()) {
                    if (list == null) {
                        list2 = list;
                        if (fVar.b != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(fVar);
                            list2 = arrayList2;
                        }
                    }
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            a0 a0Var = ((com.fyber.inneractive.sdk.model.vast.f) it.next()).b;
                            if (a0Var != null) {
                                a(bVar, a0Var);
                            }
                        }
                    }
                    a(bVar, fVar.c);
                    if (bVar.d.size() == 0) {
                        if (this.g.isEmpty()) {
                            throw new h("ErrorNoMediaFiles", "No media files exist after merge");
                        }
                        throw new h("ErrorNoCompatibleMediaFile", "No compatible media files after filtering");
                    }
                    ArrayList arrayList3 = new ArrayList(bVar.g);
                    Collections.sort(arrayList3, bVar.h);
                    int i = 0;
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList4 = this.j;
                        int size = arrayList4.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList4.get(i2);
                            i2++;
                            com.fyber.inneractive.sdk.model.vast.h hVar = (com.fyber.inneractive.sdk.model.vast.h) obj;
                            if (!hVar.a()) {
                                int size2 = arrayList3.size();
                                int i3 = 0;
                                while (i3 < size2) {
                                    Object obj2 = arrayList3.get(i3);
                                    i3++;
                                    com.fyber.inneractive.sdk.model.vast.c cVar = (com.fyber.inneractive.sdk.model.vast.c) obj2;
                                    ArrayList arrayList5 = hVar.h;
                                    if (arrayList5 != null) {
                                        int size3 = arrayList5.size();
                                        int i4 = 0;
                                        while (i4 < size3) {
                                            Object obj3 = arrayList5.get(i4);
                                            i4++;
                                            cVar.a(x.EVENT_CLICK, (String) obj3);
                                        }
                                    }
                                    String str2 = hVar.g;
                                    if (TextUtils.isEmpty(cVar.g)) {
                                        cVar.g = str2;
                                    }
                                    ArrayList arrayList6 = hVar.j;
                                    if (arrayList6 != null) {
                                        int size4 = arrayList6.size();
                                        int i5 = 0;
                                        while (i5 < size4) {
                                            Object obj4 = arrayList6.get(i5);
                                            i5++;
                                            w wVar = (w) obj4;
                                            x xVarA = x.a(wVar.a);
                                            String str3 = wVar.b;
                                            if (xVarA != null && str3 != null) {
                                                cVar.a(xVarA, str3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (IAlog.a == 2) {
                        IAlog.e("%sLogging merged model media files: ", "VastProcessor: ");
                        ArrayList arrayList7 = new ArrayList(bVar.d);
                        int size5 = arrayList7.size();
                        int i6 = 0;
                        int i7 = 0;
                        while (i7 < size5) {
                            Object obj5 = arrayList7.get(i7);
                            i7++;
                            IAlog.e("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i6), (r) obj5);
                            i6++;
                        }
                    }
                    if (IAlog.a == 2) {
                        IAlog.e("%sLogging merged model companion ads: ", "VastProcessor: ");
                        ArrayList arrayList8 = new ArrayList(bVar.g);
                        Collections.sort(arrayList8, bVar.h);
                        if (arrayList8.size() > 0) {
                            int size6 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size6) {
                                Object obj6 = arrayList8.get(i8);
                                i8++;
                                IAlog.e("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i), ((com.fyber.inneractive.sdk.model.vast.c) obj6).a());
                                i++;
                            }
                        } else {
                            IAlog.e("%sNo companion ads found!", "VastProcessor: ");
                        }
                    }
                    return bVar;
                }
            }
            throw new h("ErrorNoMediaFiles", "Empty inline with no creatives");
        }
        IAlog.a("%sno inline found", "VastProcessor: ");
        throw new h("ErrorNoMediaFiles", "Empty inline ad found");
    }

    public final void a(com.fyber.inneractive.sdk.model.vast.b bVar, com.fyber.inneractive.sdk.model.vast.h hVar, int i) throws b {
        ArrayList arrayList = hVar.h;
        int i2 = 0;
        if (arrayList.size() > 0) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String str = (String) obj;
                if (!i0.f(str)) {
                    oh3.a("Found non-secure click tracking url for companion. url: ", str);
                    return;
                }
            }
            if (i > 0) {
                this.i.add(hVar);
            }
        }
        String str2 = hVar.g;
        if (i0.f(str2)) {
            if (!hVar.a()) {
                if (this.j.contains(hVar)) {
                    return;
                }
                this.j.add(hVar);
                return;
            }
            Integer num = hVar.a;
            Integer num2 = hVar.b;
            if (num != null && num2 != null && num.intValue() >= 100 && num2.intValue() >= 100) {
                ArrayList arrayList2 = hVar.j;
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    w wVar = (w) obj2;
                    if (!i0.f(wVar.b)) {
                        oh3.a("Found non-secure tracking event: ", wVar);
                        return;
                    }
                }
                String str3 = hVar.c;
                l lVar = hVar.d;
                if (lVar != null) {
                    k kVarA = k.a(lVar.a);
                    if (kVarA != null) {
                        a(bVar, com.fyber.inneractive.sdk.model.vast.i.Static, i, num.intValue(), num2.intValue(), str3, str2, arrayList, arrayList2, lVar.b, kVarA);
                    } else {
                        throw new b("Found invalid creative type: " + lVar.a, 32);
                    }
                }
                String str4 = hVar.e;
                if (!TextUtils.isEmpty(str4)) {
                    if (i0.f(str4)) {
                        a(bVar, com.fyber.inneractive.sdk.model.vast.i.Iframe, i, num.intValue(), num2.intValue(), str3, str2, arrayList, arrayList2, str4, null);
                    } else {
                        oh3.a("Found non-secure iframe url: ", str4);
                        return;
                    }
                }
                String str5 = hVar.f;
                if (!TextUtils.isEmpty(str5)) {
                    a(bVar, com.fyber.inneractive.sdk.model.vast.i.Html, i, num.intValue(), num2.intValue(), str3, str2, arrayList, arrayList2, str5, null);
                }
                bVar.g.size();
                return;
            }
            throw new b("Incompatible size: " + num + "," + num2, 16);
        }
        oh3.a("Found non-secure click through url: ", str2);
    }

    public final void a(com.fyber.inneractive.sdk.model.vast.b bVar, com.fyber.inneractive.sdk.model.vast.i iVar, int i, int i2, int i3, String str, String str2, List list, List list2, String str3, k kVar) {
        com.fyber.inneractive.sdk.model.vast.h hVar;
        Integer num;
        Integer num2;
        com.fyber.inneractive.sdk.model.vast.c cVar = new com.fyber.inneractive.sdk.model.vast.c(iVar, i2, i3, str, i);
        cVar.g = str2;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                cVar.a(x.a(wVar.a), wVar.b);
            }
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                cVar.a(x.EVENT_CLICK, (String) it2.next());
            }
        }
        if (!this.i.isEmpty()) {
            if (cVar.h > 0) {
                hVar = (com.fyber.inneractive.sdk.model.vast.h) this.i.remove(r13.size() - 1);
            } else {
                hVar = null;
            }
            String str4 = cVar.e;
            ArrayList arrayList = this.i;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                com.fyber.inneractive.sdk.model.vast.h hVar2 = (com.fyber.inneractive.sdk.model.vast.h) obj;
                String str5 = hVar2.c;
                if ((str4 != null && str4.equals(str5)) || ((str5 == null && (num = hVar2.a) != null && cVar.c == num.intValue() && (num2 = hVar2.b) != null && cVar.d == num2.intValue()) || !hVar2.a())) {
                    ArrayList arrayList2 = hVar2.h;
                    if (arrayList2.size() > 0) {
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            String str6 = (String) obj2;
                            if (i0.f(str6)) {
                                cVar.a(x.EVENT_CLICK, str6);
                            }
                        }
                    }
                }
            }
            if (hVar != null) {
                this.i.add(hVar);
            }
        }
        cVar.f = str3;
        cVar.b = kVar;
        bVar.g.add(cVar);
        bVar.l.add(cVar);
    }
}
