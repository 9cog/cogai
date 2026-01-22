package p3;
/* loaded from: classes.dex */
final class o {

    /* renamed from: a  reason: collision with root package name */
    private final Object f12548a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f12549b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f12550c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Object obj, Object obj2, Object obj3) {
        this.f12548a = obj;
        this.f12549b = obj2;
        this.f12550c = obj3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final IllegalArgumentException a() {
        String valueOf = String.valueOf(this.f12548a);
        String valueOf2 = String.valueOf(this.f12549b);
        String valueOf3 = String.valueOf(this.f12548a);
        String valueOf4 = String.valueOf(this.f12550c);
        return new IllegalArgumentException("Multiple entries with same key: " + valueOf + "=" + valueOf2 + " and " + valueOf3 + "=" + valueOf4);
    }
}
