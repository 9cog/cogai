package k5;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
/* loaded from: classes.dex */
public final class e {
    static final k5.d A = k5.c.IDENTITY;
    static final v B = u.DOUBLE;
    static final v C = u.LAZILY_PARSED_NUMBER;

    /* renamed from: z  reason: collision with root package name */
    static final String f11178z = null;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<r5.a<?>, w<?>>> f11179a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<r5.a<?>, w<?>> f11180b;

    /* renamed from: c  reason: collision with root package name */
    private final m5.c f11181c;

    /* renamed from: d  reason: collision with root package name */
    private final n5.e f11182d;

    /* renamed from: e  reason: collision with root package name */
    final List<x> f11183e;

    /* renamed from: f  reason: collision with root package name */
    final m5.d f11184f;

    /* renamed from: g  reason: collision with root package name */
    final k5.d f11185g;

    /* renamed from: h  reason: collision with root package name */
    final Map<Type, k5.f<?>> f11186h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f11187i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f11188j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f11189k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f11190l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f11191m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f11192n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f11193o;

    /* renamed from: p  reason: collision with root package name */
    final boolean f11194p;

    /* renamed from: q  reason: collision with root package name */
    final String f11195q;

    /* renamed from: r  reason: collision with root package name */
    final int f11196r;

    /* renamed from: s  reason: collision with root package name */
    final int f11197s;

    /* renamed from: t  reason: collision with root package name */
    final s f11198t;

    /* renamed from: u  reason: collision with root package name */
    final List<x> f11199u;

    /* renamed from: v  reason: collision with root package name */
    final List<x> f11200v;

    /* renamed from: w  reason: collision with root package name */
    final v f11201w;

    /* renamed from: x  reason: collision with root package name */
    final v f11202x;

    /* renamed from: y  reason: collision with root package name */
    final List<t> f11203y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends w<Number> {
        a() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Double b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Double.valueOf(aVar.D());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
                return;
            }
            double doubleValue = number.doubleValue();
            e.d(doubleValue);
            cVar.O(doubleValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends w<Number> {
        b() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Float b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Float.valueOf((float) aVar.D());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
                return;
            }
            float floatValue = number.floatValue();
            e.d(floatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(floatValue);
            }
            cVar.R(number);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends w<Number> {
        c() {
        }

        @Override // k5.w
        /* renamed from: e */
        public Number b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return Long.valueOf(aVar.G());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, Number number) {
            if (number == null) {
                cVar.y();
            } else {
                cVar.S(number.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends w<AtomicLong> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f11206a;

        d(w wVar) {
            this.f11206a = wVar;
        }

        @Override // k5.w
        /* renamed from: e */
        public AtomicLong b(s5.a aVar) {
            return new AtomicLong(((Number) this.f11206a.b(aVar)).longValue());
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, AtomicLong atomicLong) {
            this.f11206a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k5.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0160e extends w<AtomicLongArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f11207a;

        C0160e(w wVar) {
            this.f11207a = wVar;
        }

        @Override // k5.w
        /* renamed from: e */
        public AtomicLongArray b(s5.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                arrayList.add(Long.valueOf(((Number) this.f11207a.b(aVar)).longValue()));
            }
            aVar.i();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // k5.w
        /* renamed from: f */
        public void d(s5.c cVar, AtomicLongArray atomicLongArray) {
            cVar.c();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f11207a.d(cVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            cVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f<T> extends n5.l<T> {

        /* renamed from: a  reason: collision with root package name */
        private w<T> f11208a = null;

        f() {
        }

        private w<T> f() {
            w<T> wVar = this.f11208a;
            if (wVar != null) {
                return wVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // k5.w
        public T b(s5.a aVar) {
            return f().b(aVar);
        }

        @Override // k5.w
        public void d(s5.c cVar, T t9) {
            f().d(cVar, t9);
        }

        @Override // n5.l
        public w<T> e() {
            return f();
        }

        public void g(w<T> wVar) {
            if (this.f11208a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f11208a = wVar;
        }
    }

    public e() {
        this(m5.d.f11725k, A, Collections.emptyMap(), false, false, false, true, false, false, false, true, s.DEFAULT, f11178z, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), B, C, Collections.emptyList());
    }

    e(m5.d dVar, k5.d dVar2, Map<Type, k5.f<?>> map, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, s sVar, String str, int i10, int i11, List<x> list, List<x> list2, List<x> list3, v vVar, v vVar2, List<t> list4) {
        this.f11179a = new ThreadLocal<>();
        this.f11180b = new ConcurrentHashMap();
        this.f11184f = dVar;
        this.f11185g = dVar2;
        this.f11186h = map;
        m5.c cVar = new m5.c(map, z16, list4);
        this.f11181c = cVar;
        this.f11187i = z9;
        this.f11188j = z10;
        this.f11189k = z11;
        this.f11190l = z12;
        this.f11191m = z13;
        this.f11192n = z14;
        this.f11193o = z15;
        this.f11194p = z16;
        this.f11198t = sVar;
        this.f11195q = str;
        this.f11196r = i10;
        this.f11197s = i11;
        this.f11199u = list;
        this.f11200v = list2;
        this.f11201w = vVar;
        this.f11202x = vVar2;
        this.f11203y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n5.o.W);
        arrayList.add(n5.j.e(vVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(n5.o.C);
        arrayList.add(n5.o.f11980m);
        arrayList.add(n5.o.f11974g);
        arrayList.add(n5.o.f11976i);
        arrayList.add(n5.o.f11978k);
        w<Number> n10 = n(sVar);
        arrayList.add(n5.o.a(Long.TYPE, Long.class, n10));
        arrayList.add(n5.o.a(Double.TYPE, Double.class, e(z15)));
        arrayList.add(n5.o.a(Float.TYPE, Float.class, f(z15)));
        arrayList.add(n5.i.e(vVar2));
        arrayList.add(n5.o.f11982o);
        arrayList.add(n5.o.f11984q);
        arrayList.add(n5.o.b(AtomicLong.class, b(n10)));
        arrayList.add(n5.o.b(AtomicLongArray.class, c(n10)));
        arrayList.add(n5.o.f11986s);
        arrayList.add(n5.o.f11991x);
        arrayList.add(n5.o.E);
        arrayList.add(n5.o.G);
        arrayList.add(n5.o.b(BigDecimal.class, n5.o.f11993z));
        arrayList.add(n5.o.b(BigInteger.class, n5.o.A));
        arrayList.add(n5.o.b(m5.g.class, n5.o.B));
        arrayList.add(n5.o.I);
        arrayList.add(n5.o.K);
        arrayList.add(n5.o.O);
        arrayList.add(n5.o.Q);
        arrayList.add(n5.o.U);
        arrayList.add(n5.o.M);
        arrayList.add(n5.o.f11971d);
        arrayList.add(n5.c.f11899b);
        arrayList.add(n5.o.S);
        if (q5.d.f14047a) {
            arrayList.add(q5.d.f14051e);
            arrayList.add(q5.d.f14050d);
            arrayList.add(q5.d.f14052f);
        }
        arrayList.add(n5.a.f11893c);
        arrayList.add(n5.o.f11969b);
        arrayList.add(new n5.b(cVar));
        arrayList.add(new n5.h(cVar, z10));
        n5.e eVar = new n5.e(cVar);
        this.f11182d = eVar;
        arrayList.add(eVar);
        arrayList.add(n5.o.X);
        arrayList.add(new n5.k(cVar, dVar2, dVar, eVar, list4));
        this.f11183e = Collections.unmodifiableList(arrayList);
    }

    private static void a(Object obj, s5.a aVar) {
        if (obj != null) {
            try {
                if (aVar.Q() == s5.b.END_DOCUMENT) {
                    return;
                }
                throw new r("JSON document was not fully consumed.");
            } catch (s5.d e10) {
                throw new r(e10);
            } catch (IOException e11) {
                throw new k(e11);
            }
        }
    }

    private static w<AtomicLong> b(w<Number> wVar) {
        return new d(wVar).a();
    }

    private static w<AtomicLongArray> c(w<Number> wVar) {
        return new C0160e(wVar).a();
    }

    static void d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private w<Number> e(boolean z9) {
        return z9 ? n5.o.f11989v : new a();
    }

    private w<Number> f(boolean z9) {
        return z9 ? n5.o.f11988u : new b();
    }

    private static w<Number> n(s sVar) {
        return sVar == s.DEFAULT ? n5.o.f11987t : new c();
    }

    public <T> T g(Reader reader, r5.a<T> aVar) {
        s5.a o10 = o(reader);
        T t9 = (T) j(o10, aVar);
        a(t9, o10);
        return t9;
    }

    public <T> T h(String str, Type type) {
        return (T) i(str, r5.a.b(type));
    }

    public <T> T i(String str, r5.a<T> aVar) {
        if (str == null) {
            return null;
        }
        return (T) g(new StringReader(str), aVar);
    }

    public <T> T j(s5.a aVar, r5.a<T> aVar2) {
        boolean v9 = aVar.v();
        boolean z9 = true;
        aVar.V(true);
        try {
            try {
                try {
                    aVar.Q();
                    z9 = false;
                    T b10 = l(aVar2).b(aVar);
                    aVar.V(v9);
                    return b10;
                } catch (EOFException e10) {
                    if (z9) {
                        aVar.V(v9);
                        return null;
                    }
                    throw new r(e10);
                } catch (AssertionError e11) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
                }
            } catch (IOException e12) {
                throw new r(e12);
            } catch (IllegalStateException e13) {
                throw new r(e13);
            }
        } catch (Throwable th) {
            aVar.V(v9);
            throw th;
        }
    }

    public <T> w<T> k(Class<T> cls) {
        return l(r5.a.a(cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        r3.g(r2);
        r0.put(r7, r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> w<T> l(r5.a<T> aVar) {
        Objects.requireNonNull(aVar, "type must not be null");
        w<T> wVar = (w<T>) this.f11180b.get(aVar);
        if (wVar != null) {
            return wVar;
        }
        Map<r5.a<?>, w<?>> map = this.f11179a.get();
        boolean z9 = false;
        if (map == null) {
            map = new HashMap<>();
            this.f11179a.set(map);
            z9 = true;
        } else {
            w<T> wVar2 = (w<T>) map.get(aVar);
            if (wVar2 != null) {
                return wVar2;
            }
        }
        w<T> wVar3 = null;
        try {
            f fVar = new f();
            map.put(aVar, fVar);
            Iterator<x> it = this.f11183e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                wVar3 = it.next().c(this, aVar);
                if (wVar3 != null) {
                    break;
                }
            }
            if (wVar3 != null) {
                if (z9) {
                    this.f11180b.putAll(map);
                }
                return wVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } finally {
            if (z9) {
                this.f11179a.remove();
            }
        }
    }

    public <T> w<T> m(x xVar, r5.a<T> aVar) {
        if (!this.f11183e.contains(xVar)) {
            xVar = this.f11182d;
        }
        boolean z9 = false;
        for (x xVar2 : this.f11183e) {
            if (z9) {
                w<T> c10 = xVar2.c(this, aVar);
                if (c10 != null) {
                    return c10;
                }
            } else if (xVar2 == xVar) {
                z9 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public s5.a o(Reader reader) {
        s5.a aVar = new s5.a(reader);
        aVar.V(this.f11192n);
        return aVar;
    }

    public s5.c p(Writer writer) {
        if (this.f11189k) {
            writer.write(")]}'\n");
        }
        s5.c cVar = new s5.c(writer);
        if (this.f11191m) {
            cVar.I("  ");
        }
        cVar.G(this.f11190l);
        cVar.J(this.f11192n);
        cVar.K(this.f11187i);
        return cVar;
    }

    public String q(Object obj) {
        return obj == null ? s(l.f11210e) : r(obj, obj.getClass());
    }

    public String r(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        t(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String s(j jVar) {
        StringWriter stringWriter = new StringWriter();
        v(jVar, stringWriter);
        return stringWriter.toString();
    }

    public void t(Object obj, Type type, Appendable appendable) {
        try {
            u(obj, type, p(m5.m.c(appendable)));
        } catch (IOException e10) {
            throw new k(e10);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f11187i + ",factories:" + this.f11183e + ",instanceCreators:" + this.f11181c + "}";
    }

    public void u(Object obj, Type type, s5.c cVar) {
        w l10 = l(r5.a.b(type));
        boolean r9 = cVar.r();
        cVar.J(true);
        boolean p10 = cVar.p();
        cVar.G(this.f11190l);
        boolean n10 = cVar.n();
        cVar.K(this.f11187i);
        try {
            try {
                l10.d(cVar, obj);
            } catch (IOException e10) {
                throw new k(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            cVar.J(r9);
            cVar.G(p10);
            cVar.K(n10);
        }
    }

    public void v(j jVar, Appendable appendable) {
        try {
            w(jVar, p(m5.m.c(appendable)));
        } catch (IOException e10) {
            throw new k(e10);
        }
    }

    public void w(j jVar, s5.c cVar) {
        boolean r9 = cVar.r();
        cVar.J(true);
        boolean p10 = cVar.p();
        cVar.G(this.f11190l);
        boolean n10 = cVar.n();
        cVar.K(this.f11187i);
        try {
            try {
                m5.m.b(jVar, cVar);
            } catch (IOException e10) {
                throw new k(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            cVar.J(r9);
            cVar.G(p10);
            cVar.K(n10);
        }
    }
}
