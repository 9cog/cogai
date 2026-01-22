package q3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class x2 implements e5.g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f13906a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13907b = false;

    /* renamed from: c  reason: collision with root package name */
    private e5.c f13908c;

    /* renamed from: d  reason: collision with root package name */
    private final t2 f13909d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x2(t2 t2Var) {
        this.f13909d = t2Var;
    }

    private final void b() {
        if (this.f13906a) {
            throw new e5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f13906a = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(e5.c cVar, boolean z9) {
        this.f13906a = false;
        this.f13908c = cVar;
        this.f13907b = z9;
    }

    @Override // e5.g
    public final e5.g c(String str) {
        b();
        this.f13909d.e(this.f13908c, str, this.f13907b);
        return this;
    }

    @Override // e5.g
    public final e5.g d(boolean z9) {
        b();
        this.f13909d.f(this.f13908c, z9 ? 1 : 0, this.f13907b);
        return this;
    }
}
