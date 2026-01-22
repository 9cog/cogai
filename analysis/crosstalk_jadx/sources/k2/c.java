package k2;

import k2.n;
/* loaded from: classes.dex */
final class c extends n {

    /* renamed from: a  reason: collision with root package name */
    private final o f11122a;

    /* renamed from: b  reason: collision with root package name */
    private final String f11123b;

    /* renamed from: c  reason: collision with root package name */
    private final i2.c<?> f11124c;

    /* renamed from: d  reason: collision with root package name */
    private final i2.e<?, byte[]> f11125d;

    /* renamed from: e  reason: collision with root package name */
    private final i2.b f11126e;

    /* loaded from: classes.dex */
    static final class b extends n.a {

        /* renamed from: a  reason: collision with root package name */
        private o f11127a;

        /* renamed from: b  reason: collision with root package name */
        private String f11128b;

        /* renamed from: c  reason: collision with root package name */
        private i2.c<?> f11129c;

        /* renamed from: d  reason: collision with root package name */
        private i2.e<?, byte[]> f11130d;

        /* renamed from: e  reason: collision with root package name */
        private i2.b f11131e;

        @Override // k2.n.a
        public n a() {
            String str = "";
            if (this.f11127a == null) {
                str = " transportContext";
            }
            if (this.f11128b == null) {
                str = str + " transportName";
            }
            if (this.f11129c == null) {
                str = str + " event";
            }
            if (this.f11130d == null) {
                str = str + " transformer";
            }
            if (this.f11131e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f11127a, this.f11128b, this.f11129c, this.f11130d, this.f11131e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k2.n.a
        n.a b(i2.b bVar) {
            if (bVar != null) {
                this.f11131e = bVar;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        @Override // k2.n.a
        n.a c(i2.c<?> cVar) {
            if (cVar != null) {
                this.f11129c = cVar;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        @Override // k2.n.a
        n.a d(i2.e<?, byte[]> eVar) {
            if (eVar != null) {
                this.f11130d = eVar;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        @Override // k2.n.a
        public n.a e(o oVar) {
            if (oVar != null) {
                this.f11127a = oVar;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        @Override // k2.n.a
        public n.a f(String str) {
            if (str != null) {
                this.f11128b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    private c(o oVar, String str, i2.c<?> cVar, i2.e<?, byte[]> eVar, i2.b bVar) {
        this.f11122a = oVar;
        this.f11123b = str;
        this.f11124c = cVar;
        this.f11125d = eVar;
        this.f11126e = bVar;
    }

    @Override // k2.n
    public i2.b b() {
        return this.f11126e;
    }

    @Override // k2.n
    i2.c<?> c() {
        return this.f11124c;
    }

    @Override // k2.n
    i2.e<?, byte[]> e() {
        return this.f11125d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return this.f11122a.equals(nVar.f()) && this.f11123b.equals(nVar.g()) && this.f11124c.equals(nVar.c()) && this.f11125d.equals(nVar.e()) && this.f11126e.equals(nVar.b());
        }
        return false;
    }

    @Override // k2.n
    public o f() {
        return this.f11122a;
    }

    @Override // k2.n
    public String g() {
        return this.f11123b;
    }

    public int hashCode() {
        return ((((((((this.f11122a.hashCode() ^ 1000003) * 1000003) ^ this.f11123b.hashCode()) * 1000003) ^ this.f11124c.hashCode()) * 1000003) ^ this.f11125d.hashCode()) * 1000003) ^ this.f11126e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f11122a + ", transportName=" + this.f11123b + ", event=" + this.f11124c + ", transformer=" + this.f11125d + ", encoding=" + this.f11126e + "}";
    }
}
