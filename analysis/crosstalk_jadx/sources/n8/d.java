package n8;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a */
    private static final h0 f12112a = new h0("CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [n8.e] */
    public static final <N extends e<N>> N b(N n10) {
        while (true) {
            Object f10 = n10.f();
            if (f10 == f12112a) {
                return n10;
            }
            ?? r02 = (e) f10;
            if (r02 != 0) {
                n10 = r02;
            } else if (n10.j()) {
                return n10;
            }
        }
    }

    public static final <S extends e0<S>> Object c(S s9, long j10, y7.p<? super Long, ? super S, ? extends S> pVar) {
        while (true) {
            if (s9.f12117g >= j10 && !s9.h()) {
                return f0.a(s9);
            }
            Object f10 = s9.f();
            if (f10 == f12112a) {
                return f0.a(f12112a);
            }
            S s10 = (S) ((e) f10);
            if (s10 == null) {
                s10 = pVar.invoke(Long.valueOf(s9.f12117g + 1), s9);
                if (s9.l(s10)) {
                    if (s9.h()) {
                        s9.k();
                    }
                }
            }
            s9 = s10;
        }
    }
}
