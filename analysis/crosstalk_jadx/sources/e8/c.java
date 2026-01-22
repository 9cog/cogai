package e8;

import kotlin.jvm.internal.g;
/* loaded from: classes.dex */
public final class c extends e8.a {

    /* renamed from: i  reason: collision with root package name */
    public static final a f8558i = new a(null);

    /* renamed from: j  reason: collision with root package name */
    private static final c f8559j = new c(1, 0);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final c a() {
            return c.f8559j;
        }
    }

    public c(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // e8.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (g() != cVar.g() || m() != cVar.m()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // e8.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (g() * 31) + m();
    }

    @Override // e8.a
    public boolean isEmpty() {
        return g() > m();
    }

    @Override // e8.a
    public String toString() {
        return g() + ".." + m();
    }

    public boolean v(int i10) {
        return g() <= i10 && i10 <= m();
    }

    public Integer w() {
        return Integer.valueOf(m());
    }

    public Integer x() {
        return Integer.valueOf(g());
    }
}
