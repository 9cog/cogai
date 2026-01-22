package k2;
/* loaded from: classes.dex */
public final class a implements f5.a {

    /* renamed from: a  reason: collision with root package name */
    public static final f5.a f11088a = new a();

    /* renamed from: k2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0156a implements e5.d<n2.a> {

        /* renamed from: a  reason: collision with root package name */
        static final C0156a f11089a = new C0156a();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11090b = e5.c.a("window").b(h5.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final e5.c f11091c = e5.c.a("logSourceMetrics").b(h5.a.b().c(2).a()).a();

        /* renamed from: d  reason: collision with root package name */
        private static final e5.c f11092d = e5.c.a("globalMetrics").b(h5.a.b().c(3).a()).a();

        /* renamed from: e  reason: collision with root package name */
        private static final e5.c f11093e = e5.c.a("appNamespace").b(h5.a.b().c(4).a()).a();

        private C0156a() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.a aVar, e5.e eVar) {
            eVar.b(f11090b, aVar.d());
            eVar.b(f11091c, aVar.c());
            eVar.b(f11092d, aVar.b());
            eVar.b(f11093e, aVar.a());
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements e5.d<n2.b> {

        /* renamed from: a  reason: collision with root package name */
        static final b f11094a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11095b = e5.c.a("storageMetrics").b(h5.a.b().c(1).a()).a();

        private b() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.b bVar, e5.e eVar) {
            eVar.b(f11095b, bVar.a());
        }
    }

    /* loaded from: classes.dex */
    private static final class c implements e5.d<n2.c> {

        /* renamed from: a  reason: collision with root package name */
        static final c f11096a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11097b = e5.c.a("eventsDroppedCount").b(h5.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final e5.c f11098c = e5.c.a("reason").b(h5.a.b().c(3).a()).a();

        private c() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.c cVar, e5.e eVar) {
            eVar.a(f11097b, cVar.a());
            eVar.b(f11098c, cVar.b());
        }
    }

    /* loaded from: classes.dex */
    private static final class d implements e5.d<n2.d> {

        /* renamed from: a  reason: collision with root package name */
        static final d f11099a = new d();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11100b = e5.c.a("logSource").b(h5.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final e5.c f11101c = e5.c.a("logEventDropped").b(h5.a.b().c(2).a()).a();

        private d() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.d dVar, e5.e eVar) {
            eVar.b(f11100b, dVar.b());
            eVar.b(f11101c, dVar.a());
        }
    }

    /* loaded from: classes.dex */
    private static final class e implements e5.d<l> {

        /* renamed from: a  reason: collision with root package name */
        static final e f11102a = new e();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11103b = e5.c.d("clientMetrics");

        private e() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(l lVar, e5.e eVar) {
            eVar.b(f11103b, lVar.b());
        }
    }

    /* loaded from: classes.dex */
    private static final class f implements e5.d<n2.e> {

        /* renamed from: a  reason: collision with root package name */
        static final f f11104a = new f();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11105b = e5.c.a("currentCacheSizeBytes").b(h5.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final e5.c f11106c = e5.c.a("maxCacheSizeBytes").b(h5.a.b().c(2).a()).a();

        private f() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.e eVar, e5.e eVar2) {
            eVar2.a(f11105b, eVar.a());
            eVar2.a(f11106c, eVar.b());
        }
    }

    /* loaded from: classes.dex */
    private static final class g implements e5.d<n2.f> {

        /* renamed from: a  reason: collision with root package name */
        static final g f11107a = new g();

        /* renamed from: b  reason: collision with root package name */
        private static final e5.c f11108b = e5.c.a("startMs").b(h5.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final e5.c f11109c = e5.c.a("endMs").b(h5.a.b().c(2).a()).a();

        private g() {
        }

        @Override // e5.d
        /* renamed from: b */
        public void a(n2.f fVar, e5.e eVar) {
            eVar.a(f11108b, fVar.b());
            eVar.a(f11109c, fVar.a());
        }
    }

    private a() {
    }

    @Override // f5.a
    public void a(f5.b<?> bVar) {
        bVar.a(l.class, e.f11102a);
        bVar.a(n2.a.class, C0156a.f11089a);
        bVar.a(n2.f.class, g.f11107a);
        bVar.a(n2.d.class, d.f11099a);
        bVar.a(n2.c.class, c.f11096a);
        bVar.a(n2.b.class, b.f11094a);
        bVar.a(n2.e.class, f.f11104a);
    }
}
