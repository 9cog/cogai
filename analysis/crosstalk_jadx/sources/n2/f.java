package n2;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: c  reason: collision with root package name */
    private static final f f11879c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f11880a;

    /* renamed from: b  reason: collision with root package name */
    private final long f11881b;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f11882a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f11883b = 0;

        a() {
        }

        public f a() {
            return new f(this.f11882a, this.f11883b);
        }

        public a b(long j10) {
            this.f11883b = j10;
            return this;
        }

        public a c(long j10) {
            this.f11882a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f11880a = j10;
        this.f11881b = j11;
    }

    public static a c() {
        return new a();
    }

    @h5.d(tag = 2)
    public long a() {
        return this.f11881b;
    }

    @h5.d(tag = 1)
    public long b() {
        return this.f11880a;
    }
}
