package h8;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c implements g8.c<e8.c> {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f9624a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9625b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9626c;

    /* renamed from: d  reason: collision with root package name */
    private final y7.p<CharSequence, Integer, o7.j<Integer, Integer>> f9627d;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<e8.c>, z7.a {

        /* renamed from: e  reason: collision with root package name */
        private int f9628e = -1;

        /* renamed from: f  reason: collision with root package name */
        private int f9629f;

        /* renamed from: g  reason: collision with root package name */
        private int f9630g;

        /* renamed from: h  reason: collision with root package name */
        private e8.c f9631h;

        /* renamed from: i  reason: collision with root package name */
        private int f9632i;

        a() {
            int e10;
            e10 = e8.f.e(c.this.f9625b, 0, c.this.f9624a.length());
            this.f9629f = e10;
            this.f9630g = e10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r0 < r6.f9633j.f9626c) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void b() {
            e8.c g10;
            e8.c cVar;
            if (this.f9630g < 0) {
                this.f9628e = 0;
                this.f9631h = null;
                return;
            }
            int i10 = -1;
            if (c.this.f9626c > 0) {
                int i11 = this.f9632i + 1;
                this.f9632i = i11;
            }
            if (this.f9630g <= c.this.f9624a.length()) {
                o7.j jVar = (o7.j) c.this.f9627d.invoke(c.this.f9624a, Integer.valueOf(this.f9630g));
                if (jVar == null) {
                    cVar = new e8.c(this.f9629f, o.v(c.this.f9624a));
                    this.f9631h = cVar;
                    this.f9630g = i10;
                    this.f9628e = 1;
                }
                int intValue = ((Number) jVar.a()).intValue();
                int intValue2 = ((Number) jVar.b()).intValue();
                g10 = e8.f.g(this.f9629f, intValue);
                this.f9631h = g10;
                int i12 = intValue + intValue2;
                this.f9629f = i12;
                i10 = i12 + (intValue2 == 0 ? 1 : 0);
                this.f9630g = i10;
                this.f9628e = 1;
            }
            cVar = new e8.c(this.f9629f, o.v(c.this.f9624a));
            this.f9631h = cVar;
            this.f9630g = i10;
            this.f9628e = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public e8.c next() {
            if (this.f9628e == -1) {
                b();
            }
            if (this.f9628e != 0) {
                e8.c cVar = this.f9631h;
                kotlin.jvm.internal.k.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f9631h = null;
                this.f9628e = -1;
                return cVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9628e == -1) {
                b();
            }
            return this.f9628e == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence input, int i10, int i11, y7.p<? super CharSequence, ? super Integer, o7.j<Integer, Integer>> getNextMatch) {
        kotlin.jvm.internal.k.e(input, "input");
        kotlin.jvm.internal.k.e(getNextMatch, "getNextMatch");
        this.f9624a = input;
        this.f9625b = i10;
        this.f9626c = i11;
        this.f9627d = getNextMatch;
    }

    @Override // g8.c
    public Iterator<e8.c> iterator() {
        return new a();
    }
}
