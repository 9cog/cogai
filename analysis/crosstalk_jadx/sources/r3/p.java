package r3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p implements e5.g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f14633a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f14634b = false;

    /* renamed from: c  reason: collision with root package name */
    private e5.c f14635c;

    /* renamed from: d  reason: collision with root package name */
    private final l f14636d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(l lVar) {
        this.f14636d = lVar;
    }

    private final void b() {
        if (this.f14633a) {
            throw new e5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f14633a = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(e5.c cVar, boolean z9) {
        this.f14633a = false;
        this.f14635c = cVar;
        this.f14634b = z9;
    }

    @Override // e5.g
    public final e5.g c(String str) {
        b();
        this.f14636d.e(this.f14635c, str, this.f14634b);
        return this;
    }

    @Override // e5.g
    public final e5.g d(boolean z9) {
        b();
        this.f14636d.f(this.f14635c, z9 ? 1 : 0, this.f14634b);
        return this;
    }
}
