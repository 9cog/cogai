package s2;

import s2.e;
/* loaded from: classes.dex */
final class a extends e {

    /* renamed from: b  reason: collision with root package name */
    private final long f15291b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15292c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15293d;

    /* renamed from: e  reason: collision with root package name */
    private final long f15294e;

    /* renamed from: f  reason: collision with root package name */
    private final int f15295f;

    /* loaded from: classes.dex */
    static final class b extends e.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f15296a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f15297b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f15298c;

        /* renamed from: d  reason: collision with root package name */
        private Long f15299d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f15300e;

        @Override // s2.e.a
        e a() {
            String str = "";
            if (this.f15296a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f15297b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f15298c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f15299d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f15300e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f15296a.longValue(), this.f15297b.intValue(), this.f15298c.intValue(), this.f15299d.longValue(), this.f15300e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // s2.e.a
        e.a b(int i10) {
            this.f15298c = Integer.valueOf(i10);
            return this;
        }

        @Override // s2.e.a
        e.a c(long j10) {
            this.f15299d = Long.valueOf(j10);
            return this;
        }

        @Override // s2.e.a
        e.a d(int i10) {
            this.f15297b = Integer.valueOf(i10);
            return this;
        }

        @Override // s2.e.a
        e.a e(int i10) {
            this.f15300e = Integer.valueOf(i10);
            return this;
        }

        @Override // s2.e.a
        e.a f(long j10) {
            this.f15296a = Long.valueOf(j10);
            return this;
        }
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f15291b = j10;
        this.f15292c = i10;
        this.f15293d = i11;
        this.f15294e = j11;
        this.f15295f = i12;
    }

    @Override // s2.e
    int b() {
        return this.f15293d;
    }

    @Override // s2.e
    long c() {
        return this.f15294e;
    }

    @Override // s2.e
    int d() {
        return this.f15292c;
    }

    @Override // s2.e
    int e() {
        return this.f15295f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f15291b == eVar.f() && this.f15292c == eVar.d() && this.f15293d == eVar.b() && this.f15294e == eVar.c() && this.f15295f == eVar.e();
        }
        return false;
    }

    @Override // s2.e
    long f() {
        return this.f15291b;
    }

    public int hashCode() {
        long j10 = this.f15291b;
        long j11 = this.f15294e;
        return this.f15295f ^ ((((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f15292c) * 1000003) ^ this.f15293d) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f15291b + ", loadBatchSize=" + this.f15292c + ", criticalSectionEnterTimeoutMs=" + this.f15293d + ", eventCleanUpAge=" + this.f15294e + ", maxBlobByteSizePerRow=" + this.f15295f + "}";
    }
}
