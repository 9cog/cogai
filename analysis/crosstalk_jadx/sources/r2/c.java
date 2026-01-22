package r2;

import java.util.Set;
import r2.f;
/* loaded from: classes.dex */
final class c extends f.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f14110a;

    /* renamed from: b  reason: collision with root package name */
    private final long f14111b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<f.c> f14112c;

    /* loaded from: classes.dex */
    static final class b extends f.b.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f14113a;

        /* renamed from: b  reason: collision with root package name */
        private Long f14114b;

        /* renamed from: c  reason: collision with root package name */
        private Set<f.c> f14115c;

        @Override // r2.f.b.a
        public f.b a() {
            String str = "";
            if (this.f14113a == null) {
                str = " delta";
            }
            if (this.f14114b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f14115c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f14113a.longValue(), this.f14114b.longValue(), this.f14115c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r2.f.b.a
        public f.b.a b(long j10) {
            this.f14113a = Long.valueOf(j10);
            return this;
        }

        @Override // r2.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set != null) {
                this.f14115c = set;
                return this;
            }
            throw new NullPointerException("Null flags");
        }

        @Override // r2.f.b.a
        public f.b.a d(long j10) {
            this.f14114b = Long.valueOf(j10);
            return this;
        }
    }

    private c(long j10, long j11, Set<f.c> set) {
        this.f14110a = j10;
        this.f14111b = j11;
        this.f14112c = set;
    }

    @Override // r2.f.b
    long b() {
        return this.f14110a;
    }

    @Override // r2.f.b
    Set<f.c> c() {
        return this.f14112c;
    }

    @Override // r2.f.b
    long d() {
        return this.f14111b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            return this.f14110a == bVar.b() && this.f14111b == bVar.d() && this.f14112c.equals(bVar.c());
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f14110a;
        long j11 = this.f14111b;
        return this.f14112c.hashCode() ^ ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f14110a + ", maxAllowedDelay=" + this.f14111b + ", flags=" + this.f14112c + "}";
    }
}
