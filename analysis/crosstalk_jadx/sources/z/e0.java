package z;

import android.graphics.Bitmap;
import androidx.camera.core.impl.b2;
import androidx.camera.core.n;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import z.e0;
import z.h;
import z.p;
import z.t;
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    final Executor f16532a;

    /* renamed from: b  reason: collision with root package name */
    final h0.z f16533b;

    /* renamed from: c  reason: collision with root package name */
    private a f16534c;

    /* renamed from: d  reason: collision with root package name */
    private h0.b0<b, h0.c0<androidx.camera.core.o>> f16535d;

    /* renamed from: e  reason: collision with root package name */
    private h0.b0<p.a, h0.c0<byte[]>> f16536e;

    /* renamed from: f  reason: collision with root package name */
    private h0.b0<h.a, h0.c0<byte[]>> f16537f;

    /* renamed from: g  reason: collision with root package name */
    private h0.b0<t.a, n.h> f16538g;

    /* renamed from: h  reason: collision with root package name */
    private h0.b0<h0.c0<byte[]>, h0.c0<Bitmap>> f16539h;

    /* renamed from: i  reason: collision with root package name */
    private h0.b0<h0.c0<androidx.camera.core.o>, androidx.camera.core.o> f16540i;

    /* renamed from: j  reason: collision with root package name */
    private h0.b0<h0.c0<byte[]>, h0.c0<androidx.camera.core.o>> f16541j;

    /* renamed from: k  reason: collision with root package name */
    private h0.b0<h0.c0<Bitmap>, h0.c0<Bitmap>> f16542k;

    /* renamed from: l  reason: collision with root package name */
    private final b2 f16543l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f16544m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static a d(int i10, int i11) {
            return new f(new h0.v(), i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract h0.v<b> a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static b c(f0 f0Var, androidx.camera.core.o oVar) {
            return new g(f0Var, oVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract androidx.camera.core.o a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract f0 b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(Executor executor, h0.z zVar) {
        this(executor, zVar, e0.b.b());
    }

    e0(Executor executor, h0.z zVar, b2 b2Var) {
        this.f16532a = e0.b.a(e0.g.class) != null ? a0.a.f(executor) : executor;
        this.f16533b = zVar;
        this.f16543l = b2Var;
        this.f16544m = b2Var.a(e0.e.class);
    }

    private h0.c0<byte[]> f(h0.c0<byte[]> c0Var, int i10) {
        w0.h.m(c0Var.e() == 256);
        h0.c0<Bitmap> apply = this.f16539h.apply(c0Var);
        h0.b0<h0.c0<Bitmap>, h0.c0<Bitmap>> b0Var = this.f16542k;
        if (b0Var != null) {
            apply = b0Var.apply(apply);
        }
        return this.f16537f.apply(h.a.c(apply, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(final b bVar) {
        if (bVar.b().i()) {
            return;
        }
        this.f16532a.execute(new Runnable() { // from class: z.a0
            @Override // java.lang.Runnable
            public final void run() {
                e0.this.j(bVar);
            }
        });
    }

    private static void p(final f0 f0Var, final x.j0 j0Var) {
        a0.a.d().execute(new Runnable() { // from class: z.d0
            @Override // java.lang.Runnable
            public final void run() {
                f0.this.o(j0Var);
            }
        });
    }

    androidx.camera.core.o l(b bVar) {
        f0 b10 = bVar.b();
        h0.c0<androidx.camera.core.o> apply = this.f16535d.apply(bVar);
        if ((apply.e() == 35 || this.f16542k != null || this.f16544m) && this.f16534c.c() == 256) {
            h0.c0<byte[]> apply2 = this.f16536e.apply(p.a.c(apply, b10.c()));
            if (this.f16542k != null) {
                apply2 = f(apply2, b10.c());
            }
            apply = this.f16541j.apply(apply2);
        }
        return this.f16540i.apply(apply);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void j(b bVar) {
        x.j0 j0Var;
        ScheduledExecutorService d10;
        Runnable runnable;
        final f0 b10 = bVar.b();
        try {
            if (bVar.b().j()) {
                final androidx.camera.core.o l10 = l(bVar);
                d10 = a0.a.d();
                runnable = new Runnable() { // from class: z.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.this.m(l10);
                    }
                };
            } else {
                final n.h n10 = n(bVar);
                d10 = a0.a.d();
                runnable = new Runnable() { // from class: z.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        f0.this.l(n10);
                    }
                };
            }
            d10.execute(runnable);
        } catch (OutOfMemoryError e10) {
            j0Var = new x.j0(0, "Processing failed due to low memory.", e10);
            p(b10, j0Var);
        } catch (RuntimeException e11) {
            j0Var = new x.j0(0, "Processing failed.", e11);
            p(b10, j0Var);
        } catch (x.j0 e12) {
            p(b10, e12);
        }
    }

    n.h n(b bVar) {
        w0.h.b(this.f16534c.c() == 256, String.format("On-disk capture only support JPEG output format. Output format: %s", Integer.valueOf(this.f16534c.c())));
        f0 b10 = bVar.b();
        h0.c0<byte[]> apply = this.f16536e.apply(p.a.c(this.f16535d.apply(bVar), b10.c()));
        if (apply.i() || this.f16542k != null) {
            apply = f(apply, b10.c());
        }
        h0.b0<t.a, n.h> b0Var = this.f16538g;
        n.g d10 = b10.d();
        Objects.requireNonNull(d10);
        return b0Var.apply(t.a.c(apply, d10));
    }

    public void o() {
    }

    public Void q(a aVar) {
        this.f16534c = aVar;
        aVar.a().a(new w0.a() { // from class: z.z
            @Override // w0.a
            public final void accept(Object obj) {
                e0.this.k((e0.b) obj);
            }
        });
        this.f16535d = new y();
        this.f16536e = new p(this.f16543l);
        this.f16539h = new s();
        this.f16537f = new h();
        this.f16538g = new t();
        this.f16540i = new v();
        if (aVar.b() == 35 || this.f16533b != null || this.f16544m) {
            this.f16541j = new u();
        }
        h0.z zVar = this.f16533b;
        if (zVar != null) {
            this.f16542k = new i(zVar);
            return null;
        }
        return null;
    }
}
