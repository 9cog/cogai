package j2;

import j2.m;
import java.util.List;
/* loaded from: classes.dex */
final class g extends m {

    /* renamed from: a  reason: collision with root package name */
    private final long f10904a;

    /* renamed from: b  reason: collision with root package name */
    private final long f10905b;

    /* renamed from: c  reason: collision with root package name */
    private final k f10906c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f10907d;

    /* renamed from: e  reason: collision with root package name */
    private final String f10908e;

    /* renamed from: f  reason: collision with root package name */
    private final List<l> f10909f;

    /* renamed from: g  reason: collision with root package name */
    private final p f10910g;

    /* loaded from: classes.dex */
    static final class b extends m.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f10911a;

        /* renamed from: b  reason: collision with root package name */
        private Long f10912b;

        /* renamed from: c  reason: collision with root package name */
        private k f10913c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f10914d;

        /* renamed from: e  reason: collision with root package name */
        private String f10915e;

        /* renamed from: f  reason: collision with root package name */
        private List<l> f10916f;

        /* renamed from: g  reason: collision with root package name */
        private p f10917g;

        @Override // j2.m.a
        public m a() {
            String str = "";
            if (this.f10911a == null) {
                str = " requestTimeMs";
            }
            if (this.f10912b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f10911a.longValue(), this.f10912b.longValue(), this.f10913c, this.f10914d, this.f10915e, this.f10916f, this.f10917g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // j2.m.a
        public m.a b(k kVar) {
            this.f10913c = kVar;
            return this;
        }

        @Override // j2.m.a
        public m.a c(List<l> list) {
            this.f10916f = list;
            return this;
        }

        @Override // j2.m.a
        m.a d(Integer num) {
            this.f10914d = num;
            return this;
        }

        @Override // j2.m.a
        m.a e(String str) {
            this.f10915e = str;
            return this;
        }

        @Override // j2.m.a
        public m.a f(p pVar) {
            this.f10917g = pVar;
            return this;
        }

        @Override // j2.m.a
        public m.a g(long j10) {
            this.f10911a = Long.valueOf(j10);
            return this;
        }

        @Override // j2.m.a
        public m.a h(long j10) {
            this.f10912b = Long.valueOf(j10);
            return this;
        }
    }

    private g(long j10, long j11, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.f10904a = j10;
        this.f10905b = j11;
        this.f10906c = kVar;
        this.f10907d = num;
        this.f10908e = str;
        this.f10909f = list;
        this.f10910g = pVar;
    }

    @Override // j2.m
    public k b() {
        return this.f10906c;
    }

    @Override // j2.m
    public List<l> c() {
        return this.f10909f;
    }

    @Override // j2.m
    public Integer d() {
        return this.f10907d;
    }

    @Override // j2.m
    public String e() {
        return this.f10908e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f10904a == mVar.g() && this.f10905b == mVar.h() && ((kVar = this.f10906c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f10907d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f10908e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f10909f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
                p pVar = this.f10910g;
                p f10 = mVar.f();
                if (pVar == null) {
                    if (f10 == null) {
                        return true;
                    }
                } else if (pVar.equals(f10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // j2.m
    public p f() {
        return this.f10910g;
    }

    @Override // j2.m
    public long g() {
        return this.f10904a;
    }

    @Override // j2.m
    public long h() {
        return this.f10905b;
    }

    public int hashCode() {
        long j10 = this.f10904a;
        long j11 = this.f10905b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        k kVar = this.f10906c;
        int hashCode = (i10 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f10907d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f10908e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f10909f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f10910g;
        return hashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f10904a + ", requestUptimeMs=" + this.f10905b + ", clientInfo=" + this.f10906c + ", logSource=" + this.f10907d + ", logSourceName=" + this.f10908e + ", logEvents=" + this.f10909f + ", qosTier=" + this.f10910g + "}";
    }
}
