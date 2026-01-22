package z2;
/* loaded from: classes.dex */
public final class n extends UnsupportedOperationException {

    /* renamed from: e  reason: collision with root package name */
    private final y2.c f16789e;

    public n(y2.c cVar) {
        this.f16789e = cVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f16789e));
    }
}
