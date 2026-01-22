package i0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final i0.a f9654a;

    /* renamed from: b  reason: collision with root package name */
    private final d f9655b;

    /* renamed from: c  reason: collision with root package name */
    private final b f9656c;

    /* renamed from: d  reason: collision with root package name */
    private final int f9657d;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private i0.a f9658a;

        /* renamed from: b  reason: collision with root package name */
        private d f9659b;

        /* renamed from: c  reason: collision with root package name */
        private b f9660c;

        /* renamed from: d  reason: collision with root package name */
        private int f9661d;

        public a() {
            this.f9658a = i0.a.f9650c;
            this.f9659b = null;
            this.f9660c = null;
            this.f9661d = 0;
        }

        private a(c cVar) {
            this.f9658a = i0.a.f9650c;
            this.f9659b = null;
            this.f9660c = null;
            this.f9661d = 0;
            this.f9658a = cVar.b();
            this.f9659b = cVar.d();
            this.f9660c = cVar.c();
            this.f9661d = cVar.a();
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f9658a, this.f9659b, this.f9660c, this.f9661d);
        }

        public a c(int i10) {
            this.f9661d = i10;
            return this;
        }

        public a d(i0.a aVar) {
            this.f9658a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f9660c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f9659b = dVar;
            return this;
        }
    }

    c(i0.a aVar, d dVar, b bVar, int i10) {
        this.f9654a = aVar;
        this.f9655b = dVar;
        this.f9656c = bVar;
        this.f9657d = i10;
    }

    public int a() {
        return this.f9657d;
    }

    public i0.a b() {
        return this.f9654a;
    }

    public b c() {
        return this.f9656c;
    }

    public d d() {
        return this.f9655b;
    }
}
