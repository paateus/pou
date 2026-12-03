package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.y1;
import java.util.ArrayList;
import org.w3c.dom.Node;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u {
    public String a;
    public ArrayList b;

    public static u a(Node node) {
        f fVar;
        u uVar = new u();
        uVar.a = y1.b(node, "version");
        ArrayList arrayListC = y1.c(node, "Ad");
        if (!arrayListC.isEmpty()) {
            uVar.b = new ArrayList();
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                Node node2 = (Node) obj;
                if (node2 == null) {
                    fVar = null;
                } else {
                    f fVar2 = new f();
                    fVar2.a = y1.b(node2, "id");
                    Node nodeD = y1.d(node2, "Wrapper");
                    if (nodeD != null) {
                        fVar2.b = a0.c(nodeD);
                    }
                    Node nodeD2 = y1.d(node2, "InLine");
                    if (nodeD2 != null) {
                        fVar2.c = p.c(nodeD2);
                    }
                    fVar = fVar2;
                }
                uVar.b.add(fVar);
            }
        }
        return uVar;
    }

    public final String toString() {
        return "Vast: version - " + this.a + "\nAds: ";
    }
}
