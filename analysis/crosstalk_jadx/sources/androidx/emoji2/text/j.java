package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.e;
import androidx.emoji2.text.j;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import v0.i;
/* loaded from: classes.dex */
public class j extends e.c {

    /* renamed from: j  reason: collision with root package name */
    private static final a f4099j = new a();

    /* loaded from: classes.dex */
    public static class a {
        public Typeface a(Context context, i.b bVar) {
            return v0.i.a(context, null, new i.b[]{bVar});
        }

        public i.a b(Context context, v0.g gVar) {
            return v0.i.b(context, null, gVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements e.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4100a;

        /* renamed from: b  reason: collision with root package name */
        private final v0.g f4101b;

        /* renamed from: c  reason: collision with root package name */
        private final a f4102c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f4103d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Handler f4104e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f4105f;

        /* renamed from: g  reason: collision with root package name */
        private ThreadPoolExecutor f4106g;

        /* renamed from: h  reason: collision with root package name */
        e.h f4107h;

        /* renamed from: i  reason: collision with root package name */
        private ContentObserver f4108i;

        /* renamed from: j  reason: collision with root package name */
        private Runnable f4109j;

        b(Context context, v0.g gVar, a aVar) {
            w0.h.l(context, "Context cannot be null");
            w0.h.l(gVar, "FontRequest cannot be null");
            this.f4100a = context.getApplicationContext();
            this.f4101b = gVar;
            this.f4102c = aVar;
        }

        private void b() {
            synchronized (this.f4103d) {
                this.f4107h = null;
                ContentObserver contentObserver = this.f4108i;
                if (contentObserver != null) {
                    this.f4102c.c(this.f4100a, contentObserver);
                    this.f4108i = null;
                }
                Handler handler = this.f4104e;
                if (handler != null) {
                    handler.removeCallbacks(this.f4109j);
                }
                this.f4104e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f4106g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f4105f = null;
                this.f4106g = null;
            }
        }

        private i.b e() {
            try {
                i.a b10 = this.f4102c.b(this.f4100a, this.f4101b);
                if (b10.c() == 0) {
                    i.b[] b11 = b10.b();
                    if (b11 == null || b11.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return b11[0];
                }
                throw new RuntimeException("fetchFonts failed (" + b10.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.e.g
        public void a(e.h hVar) {
            w0.h.l(hVar, "LoaderCallback cannot be null");
            synchronized (this.f4103d) {
                this.f4107h = hVar;
            }
            d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f4103d) {
                if (this.f4107h == null) {
                    return;
                }
                try {
                    i.b e10 = e();
                    int b10 = e10.b();
                    if (b10 == 2) {
                        synchronized (this.f4103d) {
                        }
                    }
                    if (b10 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + b10 + ")");
                    }
                    androidx.core.os.o.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                    Typeface a10 = this.f4102c.a(this.f4100a, e10);
                    ByteBuffer f10 = androidx.core.graphics.m.f(this.f4100a, null, e10.d());
                    if (f10 == null || a10 == null) {
                        throw new RuntimeException("Unable to open file.");
                    }
                    m b11 = m.b(a10, f10);
                    androidx.core.os.o.b();
                    synchronized (this.f4103d) {
                        e.h hVar = this.f4107h;
                        if (hVar != null) {
                            hVar.b(b11);
                        }
                    }
                    b();
                } catch (Throwable th) {
                    synchronized (this.f4103d) {
                        e.h hVar2 = this.f4107h;
                        if (hVar2 != null) {
                            hVar2.a(th);
                        }
                        b();
                    }
                }
            }
        }

        void d() {
            synchronized (this.f4103d) {
                if (this.f4107h == null) {
                    return;
                }
                if (this.f4105f == null) {
                    ThreadPoolExecutor b10 = androidx.emoji2.text.b.b("emojiCompat");
                    this.f4106g = b10;
                    this.f4105f = b10;
                }
                this.f4105f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.b.this.c();
                    }
                });
            }
        }

        public void f(Executor executor) {
            synchronized (this.f4103d) {
                this.f4105f = executor;
            }
        }
    }

    public j(Context context, v0.g gVar) {
        super(new b(context, gVar, f4099j));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
