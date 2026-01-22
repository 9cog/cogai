package j2;

import j2.o;
/* loaded from: classes.dex */
final class i extends o {

    /* renamed from: a  reason: collision with root package name */
    private final o.c f10919a;

    /* renamed from: b  reason: collision with root package name */
    private final o.b f10920b;

    /* loaded from: classes.dex */
    static final class b extends o.a {

        /* renamed from: a  reason: collision with root package name */
        private o.c f10921a;

        /* renamed from: b  reason: collision with root package name */
        private o.b f10922b;

        @Override // j2.o.a
        public o a() {
            return new i(this.f10921a, this.f10922b);
        }

        @Override // j2.o.a
        public o.a b(o.b bVar) {
            this.f10922b = bVar;
            return this;
        }

        @Override // j2.o.a
        public o.a c(o.c cVar) {
            this.f10921a = cVar;
            return this;
        }
    }

    private i(o.c cVar, o.b bVar) {
        this.f10919a = cVar;
        this.f10920b = bVar;
    }

    @Override // j2.o
    public o.b b() {
        return this.f10920b;
    }

    @Override // j2.o
    public o.c c() {
        return this.f10919a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f10919a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f10920b;
                o.b b10 = oVar.b();
                if (bVar == null) {
                    if (b10 == null) {
                        return true;
                    }
                } else if (bVar.equals(b10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f10919a;
        int hashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f10920b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f10919a + ", mobileSubtype=" + this.f10920b + "}";
    }
}
