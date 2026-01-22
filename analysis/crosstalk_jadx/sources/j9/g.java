package j9;

import android.os.Handler;
import android.os.Looper;
import g9.l;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public abstract class g<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f11013a = "NotificationThread";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g f11014e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Handler f11015f;

        /* renamed from: j9.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0154a implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Object f11017e;

            RunnableC0154a(Object obj) {
                this.f11017e = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        g.this.h(a.this.f11014e.e(this.f11017e), null);
                    } catch (b9.a e10) {
                        e10.printStackTrace();
                    }
                } catch (b9.a e11) {
                    g.this.h(null, e11);
                } catch (Exception e12) {
                    g.this.h(null, b9.b.e().b("NotificationThread", "NOTIFICATION_THREAD_EXCEPTION", "unexpectedError", e12));
                }
            }
        }

        a(g gVar, Handler handler) {
            this.f11014e = gVar;
            this.f11015f = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        this.f11015f.post(new RunnableC0154a(this.f11014e.a()));
                    } catch (b9.a e10) {
                        g.this.h(null, e10);
                    }
                } catch (Exception e11) {
                    g.this.h(null, b9.b.e().b("NotificationThread", "NOTIFICATION_THREAD_EXCEPTION", "unexpectedError", e11));
                }
            } catch (b9.a e12) {
                e12.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g f11019e;

        b(g gVar) {
            this.f11019e = gVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    g.this.h(this.f11019e.e(this.f11019e.a()), null);
                } catch (b9.a e10) {
                    e10.printStackTrace();
                }
            } catch (b9.a e11) {
                g.this.h(null, e11);
            } catch (Exception e12) {
                g.this.h(null, b9.b.e().b("NotificationThread", "NOTIFICATION_THREAD_EXCEPTION", "unexpectedError", e12));
            }
        }
    }

    private boolean d(l lVar) {
        k9.b k10 = k9.b.k();
        me.carda.awesome_notifications.core.enumerators.g gVar = me.carda.awesome_notifications.core.enumerators.g.Network;
        return gVar == k10.b(lVar.f9105k.f9085y) || gVar == k10.b(lVar.f9105k.f9083w);
    }

    private void f() {
        Executors.newSingleThreadExecutor().execute(new a(this, new Handler(Looper.getMainLooper())));
    }

    private void g() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new b(this));
            return;
        }
        try {
            try {
                try {
                    h(e(a()), null);
                } catch (Exception e10) {
                    h(null, b9.b.e().b("NotificationThread", "NOTIFICATION_THREAD_EXCEPTION", "unexpectedError", e10));
                }
            } catch (b9.a e11) {
                h(null, e11);
            }
        } catch (b9.a e12) {
            e12.printStackTrace();
        }
    }

    protected abstract T a();

    public void b() {
        f();
    }

    public void c(l lVar) {
        if (d(lVar)) {
            f();
        } else {
            g();
        }
    }

    protected abstract T e(T t9);

    protected abstract void h(T t9, b9.a aVar);
}
