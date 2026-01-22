package b3;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: b  reason: collision with root package name */
    private static s f5677b;

    /* renamed from: c  reason: collision with root package name */
    private static final t f5678c = new t(0, false, false, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    private t f5679a;

    private s() {
    }

    public static synchronized s b() {
        s sVar;
        synchronized (s.class) {
            if (f5677b == null) {
                f5677b = new s();
            }
            sVar = f5677b;
        }
        return sVar;
    }

    public t a() {
        return this.f5679a;
    }

    public final synchronized void c(t tVar) {
        if (tVar == null) {
            this.f5679a = f5678c;
            return;
        }
        t tVar2 = this.f5679a;
        if (tVar2 == null || tVar2.f() < tVar.f()) {
            this.f5679a = tVar;
        }
    }
}
