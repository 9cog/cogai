package c2;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private String f5816a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f5817a;

        /* synthetic */ a(h0 h0Var) {
        }

        public i a() {
            String str = this.f5817a;
            if (str != null) {
                i iVar = new i(null);
                iVar.f5816a = str;
                return iVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        public a b(String str) {
            this.f5817a = str;
            return this;
        }
    }

    /* synthetic */ i(i0 i0Var) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f5816a;
    }
}
