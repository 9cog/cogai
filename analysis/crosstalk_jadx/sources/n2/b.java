package n2;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static final b f11861b = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final e f11862a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private e f11863a = null;

        a() {
        }

        public b a() {
            return new b(this.f11863a);
        }

        public a b(e eVar) {
            this.f11863a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f11862a = eVar;
    }

    public static a b() {
        return new a();
    }

    @h5.d(tag = 1)
    public e a() {
        return this.f11862a;
    }
}
