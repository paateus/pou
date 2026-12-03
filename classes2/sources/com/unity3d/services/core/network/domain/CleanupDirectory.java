package com.unity3d.services.core.network.domain;

import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import defpackage.bn0;
import defpackage.bw;
import defpackage.ng0;
import defpackage.p82;
import defpackage.tv;
import defpackage.x82;
import defpackage.xx2;
import defpackage.yw;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CleanupDirectory {
    private final Logger logger;

    public CleanupDirectory(Logger logger) {
        logger.getClass();
        this.logger = logger;
    }

    public static lo1 a(lo1 lo1Var, File file) {
        lo1Var.getClass();
        file.getClass();
        return xx2.a(Long.valueOf(((Number) lo1Var.a()).longValue() - file.length()), bw.j0((List) lo1Var.b(), file));
    }

    public final void invoke(File file, int i, long j) {
        List list;
        file.getClass();
        if (!file.exists() || !file.isDirectory()) {
            this.logger.debug("Directory does not exist or is not a directory: " + file + ", nothing to clean up.");
            return;
        }
        Object obj = null;
        p82 p82VarK = x82.k(ng0.p(file, null, 1, null), CleanupDirectory$invoke$cachedFiles$1.INSTANCE);
        Iterator it = p82VarK.iterator();
        long length = 0;
        long length2 = 0;
        while (it.hasNext()) {
            length2 += ((File) it.next()).length();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : p82VarK) {
            if (((File) obj2).lastModified() + j < jCurrentTimeMillis) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        lo1 lo1Var = new lo1(arrayList, arrayList2);
        List list2 = (List) lo1Var.a();
        List list3 = (List) lo1Var.b();
        List list4 = list2;
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            length += ((File) it2.next()).length();
        }
        long j2 = length2 - length;
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            ((File) it3.next()).delete();
        }
        long j3 = i * 1048576;
        if (j2 > j3) {
            Iterator it4 = x82.p(x82.q(bw.M(list3), new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return yw.a(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                }
            }), xx2.a(Long.valueOf(j2), tv.l()), new bn0() { // from class: vt
                @Override // defpackage.bn0
                public final Object invoke(Object obj3, Object obj4) {
                    return CleanupDirectory.a((lo1) obj3, (File) obj4);
                }
            }).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next = it4.next();
                if (((Number) ((lo1) next).a()).longValue() <= j3) {
                    obj = next;
                    break;
                }
            }
            lo1 lo1Var2 = (lo1) obj;
            if (lo1Var2 != null && (list = (List) lo1Var2.b()) != null) {
                list3 = list;
            }
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                ((File) it5.next()).delete();
            }
        }
    }
}
