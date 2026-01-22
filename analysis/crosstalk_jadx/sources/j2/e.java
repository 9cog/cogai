package j2;

import j2.k;
/* loaded from: classes.dex */
final class e extends k {

    /* renamed from: a  reason: collision with root package name */
    private final k.b f10886a;

    /* renamed from: b  reason: collision with root package name */
    private final j2.a f10887b;

    /* loaded from: classes.dex */
    static final class b extends k.a {

        /* renamed from: a  reason: collision with root package name */
        private k.b f10888a;

        /* renamed from: b  reason: collision with root package name */
        private j2.a f10889b;

        @Override // j2.k.a
        public k a() {
            return new e(this.f10888a, this.f10889b);
        }

        @Override // j2.k.a
        public k.a b(j2.a aVar) {
            this.f10889b = aVar;
            return this;
        }

        @Override // j2.k.a
        public k.a c(k.b bVar) {
            this.f10888a = bVar;
            return this;
        }
    }

    private e(k.b bVar, j2.a aVar) {
        this.f10886a = bVar;
        this.f10887b = aVar;
    }

    @Override // j2.k
    public j2.a b() {
        return this.f10887b;
    }

    @Override // j2.k
    public k.b c() {
        return this.f10886a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f10886a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                j2.a aVar = this.f10887b;
                j2.a b10 = kVar.b();
                if (aVar == null) {
                    if (b10 == null) {
                        return true;
                    }
                } else if (aVar.equals(b10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f10886a;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        j2.a aVar = this.f10887b;
        return hashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f10886a + ", androidClientInfo=" + this.f10887b + "}";
    }
}
