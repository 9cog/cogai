package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
class b {

    /* renamed from: e  reason: collision with root package name */
    private static b f7890e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f7891a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f7892b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c  reason: collision with root package name */
    private c f7893c;

    /* renamed from: d  reason: collision with root package name */
    private c f7894d;

    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0097b {
        void a();

        void b(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<InterfaceC0097b> f7896a;

        /* renamed from: b  reason: collision with root package name */
        int f7897b;

        /* renamed from: c  reason: collision with root package name */
        boolean f7898c;

        boolean a(InterfaceC0097b interfaceC0097b) {
            return interfaceC0097b != null && this.f7896a.get() == interfaceC0097b;
        }
    }

    private b() {
    }

    private boolean a(c cVar, int i10) {
        InterfaceC0097b interfaceC0097b = cVar.f7896a.get();
        if (interfaceC0097b != null) {
            this.f7892b.removeCallbacksAndMessages(cVar);
            interfaceC0097b.b(i10);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b c() {
        if (f7890e == null) {
            f7890e = new b();
        }
        return f7890e;
    }

    private boolean f(InterfaceC0097b interfaceC0097b) {
        c cVar = this.f7893c;
        return cVar != null && cVar.a(interfaceC0097b);
    }

    private boolean g(InterfaceC0097b interfaceC0097b) {
        c cVar = this.f7894d;
        return cVar != null && cVar.a(interfaceC0097b);
    }

    private void l(c cVar) {
        int i10 = cVar.f7897b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.f7892b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f7892b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    private void m() {
        c cVar = this.f7894d;
        if (cVar != null) {
            this.f7893c = cVar;
            this.f7894d = null;
            InterfaceC0097b interfaceC0097b = cVar.f7896a.get();
            if (interfaceC0097b != null) {
                interfaceC0097b.a();
            } else {
                this.f7893c = null;
            }
        }
    }

    public void b(InterfaceC0097b interfaceC0097b, int i10) {
        c cVar;
        synchronized (this.f7891a) {
            if (f(interfaceC0097b)) {
                cVar = this.f7893c;
            } else if (g(interfaceC0097b)) {
                cVar = this.f7894d;
            }
            a(cVar, i10);
        }
    }

    void d(c cVar) {
        synchronized (this.f7891a) {
            if (this.f7893c == cVar || this.f7894d == cVar) {
                a(cVar, 2);
            }
        }
    }

    public boolean e(InterfaceC0097b interfaceC0097b) {
        boolean z9;
        synchronized (this.f7891a) {
            z9 = f(interfaceC0097b) || g(interfaceC0097b);
        }
        return z9;
    }

    public void h(InterfaceC0097b interfaceC0097b) {
        synchronized (this.f7891a) {
            if (f(interfaceC0097b)) {
                this.f7893c = null;
                if (this.f7894d != null) {
                    m();
                }
            }
        }
    }

    public void i(InterfaceC0097b interfaceC0097b) {
        synchronized (this.f7891a) {
            if (f(interfaceC0097b)) {
                l(this.f7893c);
            }
        }
    }

    public void j(InterfaceC0097b interfaceC0097b) {
        synchronized (this.f7891a) {
            if (f(interfaceC0097b)) {
                c cVar = this.f7893c;
                if (!cVar.f7898c) {
                    cVar.f7898c = true;
                    this.f7892b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void k(InterfaceC0097b interfaceC0097b) {
        synchronized (this.f7891a) {
            if (f(interfaceC0097b)) {
                c cVar = this.f7893c;
                if (cVar.f7898c) {
                    cVar.f7898c = false;
                    l(cVar);
                }
            }
        }
    }
}
