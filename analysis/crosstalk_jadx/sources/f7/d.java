package f7;

import f7.c;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final f7.c f8850a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8851b;

    /* renamed from: c  reason: collision with root package name */
    private final l f8852c;

    /* renamed from: d  reason: collision with root package name */
    private final c.InterfaceC0125c f8853d;

    /* loaded from: classes.dex */
    public interface b {
        void error(String str, String str2, Object obj);

        void success(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private final InterfaceC0126d f8854a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicReference<b> f8855b = new AtomicReference<>(null);

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public final class a implements b {

            /* renamed from: a  reason: collision with root package name */
            final AtomicBoolean f8857a;

            private a() {
                this.f8857a = new AtomicBoolean(false);
            }

            @Override // f7.d.b
            public void error(String str, String str2, Object obj) {
                if (this.f8857a.get() || c.this.f8855b.get() != this) {
                    return;
                }
                d.this.f8850a.e(d.this.f8851b, d.this.f8852c.e(str, str2, obj));
            }

            @Override // f7.d.b
            public void success(Object obj) {
                if (this.f8857a.get() || c.this.f8855b.get() != this) {
                    return;
                }
                d.this.f8850a.e(d.this.f8851b, d.this.f8852c.b(obj));
            }
        }

        c(InterfaceC0126d interfaceC0126d) {
            this.f8854a = interfaceC0126d;
        }

        private void c(Object obj, c.b bVar) {
            ByteBuffer e10;
            if (this.f8855b.getAndSet(null) != null) {
                try {
                    this.f8854a.a(obj);
                    bVar.a(d.this.f8852c.b(null));
                    return;
                } catch (RuntimeException e11) {
                    r6.b.c("EventChannel#" + d.this.f8851b, "Failed to close event stream", e11);
                    e10 = d.this.f8852c.e("error", e11.getMessage(), null);
                }
            } else {
                e10 = d.this.f8852c.e("error", "No active stream to cancel", null);
            }
            bVar.a(e10);
        }

        private void d(Object obj, c.b bVar) {
            a aVar = new a();
            if (this.f8855b.getAndSet(aVar) != null) {
                try {
                    this.f8854a.a(null);
                } catch (RuntimeException e10) {
                    r6.b.c("EventChannel#" + d.this.f8851b, "Failed to close existing event stream", e10);
                }
            }
            try {
                this.f8854a.b(obj, aVar);
                bVar.a(d.this.f8852c.b(null));
            } catch (RuntimeException e11) {
                this.f8855b.set(null);
                r6.b.c("EventChannel#" + d.this.f8851b, "Failed to open event stream", e11);
                bVar.a(d.this.f8852c.e("error", e11.getMessage(), null));
            }
        }

        @Override // f7.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            j a10 = d.this.f8852c.a(byteBuffer);
            if (a10.f8863a.equals("listen")) {
                d(a10.f8864b, bVar);
            } else if (a10.f8863a.equals("cancel")) {
                c(a10.f8864b, bVar);
            } else {
                bVar.a(null);
            }
        }
    }

    /* renamed from: f7.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0126d {
        void a(Object obj);

        void b(Object obj, b bVar);
    }

    public d(f7.c cVar, String str) {
        this(cVar, str, s.f8878b);
    }

    public d(f7.c cVar, String str, l lVar) {
        this(cVar, str, lVar, null);
    }

    public d(f7.c cVar, String str, l lVar, c.InterfaceC0125c interfaceC0125c) {
        this.f8850a = cVar;
        this.f8851b = str;
        this.f8852c = lVar;
        this.f8853d = interfaceC0125c;
    }

    public void d(InterfaceC0126d interfaceC0126d) {
        if (this.f8853d != null) {
            this.f8850a.h(this.f8851b, interfaceC0126d != null ? new c(interfaceC0126d) : null, this.f8853d);
        } else {
            this.f8850a.i(this.f8851b, interfaceC0126d != null ? new c(interfaceC0126d) : null);
        }
    }
}
