package y4;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16498a;

    /* loaded from: classes.dex */
    class a extends b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16499b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b bVar, String str) {
            super(bVar, null);
            this.f16499b = str;
        }

        @Override // y4.b
        public b b(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    private b(String str) {
        this.f16498a = (String) d.g(str);
    }

    private b(b bVar) {
        this.f16498a = bVar.f16498a;
    }

    /* synthetic */ b(b bVar, a aVar) {
        this(bVar);
    }

    public static b a(String str) {
        return new b(str);
    }

    public b b(String str) {
        d.g(str);
        return new a(this, str);
    }
}
