package h5;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i implements e5.g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f9609a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9610b = false;

    /* renamed from: c  reason: collision with root package name */
    private e5.c f9611c;

    /* renamed from: d  reason: collision with root package name */
    private final f f9612d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(f fVar) {
        this.f9612d = fVar;
    }

    private void a() {
        if (this.f9609a) {
            throw new e5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f9609a = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(e5.c cVar, boolean z9) {
        this.f9609a = false;
        this.f9611c = cVar;
        this.f9610b = z9;
    }

    @Override // e5.g
    public e5.g c(String str) {
        a();
        this.f9612d.f(this.f9611c, str, this.f9610b);
        return this;
    }

    @Override // e5.g
    public e5.g d(boolean z9) {
        a();
        this.f9612d.k(this.f9611c, z9, this.f9610b);
        return this;
    }
}
