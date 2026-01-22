package k2;
/* loaded from: classes.dex */
final class r<T> implements i2.f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final o f11161a;

    /* renamed from: b  reason: collision with root package name */
    private final String f11162b;

    /* renamed from: c  reason: collision with root package name */
    private final i2.b f11163c;

    /* renamed from: d  reason: collision with root package name */
    private final i2.e<T, byte[]> f11164d;

    /* renamed from: e  reason: collision with root package name */
    private final s f11165e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(o oVar, String str, i2.b bVar, i2.e<T, byte[]> eVar, s sVar) {
        this.f11161a = oVar;
        this.f11162b = str;
        this.f11163c = bVar;
        this.f11164d = eVar;
        this.f11165e = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Exception exc) {
    }

    @Override // i2.f
    public void a(i2.c<T> cVar) {
        d(cVar, new i2.h() { // from class: k2.q
            @Override // i2.h
            public final void a(Exception exc) {
                r.c(exc);
            }
        });
    }

    public void d(i2.c<T> cVar, i2.h hVar) {
        this.f11165e.a(n.a().e(this.f11161a).c(cVar).f(this.f11162b).d(this.f11164d).b(this.f11163c).a(), hVar);
    }
}
