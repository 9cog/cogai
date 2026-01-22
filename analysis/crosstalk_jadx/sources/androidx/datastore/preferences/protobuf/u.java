package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.d0;
import androidx.datastore.preferences.protobuf.r0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class u<T extends b<T>> {

    /* renamed from: d  reason: collision with root package name */
    private static final u f3981d = new u(true);

    /* renamed from: a  reason: collision with root package name */
    private final j1<T, Object> f3982a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3983b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3984c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3985a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3986b;

        static {
            int[] iArr = new int[t1.b.values().length];
            f3986b = iArr;
            try {
                iArr[t1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3986b[t1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3986b[t1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3986b[t1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3986b[t1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3986b[t1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3986b[t1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3986b[t1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3986b[t1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3986b[t1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3986b[t1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3986b[t1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3986b[t1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3986b[t1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3986b[t1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3986b[t1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3986b[t1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3986b[t1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[t1.c.values().length];
            f3985a = iArr2;
            try {
                iArr2[t1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3985a[t1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3985a[t1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3985a[t1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3985a[t1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3985a[t1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3985a[t1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3985a[t1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f3985a[t1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b<T extends b<T>> extends Comparable<T> {
        int d();

        boolean h();

        t1.b j();

        t1.c s();

        boolean t();

        r0.a v(r0.a aVar, r0 r0Var);
    }

    private u() {
        this.f3982a = j1.q(16);
    }

    private u(j1<T, Object> j1Var) {
        this.f3982a = j1Var;
        t();
    }

    private u(boolean z9) {
        this(j1.q(0));
        t();
    }

    static void A(k kVar, t1.b bVar, Object obj) {
        switch (a.f3986b[bVar.ordinal()]) {
            case 1:
                kVar.r0(((Double) obj).doubleValue());
                return;
            case 2:
                kVar.z0(((Float) obj).floatValue());
                return;
            case 3:
                kVar.H0(((Long) obj).longValue());
                return;
            case 4:
                kVar.a1(((Long) obj).longValue());
                return;
            case 5:
                kVar.F0(((Integer) obj).intValue());
                return;
            case 6:
                kVar.x0(((Long) obj).longValue());
                return;
            case 7:
                kVar.v0(((Integer) obj).intValue());
                return;
            case 8:
                kVar.l0(((Boolean) obj).booleanValue());
                return;
            case 9:
                kVar.C0((r0) obj);
                return;
            case 10:
                kVar.J0((r0) obj);
                return;
            case 11:
                if (!(obj instanceof h)) {
                    kVar.V0((String) obj);
                    return;
                }
                break;
            case 12:
                if (!(obj instanceof h)) {
                    kVar.m0((byte[]) obj);
                    return;
                }
                break;
            case 13:
                kVar.Y0(((Integer) obj).intValue());
                return;
            case 14:
                kVar.N0(((Integer) obj).intValue());
                return;
            case 15:
                kVar.P0(((Long) obj).longValue());
                return;
            case 16:
                kVar.R0(((Integer) obj).intValue());
                return;
            case 17:
                kVar.T0(((Long) obj).longValue());
                return;
            case 18:
                kVar.t0(obj instanceof a0.c ? ((a0.c) obj).d() : ((Integer) obj).intValue());
                return;
            default:
                return;
        }
        kVar.p0((h) obj);
    }

    private static Object c(Object obj) {
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(t1.b bVar, int i10, Object obj) {
        int V = k.V(i10);
        if (bVar == t1.b.GROUP) {
            V *= 2;
        }
        return V + e(bVar, obj);
    }

    static int e(t1.b bVar, Object obj) {
        switch (a.f3986b[bVar.ordinal()]) {
            case 1:
                return k.j(((Double) obj).doubleValue());
            case 2:
                return k.r(((Float) obj).floatValue());
            case 3:
                return k.y(((Long) obj).longValue());
            case 4:
                return k.Z(((Long) obj).longValue());
            case 5:
                return k.w(((Integer) obj).intValue());
            case 6:
                return k.p(((Long) obj).longValue());
            case 7:
                return k.n(((Integer) obj).intValue());
            case 8:
                return k.e(((Boolean) obj).booleanValue());
            case 9:
                return k.t((r0) obj);
            case 10:
                return obj instanceof d0 ? k.B((d0) obj) : k.G((r0) obj);
            case 11:
                return obj instanceof h ? k.h((h) obj) : k.U((String) obj);
            case 12:
                return obj instanceof h ? k.h((h) obj) : k.f((byte[]) obj);
            case 13:
                return k.X(((Integer) obj).intValue());
            case 14:
                return k.M(((Integer) obj).intValue());
            case 15:
                return k.O(((Long) obj).longValue());
            case 16:
                return k.Q(((Integer) obj).intValue());
            case 17:
                return k.S(((Long) obj).longValue());
            case 18:
                return obj instanceof a0.c ? k.l(((a0.c) obj).d()) : k.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        t1.b j10 = bVar.j();
        int d10 = bVar.d();
        if (bVar.h()) {
            int i10 = 0;
            List<Object> list = (List) obj;
            if (bVar.t()) {
                for (Object obj2 : list) {
                    i10 += e(j10, obj2);
                }
                return k.V(d10) + i10 + k.K(i10);
            }
            for (Object obj3 : list) {
                i10 += d(j10, d10, obj3);
            }
            return i10;
        }
        return d(j10, d10, obj);
    }

    public static <T extends b<T>> u<T> h() {
        return f3981d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.s() != t1.c.MESSAGE || key.h() || key.t()) {
            return f(key, value);
        }
        boolean z9 = value instanceof d0;
        int d10 = entry.getKey().d();
        return z9 ? k.z(d10, (d0) value) : k.D(d10, (r0) value);
    }

    static int m(t1.b bVar, boolean z9) {
        if (z9) {
            return 2;
        }
        return bVar.i();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.s() == t1.c.MESSAGE) {
            boolean h10 = key.h();
            Object value = entry.getValue();
            if (h10) {
                for (r0 r0Var : (List) value) {
                    if (!r0Var.k()) {
                        return false;
                    }
                }
            } else if (!(value instanceof r0)) {
                if (value instanceof d0) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            } else if (!((r0) value).k()) {
                return false;
            }
        }
        return true;
    }

    private static boolean r(t1.b bVar, Object obj) {
        a0.a(obj);
        switch (a.f3985a[bVar.g().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof a0.c);
            case 9:
                return (obj instanceof r0) || (obj instanceof d0);
            default:
                return false;
        }
    }

    private void v(Map.Entry<T, Object> entry) {
        j1<T, Object> j1Var;
        Object c10;
        Object i10;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof d0) {
            value = ((d0) value).f();
        }
        if (key.h()) {
            Object i11 = i(key);
            if (i11 == null) {
                i11 = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) i11).add(c(obj));
            }
            this.f3982a.put(key, i11);
            return;
        }
        if (key.s() != t1.c.MESSAGE || (i10 = i(key)) == null) {
            j1Var = this.f3982a;
            c10 = c(value);
        } else {
            c10 = key.v(((r0) i10).d(), (r0) value).build();
            j1Var = this.f3982a;
        }
        j1Var.put(key, c10);
    }

    public static <T extends b<T>> u<T> w() {
        return new u<>();
    }

    private void y(t1.b bVar, Object obj) {
        if (!r(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void z(k kVar, t1.b bVar, int i10, Object obj) {
        if (bVar == t1.b.GROUP) {
            kVar.A0(i10, (r0) obj);
            return;
        }
        kVar.W0(i10, m(bVar, false));
        A(kVar, bVar, obj);
    }

    public void a(T t9, Object obj) {
        List list;
        if (!t9.h()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        y(t9.j(), obj);
        Object i10 = i(t9);
        if (i10 == null) {
            list = new ArrayList();
            this.f3982a.put(t9, list);
        } else {
            list = (List) i10;
        }
        list.add(obj);
    }

    /* renamed from: b */
    public u<T> clone() {
        u<T> w9 = w();
        for (int i10 = 0; i10 < this.f3982a.k(); i10++) {
            Map.Entry<T, Object> j10 = this.f3982a.j(i10);
            w9.x(j10.getKey(), j10.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f3982a.m()) {
            w9.x(entry.getKey(), entry.getValue());
        }
        w9.f3984c = this.f3984c;
        return w9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f3982a.equals(((u) obj).f3982a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Iterator<Map.Entry<T, Object>> g() {
        return this.f3984c ? new d0.c(this.f3982a.h().iterator()) : this.f3982a.h().iterator();
    }

    public int hashCode() {
        return this.f3982a.hashCode();
    }

    public Object i(T t9) {
        Object obj = this.f3982a.get(t9);
        return obj instanceof d0 ? ((d0) obj).f() : obj;
    }

    public int j() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f3982a.k(); i11++) {
            i10 += k(this.f3982a.j(i11));
        }
        for (Map.Entry<T, Object> entry : this.f3982a.m()) {
            i10 += k(entry);
        }
        return i10;
    }

    public int l() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f3982a.k(); i11++) {
            Map.Entry<T, Object> j10 = this.f3982a.j(i11);
            i10 += f(j10.getKey(), j10.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f3982a.m()) {
            i10 += f(entry.getKey(), entry.getValue());
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f3982a.isEmpty();
    }

    public boolean o() {
        return this.f3983b;
    }

    public boolean p() {
        for (int i10 = 0; i10 < this.f3982a.k(); i10++) {
            if (!q(this.f3982a.j(i10))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f3982a.m()) {
            if (!q(entry)) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        return this.f3984c ? new d0.c(this.f3982a.entrySet().iterator()) : this.f3982a.entrySet().iterator();
    }

    public void t() {
        if (this.f3983b) {
            return;
        }
        this.f3982a.p();
        this.f3983b = true;
    }

    public void u(u<T> uVar) {
        for (int i10 = 0; i10 < uVar.f3982a.k(); i10++) {
            v(uVar.f3982a.j(i10));
        }
        for (Map.Entry<T, Object> entry : uVar.f3982a.m()) {
            v(entry);
        }
    }

    public void x(T t9, Object obj) {
        if (!t9.h()) {
            y(t9.j(), obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            ArrayList<Object> arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            for (Object obj2 : arrayList) {
                y(t9.j(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof d0) {
            this.f3984c = true;
        }
        this.f3982a.put(t9, obj);
    }
}
