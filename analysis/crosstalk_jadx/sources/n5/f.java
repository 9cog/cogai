package n5;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class f extends s5.a {

    /* renamed from: x  reason: collision with root package name */
    private static final Reader f11904x = new a();

    /* renamed from: y  reason: collision with root package name */
    private static final Object f11905y = new Object();

    /* renamed from: t  reason: collision with root package name */
    private Object[] f11906t;

    /* renamed from: u  reason: collision with root package name */
    private int f11907u;

    /* renamed from: v  reason: collision with root package name */
    private String[] f11908v;

    /* renamed from: w  reason: collision with root package name */
    private int[] f11909w;

    /* loaded from: classes.dex */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11910a;

        static {
            int[] iArr = new int[s5.b.values().length];
            f11910a = iArr;
            try {
                iArr[s5.b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11910a[s5.b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11910a[s5.b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11910a[s5.b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void c0(s5.b bVar) {
        if (Q() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Q() + z());
    }

    private String e0(boolean z9) {
        c0(s5.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) f0()).next();
        String str = (String) entry.getKey();
        this.f11908v[this.f11907u - 1] = z9 ? "<skipped>" : str;
        i0(entry.getValue());
        return str;
    }

    private Object f0() {
        return this.f11906t[this.f11907u - 1];
    }

    private Object g0() {
        Object[] objArr = this.f11906t;
        int i10 = this.f11907u - 1;
        this.f11907u = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private void i0(Object obj) {
        int i10 = this.f11907u;
        Object[] objArr = this.f11906t;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f11906t = Arrays.copyOf(objArr, i11);
            this.f11909w = Arrays.copyOf(this.f11909w, i11);
            this.f11908v = (String[]) Arrays.copyOf(this.f11908v, i11);
        }
        Object[] objArr2 = this.f11906t;
        int i12 = this.f11907u;
        this.f11907u = i12 + 1;
        objArr2[i12] = obj;
    }

    private String r(boolean z9) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f11907u;
            if (i10 >= i11) {
                return sb.toString();
            }
            Object[] objArr = this.f11906t;
            Object obj = objArr[i10];
            if (obj instanceof k5.g) {
                i10++;
                if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                    int i12 = this.f11909w[i10];
                    if (z9 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                        i12--;
                    }
                    sb.append('[');
                    sb.append(i12);
                    sb.append(']');
                }
            } else if ((obj instanceof k5.m) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                sb.append('.');
                String str = this.f11908v[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
            i10++;
        }
    }

    private String z() {
        return " at path " + p();
    }

    @Override // s5.a
    public boolean B() {
        c0(s5.b.BOOLEAN);
        boolean x9 = ((k5.o) g0()).x();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return x9;
    }

    @Override // s5.a
    public double D() {
        s5.b Q = Q();
        s5.b bVar = s5.b.NUMBER;
        if (Q != bVar && Q != s5.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + Q + z());
        }
        double y9 = ((k5.o) f0()).y();
        if (!v() && (Double.isNaN(y9) || Double.isInfinite(y9))) {
            throw new s5.d("JSON forbids NaN and infinities: " + y9);
        }
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return y9;
    }

    @Override // s5.a
    public int F() {
        s5.b Q = Q();
        s5.b bVar = s5.b.NUMBER;
        if (Q != bVar && Q != s5.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + Q + z());
        }
        int z9 = ((k5.o) f0()).z();
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return z9;
    }

    @Override // s5.a
    public long G() {
        s5.b Q = Q();
        s5.b bVar = s5.b.NUMBER;
        if (Q != bVar && Q != s5.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + Q + z());
        }
        long A = ((k5.o) f0()).A();
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return A;
    }

    @Override // s5.a
    public String I() {
        return e0(false);
    }

    @Override // s5.a
    public void K() {
        c0(s5.b.NULL);
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // s5.a
    public String O() {
        s5.b Q = Q();
        s5.b bVar = s5.b.STRING;
        if (Q == bVar || Q == s5.b.NUMBER) {
            String C = ((k5.o) g0()).C();
            int i10 = this.f11907u;
            if (i10 > 0) {
                int[] iArr = this.f11909w;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return C;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Q + z());
    }

    @Override // s5.a
    public s5.b Q() {
        if (this.f11907u == 0) {
            return s5.b.END_DOCUMENT;
        }
        Object f02 = f0();
        if (f02 instanceof Iterator) {
            boolean z9 = this.f11906t[this.f11907u - 2] instanceof k5.m;
            Iterator it = (Iterator) f02;
            if (!it.hasNext()) {
                return z9 ? s5.b.END_OBJECT : s5.b.END_ARRAY;
            } else if (z9) {
                return s5.b.NAME;
            } else {
                i0(it.next());
                return Q();
            }
        } else if (f02 instanceof k5.m) {
            return s5.b.BEGIN_OBJECT;
        } else {
            if (f02 instanceof k5.g) {
                return s5.b.BEGIN_ARRAY;
            }
            if (f02 instanceof k5.o) {
                k5.o oVar = (k5.o) f02;
                if (oVar.G()) {
                    return s5.b.STRING;
                }
                if (oVar.D()) {
                    return s5.b.BOOLEAN;
                }
                if (oVar.F()) {
                    return s5.b.NUMBER;
                }
                throw new AssertionError();
            } else if (f02 instanceof k5.l) {
                return s5.b.NULL;
            } else {
                if (f02 == f11905y) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new s5.d("Custom JsonElement subclass " + f02.getClass().getName() + " is not supported");
            }
        }
    }

    @Override // s5.a
    public void a() {
        c0(s5.b.BEGIN_ARRAY);
        i0(((k5.g) f0()).iterator());
        this.f11909w[this.f11907u - 1] = 0;
    }

    @Override // s5.a
    public void a0() {
        int i10 = b.f11910a[Q().ordinal()];
        if (i10 == 1) {
            e0(true);
        } else if (i10 == 2) {
            i();
        } else if (i10 == 3) {
            l();
        } else if (i10 != 4) {
            g0();
            int i11 = this.f11907u;
            if (i11 > 0) {
                int[] iArr = this.f11909w;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
        }
    }

    @Override // s5.a
    public void b() {
        c0(s5.b.BEGIN_OBJECT);
        i0(((k5.m) f0()).y().iterator());
    }

    @Override // s5.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11906t = new Object[]{f11905y};
        this.f11907u = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k5.j d0() {
        s5.b Q = Q();
        if (Q != s5.b.NAME && Q != s5.b.END_ARRAY && Q != s5.b.END_OBJECT && Q != s5.b.END_DOCUMENT) {
            k5.j jVar = (k5.j) f0();
            a0();
            return jVar;
        }
        throw new IllegalStateException("Unexpected " + Q + " when reading a JsonElement.");
    }

    public void h0() {
        c0(s5.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) f0()).next();
        i0(entry.getValue());
        i0(new k5.o((String) entry.getKey()));
    }

    @Override // s5.a
    public void i() {
        c0(s5.b.END_ARRAY);
        g0();
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // s5.a
    public void l() {
        c0(s5.b.END_OBJECT);
        this.f11908v[this.f11907u - 1] = null;
        g0();
        g0();
        int i10 = this.f11907u;
        if (i10 > 0) {
            int[] iArr = this.f11909w;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // s5.a
    public String p() {
        return r(false);
    }

    @Override // s5.a
    public String t() {
        return r(true);
    }

    @Override // s5.a
    public String toString() {
        return f.class.getSimpleName() + z();
    }

    @Override // s5.a
    public boolean u() {
        s5.b Q = Q();
        return (Q == s5.b.END_OBJECT || Q == s5.b.END_ARRAY || Q == s5.b.END_DOCUMENT) ? false : true;
    }
}
