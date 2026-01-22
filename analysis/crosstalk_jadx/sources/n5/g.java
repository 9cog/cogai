package n5;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class g extends s5.c {

    /* renamed from: t  reason: collision with root package name */
    private static final Writer f11911t = new a();

    /* renamed from: u  reason: collision with root package name */
    private static final k5.o f11912u = new k5.o("closed");

    /* renamed from: q  reason: collision with root package name */
    private final List<k5.j> f11913q;

    /* renamed from: r  reason: collision with root package name */
    private String f11914r;

    /* renamed from: s  reason: collision with root package name */
    private k5.j f11915s;

    /* loaded from: classes.dex */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public g() {
        super(f11911t);
        this.f11913q = new ArrayList();
        this.f11915s = k5.l.f11210e;
    }

    private k5.j W() {
        List<k5.j> list = this.f11913q;
        return list.get(list.size() - 1);
    }

    private void X(k5.j jVar) {
        if (this.f11914r != null) {
            if (!jVar.u() || n()) {
                ((k5.m) W()).x(this.f11914r, jVar);
            }
            this.f11914r = null;
        } else if (this.f11913q.isEmpty()) {
            this.f11915s = jVar;
        } else {
            k5.j W = W();
            if (!(W instanceof k5.g)) {
                throw new IllegalStateException();
            }
            ((k5.g) W).x(jVar);
        }
    }

    @Override // s5.c
    public s5.c O(double d10) {
        if (r() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            X(new k5.o(Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    @Override // s5.c
    public s5.c P(long j10) {
        X(new k5.o(Long.valueOf(j10)));
        return this;
    }

    @Override // s5.c
    public s5.c Q(Boolean bool) {
        if (bool == null) {
            return y();
        }
        X(new k5.o(bool));
        return this;
    }

    @Override // s5.c
    public s5.c R(Number number) {
        if (number == null) {
            return y();
        }
        if (!r()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        X(new k5.o(number));
        return this;
    }

    @Override // s5.c
    public s5.c S(String str) {
        if (str == null) {
            return y();
        }
        X(new k5.o(str));
        return this;
    }

    @Override // s5.c
    public s5.c T(boolean z9) {
        X(new k5.o(Boolean.valueOf(z9)));
        return this;
    }

    public k5.j V() {
        if (this.f11913q.isEmpty()) {
            return this.f11915s;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f11913q);
    }

    @Override // s5.c
    public s5.c c() {
        k5.g gVar = new k5.g();
        X(gVar);
        this.f11913q.add(gVar);
        return this;
    }

    @Override // s5.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f11913q.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f11913q.add(f11912u);
    }

    @Override // s5.c, java.io.Flushable
    public void flush() {
    }

    @Override // s5.c
    public s5.c g() {
        k5.m mVar = new k5.m();
        X(mVar);
        this.f11913q.add(mVar);
        return this;
    }

    @Override // s5.c
    public s5.c i() {
        if (this.f11913q.isEmpty() || this.f11914r != null) {
            throw new IllegalStateException();
        }
        if (W() instanceof k5.g) {
            List<k5.j> list = this.f11913q;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // s5.c
    public s5.c l() {
        if (this.f11913q.isEmpty() || this.f11914r != null) {
            throw new IllegalStateException();
        }
        if (W() instanceof k5.m) {
            List<k5.j> list = this.f11913q;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // s5.c
    public s5.c u(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f11913q.isEmpty() || this.f11914r != null) {
            throw new IllegalStateException();
        }
        if (W() instanceof k5.m) {
            this.f11914r = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // s5.c
    public s5.c y() {
        X(k5.l.f11210e);
        return this;
    }
}
