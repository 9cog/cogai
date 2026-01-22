package f7;

import f7.c;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final f7.c f8839a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8840b;

    /* renamed from: c  reason: collision with root package name */
    private final i<T> f8841c;

    /* renamed from: d  reason: collision with root package name */
    private final c.InterfaceC0125c f8842d;

    /* loaded from: classes.dex */
    private final class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f8843a;

        /* renamed from: f7.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0124a implements e<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c.b f8845a;

            C0124a(c.b bVar) {
                this.f8845a = bVar;
            }

            @Override // f7.a.e
            public void a(T t9) {
                this.f8845a.a(a.this.f8841c.a(t9));
            }
        }

        private b(d<T> dVar) {
            this.f8843a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // f7.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            try {
                this.f8843a.a(a.this.f8841c.b(byteBuffer), new C0124a(bVar));
            } catch (RuntimeException e10) {
                r6.b.c("BasicMessageChannel#" + a.this.f8840b, "Failed to handle message", e10);
                bVar.a(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private final e<T> f8847a;

        private c(e<T> eVar) {
            this.f8847a = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // f7.c.b
        public void a(ByteBuffer byteBuffer) {
            try {
                this.f8847a.a(a.this.f8841c.b(byteBuffer));
            } catch (RuntimeException e10) {
                r6.b.c("BasicMessageChannel#" + a.this.f8840b, "Failed to handle message reply", e10);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d<T> {
        void a(T t9, e<T> eVar);
    }

    /* loaded from: classes.dex */
    public interface e<T> {
        void a(T t9);
    }

    public a(f7.c cVar, String str, i<T> iVar) {
        this(cVar, str, iVar, null);
    }

    public a(f7.c cVar, String str, i<T> iVar, c.InterfaceC0125c interfaceC0125c) {
        this.f8839a = cVar;
        this.f8840b = str;
        this.f8841c = iVar;
        this.f8842d = interfaceC0125c;
    }

    public void c(T t9) {
        d(t9, null);
    }

    public void d(T t9, e<T> eVar) {
        this.f8839a.d(this.f8840b, this.f8841c.a(t9), eVar != null ? new c(eVar) : null);
    }

    public void e(d<T> dVar) {
        if (this.f8842d != null) {
            this.f8839a.h(this.f8840b, dVar != null ? new b(dVar) : null, this.f8842d);
        } else {
            this.f8839a.i(this.f8840b, dVar != null ? new b(dVar) : null);
        }
    }
}
