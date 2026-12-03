package androidx.emoji2.text;

import android.content.Context;
import androidx.emoji2.text.c;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ax2;
import defpackage.dy;
import defpackage.e91;
import defpackage.h50;
import defpackage.pi;
import defpackage.sy0;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class EmojiCompatInitializer implements sy0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends c.AbstractC0012c {
        public a(Context context) {
            super(new b(context));
            b(1);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b implements c.h {
        public final Context a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a extends c.i {
            public final /* synthetic */ c.i a;
            public final /* synthetic */ ThreadPoolExecutor b;

            public a(c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.a = iVar;
                this.b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.c.i
            public void a(Throwable th) {
                try {
                    this.a.a(th);
                } finally {
                    this.b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.c.i
            public void b(f fVar) {
                try {
                    this.a.b(fVar);
                } finally {
                    this.b.shutdown();
                }
            }
        }

        public b(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.c.h
        public void a(final c.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorB = dy.b("EmojiCompatInitializer");
            threadPoolExecutorB.execute(new Runnable() { // from class: fb0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(iVar, threadPoolExecutorB);
                }
            });
        }

        public void c(c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                e eVarA = androidx.emoji2.text.a.a(this.a);
                if (eVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                eVarA.c(threadPoolExecutor);
                eVarA.a().a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th) {
                iVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                ax2.a("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.c.i()) {
                    androidx.emoji2.text.c.c().l();
                }
            } finally {
                ax2.b();
            }
        }
    }

    @Override // defpackage.sy0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean create(Context context) {
        androidx.emoji2.text.c.h(new a(context));
        b(context);
        return Boolean.TRUE;
    }

    public void b(Context context) {
        final androidx.lifecycle.d lifecycle = ((e91) pi.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new h50() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // defpackage.h50
            public void e(e91 e91Var) {
                EmojiCompatInitializer.this.c();
                lifecycle.d(this);
            }
        });
    }

    public void c() {
        dy.c().postDelayed(new c(), 500L);
    }

    @Override // defpackage.sy0
    public List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
