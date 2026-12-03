package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.AdPlayer;
import defpackage.j03;
import defpackage.r10;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface EmbeddableAdPlayer extends AdPlayer {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static Object destroy(EmbeddableAdPlayer embeddableAdPlayer, r10 r10Var) {
            Object objDestroy = AdPlayer.DefaultImpls.destroy(embeddableAdPlayer, r10Var);
            return objDestroy == xz0.f() ? objDestroy : j03.a;
        }

        public static void show(EmbeddableAdPlayer embeddableAdPlayer, ShowOptions showOptions) {
            showOptions.getClass();
            AdPlayer.DefaultImpls.show(embeddableAdPlayer, showOptions);
        }
    }
}
