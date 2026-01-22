package c2;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private String f5812a;

    /* renamed from: c2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0081a {

        /* renamed from: a  reason: collision with root package name */
        private String f5813a;

        /* synthetic */ C0081a(s sVar) {
        }

        public a a() {
            String str = this.f5813a;
            if (str != null) {
                a aVar = new a(null);
                aVar.f5812a = str;
                return aVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        public C0081a b(String str) {
            this.f5813a = str;
            return this;
        }
    }

    /* synthetic */ a(v vVar) {
    }

    public static C0081a b() {
        return new C0081a(null);
    }

    public String a() {
        return this.f5812a;
    }
}
