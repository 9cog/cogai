package c2;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final String f5823a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f5824a;

        /* synthetic */ a(w0 w0Var) {
        }

        public q a() {
            if (this.f5824a != null) {
                return new q(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f5824a = str;
            return this;
        }
    }

    /* synthetic */ q(a aVar, x0 x0Var) {
        this.f5823a = aVar.f5824a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f5823a;
    }
}
