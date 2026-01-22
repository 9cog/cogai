package c2;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final String f5819a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f5820a;

        /* synthetic */ a(u0 u0Var) {
        }

        public p a() {
            if (this.f5820a != null) {
                return new p(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f5820a = str;
            return this;
        }
    }

    /* synthetic */ p(a aVar, v0 v0Var) {
        this.f5819a = aVar.f5820a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f5819a;
    }
}
