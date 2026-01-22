package k2;

import k2.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class n {

    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract n a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a b(i2.b bVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a c(i2.c<?> cVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a d(i2.e<?, byte[]> eVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    public static a a() {
        return new c.b();
    }

    public abstract i2.b b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract i2.c<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract i2.e<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
