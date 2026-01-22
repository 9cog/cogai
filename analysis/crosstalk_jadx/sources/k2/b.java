package k2;

import java.util.Map;
import k2.i;
/* loaded from: classes.dex */
final class b extends i {

    /* renamed from: a  reason: collision with root package name */
    private final String f11110a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f11111b;

    /* renamed from: c  reason: collision with root package name */
    private final h f11112c;

    /* renamed from: d  reason: collision with root package name */
    private final long f11113d;

    /* renamed from: e  reason: collision with root package name */
    private final long f11114e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, String> f11115f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0157b extends i.a {

        /* renamed from: a  reason: collision with root package name */
        private String f11116a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f11117b;

        /* renamed from: c  reason: collision with root package name */
        private h f11118c;

        /* renamed from: d  reason: collision with root package name */
        private Long f11119d;

        /* renamed from: e  reason: collision with root package name */
        private Long f11120e;

        /* renamed from: f  reason: collision with root package name */
        private Map<String, String> f11121f;

        @Override // k2.i.a
        public i d() {
            String str = "";
            if (this.f11116a == null) {
                str = " transportName";
            }
            if (this.f11118c == null) {
                str = str + " encodedPayload";
            }
            if (this.f11119d == null) {
                str = str + " eventMillis";
            }
            if (this.f11120e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f11121f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f11116a, this.f11117b, this.f11118c, this.f11119d.longValue(), this.f11120e.longValue(), this.f11121f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k2.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f11121f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // k2.i.a
        public i.a f(Map<String, String> map) {
            if (map != null) {
                this.f11121f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // k2.i.a
        public i.a g(Integer num) {
            this.f11117b = num;
            return this;
        }

        @Override // k2.i.a
        public i.a h(h hVar) {
            if (hVar != null) {
                this.f11118c = hVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // k2.i.a
        public i.a i(long j10) {
            this.f11119d = Long.valueOf(j10);
            return this;
        }

        @Override // k2.i.a
        public i.a j(String str) {
            if (str != null) {
                this.f11116a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // k2.i.a
        public i.a k(long j10) {
            this.f11120e = Long.valueOf(j10);
            return this;
        }
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map) {
        this.f11110a = str;
        this.f11111b = num;
        this.f11112c = hVar;
        this.f11113d = j10;
        this.f11114e = j11;
        this.f11115f = map;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k2.i
    public Map<String, String> c() {
        return this.f11115f;
    }

    @Override // k2.i
    public Integer d() {
        return this.f11111b;
    }

    @Override // k2.i
    public h e() {
        return this.f11112c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return this.f11110a.equals(iVar.j()) && ((num = this.f11111b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f11112c.equals(iVar.e()) && this.f11113d == iVar.f() && this.f11114e == iVar.k() && this.f11115f.equals(iVar.c());
        }
        return false;
    }

    @Override // k2.i
    public long f() {
        return this.f11113d;
    }

    public int hashCode() {
        int hashCode = (this.f11110a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f11111b;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j10 = this.f11113d;
        long j11 = this.f11114e;
        return ((((((((hashCode ^ hashCode2) * 1000003) ^ this.f11112c.hashCode()) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f11115f.hashCode();
    }

    @Override // k2.i
    public String j() {
        return this.f11110a;
    }

    @Override // k2.i
    public long k() {
        return this.f11114e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f11110a + ", code=" + this.f11111b + ", encodedPayload=" + this.f11112c + ", eventMillis=" + this.f11113d + ", uptimeMillis=" + this.f11114e + ", autoMetadata=" + this.f11115f + "}";
    }
}
