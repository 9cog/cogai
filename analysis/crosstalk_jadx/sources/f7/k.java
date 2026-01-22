package f7;

import f7.c;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private final f7.c f8865a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8866b;

    /* renamed from: c  reason: collision with root package name */
    private final l f8867c;

    /* renamed from: d  reason: collision with root package name */
    private final c.InterfaceC0125c f8868d;

    /* loaded from: classes.dex */
    private final class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private final c f8869a;

        /* renamed from: f7.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0127a implements d {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c.b f8871a;

            C0127a(c.b bVar) {
                this.f8871a = bVar;
            }

            @Override // f7.k.d
            public void error(String str, String str2, Object obj) {
                this.f8871a.a(k.this.f8867c.e(str, str2, obj));
            }

            @Override // f7.k.d
            public void notImplemented() {
                this.f8871a.a(null);
            }

            @Override // f7.k.d
            public void success(Object obj) {
                this.f8871a.a(k.this.f8867c.b(obj));
            }
        }

        a(c cVar) {
            this.f8869a = cVar;
        }

        @Override // f7.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            try {
                this.f8869a.onMethodCall(k.this.f8867c.a(byteBuffer), new C0127a(bVar));
            } catch (RuntimeException e10) {
                r6.b.c("MethodChannel#" + k.this.f8866b, "Failed to handle method call", e10);
                bVar.a(k.this.f8867c.c("error", e10.getMessage(), null, r6.b.d(e10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private final d f8873a;

        b(d dVar) {
            this.f8873a = dVar;
        }

        @Override // f7.c.b
        public void a(ByteBuffer byteBuffer) {
            try {
                if (byteBuffer == null) {
                    this.f8873a.notImplemented();
                } else {
                    try {
                        this.f8873a.success(k.this.f8867c.f(byteBuffer));
                    } catch (e e10) {
                        this.f8873a.error(e10.f8859e, e10.getMessage(), e10.f8860f);
                    }
                }
            } catch (RuntimeException e11) {
                r6.b.c("MethodChannel#" + k.this.f8866b, "Failed to handle method call result", e11);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void onMethodCall(j jVar, d dVar);
    }

    /* loaded from: classes.dex */
    public interface d {
        void error(String str, String str2, Object obj);

        void notImplemented();

        void success(Object obj);
    }

    public k(f7.c cVar, String str) {
        this(cVar, str, s.f8878b);
    }

    public k(f7.c cVar, String str, l lVar) {
        this(cVar, str, lVar, null);
    }

    public k(f7.c cVar, String str, l lVar, c.InterfaceC0125c interfaceC0125c) {
        this.f8865a = cVar;
        this.f8866b = str;
        this.f8867c = lVar;
        this.f8868d = interfaceC0125c;
    }

    public void c(String str, Object obj) {
        d(str, obj, null);
    }

    public void d(String str, Object obj, d dVar) {
        this.f8865a.d(this.f8866b, this.f8867c.d(new j(str, obj)), dVar == null ? null : new b(dVar));
    }

    public void e(c cVar) {
        if (this.f8868d != null) {
            this.f8865a.h(this.f8866b, cVar != null ? new a(cVar) : null, this.f8868d);
        } else {
            this.f8865a.i(this.f8866b, cVar != null ? new a(cVar) : null);
        }
    }
}
