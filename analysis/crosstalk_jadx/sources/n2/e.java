package n2;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    private static final e f11874c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f11875a;

    /* renamed from: b  reason: collision with root package name */
    private final long f11876b;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f11877a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f11878b = 0;

        a() {
        }

        public e a() {
            return new e(this.f11877a, this.f11878b);
        }

        public a b(long j10) {
            this.f11877a = j10;
            return this;
        }

        public a c(long j10) {
            this.f11878b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f11875a = j10;
        this.f11876b = j11;
    }

    public static a c() {
        return new a();
    }

    @h5.d(tag = 1)
    public long a() {
        return this.f11875a;
    }

    @h5.d(tag = 2)
    public long b() {
        return this.f11876b;
    }
}
