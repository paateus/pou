package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.EnumSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c {
    public final EnumSet a = EnumSet.noneOf(b.class);
    public final com.fyber.inneractive.sdk.renderers.g b;
    public boolean c;

    public c(com.fyber.inneractive.sdk.renderers.g gVar) {
        this.b = gVar;
    }

    public final void a(b bVar) {
        boolean zIsEmpty = this.a.isEmpty();
        boolean z = !zIsEmpty;
        if (z == this.c) {
            return;
        }
        this.c = z;
        if (zIsEmpty) {
            com.fyber.inneractive.sdk.renderers.p pVar = this.b.a;
            if (pVar.c instanceof InneractiveAdViewEventsListener) {
                IAlog.a("%sCalling external interface onAdCollapsed", IAlog.a(pVar));
                ((InneractiveAdViewEventsListener) pVar.c).onAdCollapsed(pVar.a);
                return;
            }
            return;
        }
        b bVar2 = b.MRAID_RESIZE;
        com.fyber.inneractive.sdk.renderers.g gVar = this.b;
        if (bVar == bVar2) {
            com.fyber.inneractive.sdk.renderers.p pVar2 = gVar.a;
            if (pVar2.c instanceof InneractiveAdViewEventsListener) {
                IAlog.a("%sCalling external interface onAdResized", IAlog.a(pVar2));
                ((InneractiveAdViewEventsListener) pVar2.c).onAdResized(pVar2.a);
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.renderers.p pVar3 = gVar.a;
        if (pVar3.c instanceof InneractiveAdViewEventsListener) {
            IAlog.a("%sCalling external interface onAdExpanded", IAlog.a(pVar3));
            ((InneractiveAdViewEventsListener) pVar3.c).onAdExpanded(pVar3.a);
        }
    }
}
