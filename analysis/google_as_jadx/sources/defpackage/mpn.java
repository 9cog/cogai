package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mpn  reason: default package */
/* loaded from: classes.dex */
public final class mpn implements mpz {
    public static final int[] a = new int[0];
    public static final Unsafe b = mqo.j();
    private final int[] c;
    private final Object[] d;
    private final int e;
    private final int f;
    private final mpk g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final mqi m;

    public mpn(int[] iArr, Object[] objArr, int i, int i2, mpk mpkVar, int[] iArr2, int i3, int i4, mqi mqiVar, mic micVar) {
        this.c = iArr;
        this.d = objArr;
        this.e = i;
        this.f = i2;
        this.i = mpkVar instanceof mnz;
        boolean z = false;
        if (micVar != null && (mpkVar instanceof mnv)) {
            z = true;
        }
        this.h = z;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = mqiVar;
        this.g = mpkVar;
    }

    private final Object A(Object obj, int i, Object obj2, mqi mqiVar, Object obj3) {
        int p = p(i);
        Object h = mqo.h(obj, w(v(i)));
        if (h == null) {
            return obj2;
        }
        mod y = y(i);
        if (y == null) {
            return obj2;
        }
        mpe o = mic.o(B(i));
        Iterator it = ((mpf) h).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!y.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = mqiVar.b(obj3);
                }
                int d = nzl.d(o, entry.getKey(), entry.getValue());
                mmy mmyVar = mmy.b;
                byte[] bArr = new byte[d];
                mnh af = mnh.af(bArr);
                try {
                    nzl.e(af, o, entry.getKey(), entry.getValue());
                    mqiVar.c(obj2, p, mic.y(af, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private final Object B(int i) {
        int i2 = i / 3;
        return this.d[i2 + i2];
    }

    private final Object C(Object obj, int i) {
        mpz z = z(i);
        long w = w(v(i));
        if (!N(obj, i)) {
            return z.e();
        }
        Object object = b.getObject(obj, w);
        if (Q(object)) {
            return object;
        }
        Object e = z.e();
        if (object != null) {
            z.h(e, object);
        }
        return e;
    }

    private final Object D(Object obj, int i, int i2) {
        mpz z = z(i2);
        if (!R(obj, i, i2)) {
            return z.e();
        }
        Object object = b.getObject(obj, w(v(i2)));
        if (Q(object)) {
            return object;
        }
        Object e = z.e();
        if (object != null) {
            z.h(e, object);
        }
        return e;
    }

    private static void E(Object obj) {
        if (Q(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
    }

    private final void F(Object obj, Object obj2, int i) {
        if (!N(obj2, i)) {
            return;
        }
        long w = w(v(i));
        Unsafe unsafe = b;
        Object object = unsafe.getObject(obj2, w);
        if (object != null) {
            mpz z = z(i);
            if (!N(obj, i)) {
                if (!Q(object)) {
                    unsafe.putObject(obj, w, object);
                } else {
                    Object e = z.e();
                    z.h(e, object);
                    unsafe.putObject(obj, w, e);
                }
                H(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, w);
            if (!Q(object2)) {
                Object e2 = z.e();
                z.h(e2, object2);
                unsafe.putObject(obj, w, e2);
                object2 = e2;
            }
            z.h(object2, object);
            return;
        }
        int p = p(i);
        String obj3 = obj2.toString();
        throw new IllegalStateException("Source subfield " + p + " is present but null: " + obj3);
    }

    private final void G(Object obj, Object obj2, int i) {
        int p = p(i);
        if (!R(obj2, p, i)) {
            return;
        }
        long w = w(v(i));
        Unsafe unsafe = b;
        Object object = unsafe.getObject(obj2, w);
        if (object != null) {
            mpz z = z(i);
            if (!R(obj, p, i)) {
                if (!Q(object)) {
                    unsafe.putObject(obj, w, object);
                } else {
                    Object e = z.e();
                    z.h(e, object);
                    unsafe.putObject(obj, w, e);
                }
                I(obj, p, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, w);
            if (!Q(object2)) {
                Object e2 = z.e();
                z.h(e2, object2);
                unsafe.putObject(obj, w, e2);
                object2 = e2;
            }
            z.h(object2, object);
            return;
        }
        int p2 = p(i);
        String obj3 = obj2.toString();
        throw new IllegalStateException("Source subfield " + p2 + " is present but null: " + obj3);
    }

    private final void H(Object obj, int i) {
        int s = s(i);
        long j = 1048575 & s;
        if (j == 1048575) {
            return;
        }
        mqo.s(obj, j, (1 << (s >>> 20)) | mqo.d(obj, j));
    }

    private final void I(Object obj, int i, int i2) {
        mqo.s(obj, s(i2) & 1048575, i);
    }

    private final void J(Object obj, int i, Object obj2) {
        b.putObject(obj, w(v(i)), obj2);
        H(obj, i);
    }

    private final void K(Object obj, int i, int i2, Object obj2) {
        b.putObject(obj, w(v(i2)), obj2);
        I(obj, i, i2);
    }

    private final boolean L(Object obj, Object obj2, int i) {
        if (N(obj, i) == N(obj2, i)) {
            return true;
        }
        return false;
    }

    private static boolean M(int i) {
        if ((i & 536870912) != 0) {
            return true;
        }
        return false;
    }

    private final boolean N(Object obj, int i) {
        int s = s(i);
        long j = 1048575 & s;
        if (j == 1048575) {
            int v = v(i);
            long w = w(v);
            switch (u(v)) {
                case 0:
                    if (Double.doubleToRawLongBits(mqo.b(obj, w)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(mqo.c(obj, w)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (mqo.f(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (mqo.f(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case Barcode.PRODUCT /* 5 */:
                    if (mqo.f(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case Barcode.SMS /* 6 */:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case Barcode.TEXT /* 7 */:
                    return mqo.w(obj, w);
                case 8:
                    Object h = mqo.h(obj, w);
                    if (h instanceof String) {
                        if (((String) h).isEmpty()) {
                            return false;
                        }
                        return true;
                    } else if (h instanceof mmy) {
                        if (mmy.b.equals(h)) {
                            return false;
                        }
                        return true;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case Barcode.WIFI /* 9 */:
                    if (mqo.h(obj, w) == null) {
                        return false;
                    }
                    return true;
                case Barcode.GEO /* 10 */:
                    if (mmy.b.equals(mqo.h(obj, w))) {
                        return false;
                    }
                    return true;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case Barcode.BOARDING_PASS /* 13 */:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (mqo.f(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (mqo.d(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (mqo.f(obj, w) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (mqo.h(obj, w) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (s >>> 20)) & mqo.d(obj, j)) == 0) {
            return false;
        } else {
            return true;
        }
    }

    private final boolean O(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return N(obj, i);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    private static boolean P(Object obj, int i, mpz mpzVar) {
        return mpzVar.k(mqo.h(obj, w(i)));
    }

    private static boolean Q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof mnz) {
            return ((mnz) obj).isMutable();
        }
        return true;
    }

    private final boolean R(Object obj, int i, int i2) {
        if (mqo.d(obj, s(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static boolean S(Object obj, long j) {
        return ((Boolean) mqo.h(obj, j)).booleanValue();
    }

    private final void T(Object obj, int i, mnd mndVar) {
        if (M(i)) {
            mqo.u(obj, w(i), mndVar.v());
        } else if (this.i) {
            mqo.u(obj, w(i), mndVar.u());
        } else {
            mqo.u(obj, w(i), mndVar.o());
        }
    }

    private static final int U(byte[] bArr, int i, int i2, mqr mqrVar, Class cls, mmn mmnVar) {
        int i3;
        boolean z;
        mqr mqrVar2 = mqr.DOUBLE;
        switch (mqrVar.ordinal()) {
            case 0:
                i3 = i + 8;
                mmnVar.c = Double.valueOf(mmo.a(bArr, i));
                break;
            case 1:
                i3 = i + 4;
                mmnVar.c = Float.valueOf(mmo.b(bArr, i));
                break;
            case 2:
            case 3:
                int p = mmo.p(bArr, i, mmnVar);
                mmnVar.c = Long.valueOf(mmnVar.b);
                return p;
            case 4:
            case Barcode.DRIVER_LICENSE /* 12 */:
            case Barcode.BOARDING_PASS /* 13 */:
                int m = mmo.m(bArr, i, mmnVar);
                mmnVar.c = Integer.valueOf(mmnVar.a);
                return m;
            case Barcode.PRODUCT /* 5 */:
            case 15:
                i3 = i + 8;
                mmnVar.c = Long.valueOf(mmo.t(bArr, i));
                break;
            case Barcode.SMS /* 6 */:
            case 14:
                i3 = i + 4;
                mmnVar.c = Integer.valueOf(mmo.d(bArr, i));
                break;
            case Barcode.TEXT /* 7 */:
                int p2 = mmo.p(bArr, i, mmnVar);
                if (mmnVar.b != 0) {
                    z = true;
                } else {
                    z = false;
                }
                mmnVar.c = Boolean.valueOf(z);
                return p2;
            case 8:
                return mmo.k(bArr, i, mmnVar);
            case Barcode.WIFI /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case Barcode.GEO /* 10 */:
                return mmo.f(mpt.a.a(cls), bArr, i, i2, mmnVar);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return mmo.c(bArr, i, mmnVar);
            case 16:
                int m2 = mmo.m(bArr, i, mmnVar);
                mmnVar.c = Integer.valueOf(mnc.F(mmnVar.a));
                return m2;
            case 17:
                int p3 = mmo.p(bArr, i, mmnVar);
                mmnVar.c = Long.valueOf(mnc.G(mmnVar.b));
                return p3;
        }
        return i3;
    }

    private static final void V(int i, Object obj, nzl nzlVar) {
        if (obj instanceof String) {
            nzlVar.w(i, (String) obj);
        } else {
            nzlVar.h(i, (mmy) obj);
        }
    }

    static mqj d(Object obj) {
        mnz mnzVar = (mnz) obj;
        mqj mqjVar = mnzVar.unknownFields;
        if (mqjVar == mqj.a) {
            mqj mqjVar2 = new mqj();
            mnzVar.unknownFields = mqjVar2;
            return mqjVar2;
        }
        return mqjVar;
    }

    public static Field f(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static double n(Object obj, long j) {
        return ((Double) mqo.h(obj, j)).doubleValue();
    }

    private static float o(Object obj, long j) {
        return ((Float) mqo.h(obj, j)).floatValue();
    }

    private final int p(int i) {
        return this.c[i];
    }

    private static int q(Object obj, long j) {
        return ((Integer) mqo.h(obj, j)).intValue();
    }

    private final int r(int i) {
        if (i >= this.e && i <= this.f) {
            return t(i, 0);
        }
        return -1;
    }

    private final int s(int i) {
        return this.c[i + 2];
    }

    private final int t(int i, int i2) {
        int length = (this.c.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int p = p(i4);
            if (i == p) {
                return i4;
            }
            if (i < p) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int u(int i) {
        return (i >>> 20) & 255;
    }

    private final int v(int i) {
        return this.c[i + 1];
    }

    private static long w(int i) {
        return i & 1048575;
    }

    private static long x(Object obj, long j) {
        return ((Long) mqo.h(obj, j)).longValue();
    }

    private final mod y(int i) {
        int i2 = i / 3;
        return (mod) this.d[i2 + i2 + 1];
    }

    private final mpz z(int i) {
        Object[] objArr = this.d;
        int i2 = i / 3;
        int i3 = i2 + i2;
        mpz mpzVar = (mpz) objArr[i3];
        if (mpzVar != null) {
            return mpzVar;
        }
        mpz a2 = mpt.a.a((Class) objArr[i3 + 1]);
        this.d[i3] = a2;
        return a2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.mpz
    public final int a(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        int as;
        int j;
        int l;
        int size;
        int size2;
        int l2;
        int Y;
        int Y2;
        int X;
        int X2;
        int Y3;
        int R;
        int i5;
        int Y4;
        int aa;
        int i6;
        int i7;
        Unsafe unsafe = b;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < this.c.length) {
            int v = v(i11);
            int u = u(v);
            int p = p(i11);
            int i13 = this.c[i11 + 2];
            int i14 = i13 & i8;
            if (u <= 17) {
                if (i14 != i9) {
                    if (i14 == i8) {
                        i7 = 0;
                    } else {
                        i7 = unsafe.getInt(obj, i14);
                    }
                    i10 = i7;
                    i9 = i14;
                }
                i = i9;
                i2 = i10;
                i3 = 1 << (i13 >>> 20);
            } else {
                i = i9;
                i2 = i10;
                i3 = 0;
            }
            long w = w(v);
            if (u >= mno.DOUBLE_LIST_PACKED.Z) {
                int i15 = mno.SINT64_LIST_PACKED.Z;
            }
            switch (u) {
                case 0:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.as(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.av(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.M(p, unsafe.getLong(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.ab(p, unsafe.getLong(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.K(p, unsafe.getInt(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.PRODUCT /* 5 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.au(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.SMS /* 6 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.at(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.TEXT /* 7 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.ar(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    int i16 = i11;
                    i4 = i16;
                    if (O(obj, i16, i, i2, i3)) {
                        Object object = unsafe.getObject(obj, w);
                        if (object instanceof mmy) {
                            as = mnh.G(p, (mmy) object);
                        } else {
                            as = mnh.W(p, (String) object);
                        }
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.WIFI /* 9 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mqa.c(p, unsafe.getObject(obj, w), z(i4));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.GEO /* 10 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.G(p, (mmy) unsafe.getObject(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.CALENDAR_EVENT /* 11 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.Z(p, unsafe.getInt(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.DRIVER_LICENSE /* 12 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.I(p, unsafe.getInt(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case Barcode.BOARDING_PASS /* 13 */:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.aw(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.ax(p);
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    i4 = i11;
                    if (O(obj, i4, i, i2, i3)) {
                        as = mnh.S(p, unsafe.getInt(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int i17 = i11;
                    i4 = i17;
                    if (O(obj, i17, i, i2, i3)) {
                        as = mnh.U(p, unsafe.getLong(obj, w));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    i4 = i11;
                    if (O(obj, i11, i, i2, i3)) {
                        as = mnh.J(p, (mpk) unsafe.getObject(obj, w), z(i4));
                        i12 += as;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    j = mqa.j(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 19:
                    j = mqa.i(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, w);
                    mqi mqiVar = mqa.a;
                    if (list.size() != 0) {
                        l = mqa.l(list);
                        size = list.size() * mnh.Y(p);
                        i5 = l + size;
                        i12 += i5;
                        i4 = i11;
                        break;
                    }
                    i5 = 0;
                    i12 += i5;
                    i4 = i11;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar2 = mqa.a;
                    size2 = list2.size();
                    if (size2 != 0) {
                        l2 = mqa.l(list2);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar3 = mqa.a;
                    size2 = list3.size();
                    if (size2 != 0) {
                        l2 = mqa.k(list3);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 23:
                    j = mqa.j(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 24:
                    j = mqa.i(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 25:
                    mqi mqiVar4 = mqa.a;
                    int size3 = ((List) unsafe.getObject(obj, w)).size();
                    if (size3 != 0) {
                        j = size3 * mnh.ar(p);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 26:
                    List list4 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar5 = mqa.a;
                    int size4 = list4.size();
                    if (size4 != 0) {
                        Y2 = mnh.Y(p) * size4;
                        if (list4 instanceof moy) {
                            moy moyVar = (moy) list4;
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object c = moyVar.c();
                                if (c instanceof mmy) {
                                    X2 = mnh.H((mmy) c);
                                } else {
                                    X2 = mnh.X((String) c);
                                }
                                Y2 += X2;
                            }
                        } else {
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object obj2 = list4.get(i19);
                                if (obj2 instanceof mmy) {
                                    X = mnh.H((mmy) obj2);
                                } else {
                                    X = mnh.X((String) obj2);
                                }
                                Y2 += X;
                            }
                        }
                        i12 += Y2;
                        i4 = i11;
                        break;
                    }
                    Y2 = 0;
                    i12 += Y2;
                    i4 = i11;
                case 27:
                    List list5 = (List) unsafe.getObject(obj, w);
                    mpz z = z(i11);
                    mqi mqiVar6 = mqa.a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        Y3 = 0;
                    } else {
                        Y3 = mnh.Y(p) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            Object obj3 = list5.get(i20);
                            if (obj3 instanceof mox) {
                                R = mnh.O((mox) obj3);
                            } else {
                                R = mnh.R((mpk) obj3, z);
                            }
                            Y3 += R;
                        }
                    }
                    i12 += Y3;
                    i4 = i11;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar7 = mqa.a;
                    int size6 = list6.size();
                    if (size6 != 0) {
                        i5 = size6 * mnh.Y(p);
                        for (int i21 = 0; i21 < list6.size(); i21++) {
                            i5 += mnh.H((mmy) list6.get(i21));
                        }
                        i12 += i5;
                        i4 = i11;
                        break;
                    }
                    i5 = 0;
                    i12 += i5;
                    i4 = i11;
                case 29:
                    List list7 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar8 = mqa.a;
                    size2 = list7.size();
                    if (size2 != 0) {
                        l2 = mqa.f(list7);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 30:
                    List list8 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar9 = mqa.a;
                    size2 = list8.size();
                    if (size2 != 0) {
                        l2 = mqa.k(list8);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 31:
                    j = mqa.i(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 32:
                    j = mqa.j(p, (List) unsafe.getObject(obj, w));
                    i12 += j;
                    i4 = i11;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar10 = mqa.a;
                    size2 = list9.size();
                    if (size2 != 0) {
                        l2 = mqa.d(list9);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 34:
                    List list10 = (List) unsafe.getObject(obj, w);
                    mqi mqiVar11 = mqa.a;
                    size2 = list10.size();
                    if (size2 != 0) {
                        l2 = mqa.e(list10);
                        Y = mnh.Y(p);
                        j = l2 + (size2 * Y);
                        i12 += j;
                        i4 = i11;
                        break;
                    }
                    j = 0;
                    i12 += j;
                    i4 = i11;
                case 35:
                    size = mqa.b((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 36:
                    size = mqa.a((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 37:
                    size = mqa.l((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 38:
                    size = mqa.l((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 39:
                    size = mqa.k((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 40:
                    size = mqa.b((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 41:
                    size = mqa.a((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 42:
                    mqi mqiVar12 = mqa.a;
                    size = ((List) unsafe.getObject(obj, w)).size();
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 43:
                    size = mqa.f((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 44:
                    size = mqa.k((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 45:
                    size = mqa.a((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 46:
                    size = mqa.b((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 47:
                    size = mqa.d((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 48:
                    size = mqa.e((List) unsafe.getObject(obj, w));
                    if (size > 0) {
                        Y4 = mnh.Y(p);
                        aa = mnh.aa(size);
                        l = Y4 + aa;
                        i5 = l + size;
                        i12 += i5;
                    }
                    i4 = i11;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(obj, w);
                    mpz z2 = z(i11);
                    mqi mqiVar13 = mqa.a;
                    int size7 = list11.size();
                    if (size7 == 0) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            i6 += mnh.J(p, (mpk) list11.get(i22), z2);
                        }
                    }
                    i12 += i6;
                    i4 = i11;
                    break;
                case 50:
                    mpf mpfVar = (mpf) unsafe.getObject(obj, w);
                    nzl nzlVar = (nzl) B(i11);
                    if (!mpfVar.isEmpty()) {
                        Y2 = 0;
                        for (Map.Entry entry : mpfVar.entrySet()) {
                            Y2 += mnh.Y(p) + mnh.P(nzl.d((mpe) nzlVar.a, entry.getKey(), entry.getValue()));
                        }
                        i12 += Y2;
                        i4 = i11;
                        break;
                    }
                    Y2 = 0;
                    i12 += Y2;
                    i4 = i11;
                case 51:
                    if (R(obj, p, i11)) {
                        j = mnh.as(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 52:
                    if (R(obj, p, i11)) {
                        j = mnh.av(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 53:
                    if (R(obj, p, i11)) {
                        j = mnh.M(p, x(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 54:
                    if (R(obj, p, i11)) {
                        j = mnh.ab(p, x(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 55:
                    if (R(obj, p, i11)) {
                        j = mnh.K(p, q(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 56:
                    if (R(obj, p, i11)) {
                        j = mnh.au(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 57:
                    if (R(obj, p, i11)) {
                        j = mnh.at(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 58:
                    if (R(obj, p, i11)) {
                        j = mnh.ar(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 59:
                    if (R(obj, p, i11)) {
                        Object object2 = unsafe.getObject(obj, w);
                        if (object2 instanceof mmy) {
                            j = mnh.G(p, (mmy) object2);
                        } else {
                            j = mnh.W(p, (String) object2);
                        }
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 60:
                    if (R(obj, p, i11)) {
                        j = mqa.c(p, unsafe.getObject(obj, w), z(i11));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 61:
                    if (R(obj, p, i11)) {
                        j = mnh.G(p, (mmy) unsafe.getObject(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 62:
                    if (R(obj, p, i11)) {
                        j = mnh.Z(p, q(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 63:
                    if (R(obj, p, i11)) {
                        j = mnh.I(p, q(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 64:
                    if (R(obj, p, i11)) {
                        j = mnh.aw(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 65:
                    if (R(obj, p, i11)) {
                        j = mnh.ax(p);
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 66:
                    if (R(obj, p, i11)) {
                        j = mnh.S(p, q(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 67:
                    if (R(obj, p, i11)) {
                        j = mnh.U(p, x(obj, w));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                case 68:
                    if (R(obj, p, i11)) {
                        j = mnh.J(p, (mpk) unsafe.getObject(obj, w), z(i11));
                        i12 += j;
                    }
                    i4 = i11;
                    break;
                default:
                    i4 = i11;
                    break;
            }
            i11 = i4 + 3;
            i9 = i;
            i10 = i2;
            i8 = 1048575;
        }
        int a2 = i12 + mqi.f(obj).a();
        if (this.h) {
            mnn u2 = mic.u(obj);
            int i23 = u2.b.b;
            int i24 = 0;
            for (int i25 = 0; i25 < i23; i25++) {
                mqb mqbVar = (mqb) u2.b.d(i25);
                i24 += mnn.j((mnw) mqbVar.a, mqbVar.b);
            }
            for (Map.Entry entry2 : u2.b.a()) {
                i24 += mnn.j((mnw) entry2.getKey(), entry2.getValue());
            }
            return a2 + i24;
        }
        return a2;
    }

    @Override // defpackage.mpz
    public final int b(Object obj) {
        int i;
        int l;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.c.length; i4 += 3) {
            int v = v(i4);
            int p = p(i4);
            long w = w(v);
            int i5 = 37;
            switch (u(v)) {
                case 0:
                    i = i3 * 53;
                    long doubleToLongBits = Double.doubleToLongBits(mqo.b(obj, w));
                    byte[] bArr = mop.b;
                    l = a.l(doubleToLongBits);
                    i3 = i + l;
                    break;
                case 1:
                    i = i3 * 53;
                    l = Float.floatToIntBits(mqo.c(obj, w));
                    i3 = i + l;
                    break;
                case 2:
                    i = i3 * 53;
                    long f = mqo.f(obj, w);
                    byte[] bArr2 = mop.b;
                    l = a.l(f);
                    i3 = i + l;
                    break;
                case 3:
                    i = i3 * 53;
                    long f2 = mqo.f(obj, w);
                    byte[] bArr3 = mop.b;
                    l = a.l(f2);
                    i3 = i + l;
                    break;
                case 4:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i = i3 * 53;
                    long f3 = mqo.f(obj, w);
                    byte[] bArr4 = mop.b;
                    l = a.l(f3);
                    i3 = i + l;
                    break;
                case Barcode.SMS /* 6 */:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case Barcode.TEXT /* 7 */:
                    i = i3 * 53;
                    boolean w2 = mqo.w(obj, w);
                    byte[] bArr5 = mop.b;
                    l = a.g(w2);
                    i3 = i + l;
                    break;
                case 8:
                    i = i3 * 53;
                    l = ((String) mqo.h(obj, w)).hashCode();
                    i3 = i + l;
                    break;
                case Barcode.WIFI /* 9 */:
                    i2 = i3 * 53;
                    Object h = mqo.h(obj, w);
                    if (h != null) {
                        i5 = h.hashCode();
                    }
                    i3 = i2 + i5;
                    break;
                case Barcode.GEO /* 10 */:
                    i = i3 * 53;
                    l = mqo.h(obj, w).hashCode();
                    i3 = i + l;
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case 14:
                    i = i3 * 53;
                    long f4 = mqo.f(obj, w);
                    byte[] bArr6 = mop.b;
                    l = a.l(f4);
                    i3 = i + l;
                    break;
                case 15:
                    i = i3 * 53;
                    l = mqo.d(obj, w);
                    i3 = i + l;
                    break;
                case 16:
                    i = i3 * 53;
                    long f5 = mqo.f(obj, w);
                    byte[] bArr7 = mop.b;
                    l = a.l(f5);
                    i3 = i + l;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object h2 = mqo.h(obj, w);
                    if (h2 != null) {
                        i5 = h2.hashCode();
                    }
                    i3 = i2 + i5;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    l = mqo.h(obj, w).hashCode();
                    i3 = i + l;
                    break;
                case 50:
                    i = i3 * 53;
                    l = mqo.h(obj, w).hashCode();
                    i3 = i + l;
                    break;
                case 51:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long doubleToLongBits2 = Double.doubleToLongBits(n(obj, w));
                        byte[] bArr8 = mop.b;
                        l = a.l(doubleToLongBits2);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = Float.floatToIntBits(o(obj, w));
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long x = x(obj, w);
                        byte[] bArr9 = mop.b;
                        l = a.l(x);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long x2 = x(obj, w);
                        byte[] bArr10 = mop.b;
                        l = a.l(x2);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long x3 = x(obj, w);
                        byte[] bArr11 = mop.b;
                        l = a.l(x3);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        boolean S = S(obj, w);
                        byte[] bArr12 = mop.b;
                        l = a.g(S);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = ((String) mqo.h(obj, w)).hashCode();
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = mqo.h(obj, w).hashCode();
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = mqo.h(obj, w).hashCode();
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long x4 = x(obj, w);
                        byte[] bArr13 = mop.b;
                        l = a.l(x4);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = q(obj, w);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        long x5 = x(obj, w);
                        byte[] bArr14 = mop.b;
                        l = a.l(x5);
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (R(obj, p, i4)) {
                        i = i3 * 53;
                        l = mqo.h(obj, w).hashCode();
                        i3 = i + l;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + mqi.f(obj).hashCode();
        if (this.h) {
            return (hashCode * 53) + mic.u(obj).hashCode();
        }
        return hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0a86, code lost:
        throw new defpackage.mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0fc5, code lost:
        if (r5 == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0fc7, code lost:
        r33.putInt(r9, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0fcd, code lost:
        r12 = r8.k;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0fd3, code lost:
        if (r12 >= r8.l) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0fd5, code lost:
        r3 = A(r36, r8.j[r12], r3, r8.m, r36);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x0fe8, code lost:
        if (r3 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0fea, code lost:
        defpackage.mqi.g(r9, (defpackage.mqj) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x0fef, code lost:
        if (r7 != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0ff1, code lost:
        if (r11 != r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x0ffb, code lost:
        throw new defpackage.mor(r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0ffc, code lost:
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0ffe, code lost:
        if (r11 > r6) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x1000, code lost:
        if (r10 != r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x1002, code lost:
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x1008, code lost:
        throw new defpackage.mor(r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0d70 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0d87  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0f70  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0f76  */
    /* JADX WARN: Type inference failed for: r1v138, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x04fa -> B:185:0x04fb). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x05b9 -> B:219:0x05ba). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(Object obj, byte[] bArr, int i, int i2, int i3, mmn mmnVar) {
        mpn mpnVar;
        String str;
        Unsafe unsafe;
        int i4;
        Object obj2;
        Object obj3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int r;
        int i11;
        int i12;
        int i13;
        int i14;
        mmn mmnVar2;
        int i15;
        Object obj4;
        boolean z;
        int i16;
        int i17;
        int i18;
        mpn mpnVar2;
        Object obj5;
        int i19;
        int i20;
        Object valueOf;
        Object valueOf2;
        int i21;
        mpn mpnVar3;
        int i22;
        int i23;
        int i24;
        boolean z2;
        int i25;
        Unsafe unsafe2;
        mpn mpnVar4;
        int i26;
        mmn mmnVar3;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj6;
        int i31;
        int i32;
        boolean z3;
        int c;
        Object obj7;
        int i33;
        int i34;
        int i35;
        int i36;
        String str2;
        int i37;
        Object obj8;
        String str3;
        Unsafe unsafe3;
        int i38;
        int i39;
        Object obj9;
        Object obj10;
        moo mooVar;
        mmn mmnVar4;
        int i40;
        String str4;
        int i41;
        int i42;
        int m;
        Unsafe unsafe4;
        int i43;
        int m2;
        Object obj11;
        int i44;
        Unsafe unsafe5;
        mpn mpnVar5;
        int o;
        int i45;
        int m3;
        mpn mpnVar6 = this;
        Object obj12 = obj;
        byte[] bArr2 = bArr;
        int i46 = i2;
        mmn mmnVar5 = mmnVar;
        E(obj);
        Unsafe unsafe6 = b;
        int i47 = -1;
        int i48 = i;
        int i49 = -1;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        int i53 = 1048575;
        while (true) {
            if (i48 < i46) {
                int i54 = i48 + 1;
                byte b2 = bArr2[i48];
                if (b2 < 0) {
                    i10 = mmo.n(b2, bArr2, i54, mmnVar5);
                    i9 = mmnVar5.a;
                } else {
                    i9 = b2;
                    i10 = i54;
                }
                int i55 = i9 >>> 3;
                if (i55 > i49) {
                    r = (i55 < mpnVar6.e || i55 > mpnVar6.f) ? i47 : mpnVar6.t(i55, i50 / 3);
                } else {
                    r = mpnVar6.r(i55);
                }
                int i56 = r;
                if (i56 == i47) {
                    i11 = i52;
                    i12 = i53;
                    str = "Failed to parse the message.";
                    i13 = i55;
                    i14 = i47;
                    unsafe = unsafe6;
                    mmnVar2 = mmnVar5;
                    i15 = 0;
                    i6 = i10;
                    i7 = i9;
                    obj4 = obj12;
                } else {
                    int i57 = i9 & 7;
                    int[] iArr = mpnVar6.c;
                    int i58 = iArr[i56 + 1];
                    int i59 = i9;
                    int u = u(i58);
                    String str5 = "Failed to parse the message.";
                    long w = w(i58);
                    if (u <= 17) {
                        int i60 = iArr[i56 + 2];
                        int i61 = 1 << (i60 >>> 20);
                        int i62 = i60 & 1048575;
                        if (i62 != i53) {
                            if (i53 != 1048575) {
                                unsafe6.putInt(obj12, i53, i52);
                            }
                            i52 = i62 == 1048575 ? 0 : unsafe6.getInt(obj12, i62);
                            i21 = i62;
                        } else {
                            i21 = i53;
                        }
                        switch (u) {
                            case 0:
                                mpnVar4 = this;
                                i24 = i10;
                                i22 = i56;
                                z2 = true;
                                i23 = i59;
                                if (i57 != 1) {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5 && i5 != 0) {
                                        mpnVar = this;
                                        i4 = i2;
                                        obj3 = obj4;
                                        i52 = i11;
                                        i53 = i12;
                                        i8 = 1048575;
                                        obj2 = null;
                                        break;
                                    } else {
                                        if (this.h) {
                                            mnl mnlVar = mmnVar2.d;
                                            mnl mnlVar2 = mnl.a;
                                            mpt mptVar = mpt.a;
                                            if (mnlVar != mnl.a) {
                                                mpk mpkVar = this.g;
                                                mqi mqiVar = this.m;
                                                mnl mnlVar3 = mmnVar2.d;
                                                int i63 = mmo.a;
                                                mnx b3 = mnlVar3.b(mpkVar, i13);
                                                if (b3 == null) {
                                                    i19 = i13;
                                                    i48 = mmo.l(i7, bArr, i6, i2, d(obj), mmnVar);
                                                    mpnVar2 = this;
                                                    obj5 = obj;
                                                    i18 = i2;
                                                } else {
                                                    i19 = i13;
                                                    mnv mnvVar = (mnv) obj;
                                                    mnvVar.b();
                                                    mnn mnnVar = mnvVar.i;
                                                    if (b3.ad() == mqr.ENUM) {
                                                        i6 = mmo.m(bArr2, i6, mmnVar2);
                                                        int i64 = mmnVar2.a;
                                                        if (mso.b(i64) == null) {
                                                            mqa.h(mnvVar, i19, i64, null, mqiVar);
                                                            mpnVar2 = this;
                                                            obj5 = obj;
                                                            i18 = i2;
                                                            i17 = i7;
                                                            i48 = i6;
                                                            i16 = i19;
                                                            mmnVar5 = mmnVar;
                                                            i46 = i18;
                                                            mpnVar6 = mpnVar2;
                                                            obj12 = obj5;
                                                            i47 = i14;
                                                            i52 = i11;
                                                            i51 = i17;
                                                            i53 = i12;
                                                            i49 = i16;
                                                            i50 = i15;
                                                            unsafe6 = unsafe;
                                                            break;
                                                        } else {
                                                            valueOf2 = Integer.valueOf(i64);
                                                        }
                                                    } else {
                                                        switch (b3.ad().ordinal()) {
                                                            case 0:
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i20 = i6 + 8;
                                                                valueOf = Double.valueOf(mmo.a(bArr2, i6));
                                                                i6 = i20;
                                                                valueOf2 = valueOf;
                                                                if (!b3.ah()) {
                                                                    mnnVar.l(b3.d, valueOf2);
                                                                } else {
                                                                    mnnVar.m(b3.d, valueOf2);
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case 1:
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i20 = i6 + 4;
                                                                valueOf = Float.valueOf(mmo.b(bArr2, i6));
                                                                i6 = i20;
                                                                valueOf2 = valueOf;
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case 2:
                                                            case 3:
                                                                mmn mmnVar6 = mmnVar2;
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i6 = mmo.p(bArr2, i6, mmnVar6);
                                                                valueOf2 = Long.valueOf(mmnVar6.b);
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case 4:
                                                            case Barcode.DRIVER_LICENSE /* 12 */:
                                                                mmn mmnVar7 = mmnVar2;
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i6 = mmo.m(bArr2, i6, mmnVar7);
                                                                valueOf2 = Integer.valueOf(mmnVar7.a);
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case Barcode.PRODUCT /* 5 */:
                                                            case 15:
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i20 = i6 + 8;
                                                                valueOf = Long.valueOf(mmo.t(bArr2, i6));
                                                                i6 = i20;
                                                                valueOf2 = valueOf;
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case Barcode.SMS /* 6 */:
                                                            case 14:
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i20 = i6 + 4;
                                                                valueOf = Integer.valueOf(mmo.d(bArr2, i6));
                                                                i6 = i20;
                                                                valueOf2 = valueOf;
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case Barcode.TEXT /* 7 */:
                                                                mmn mmnVar8 = mmnVar2;
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i6 = mmo.p(bArr2, i6, mmnVar8);
                                                                valueOf2 = Boolean.valueOf(mmnVar8.b != 0 ? z : false);
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case 8:
                                                                mmn mmnVar9 = mmnVar2;
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                i6 = mmo.j(bArr2, i6, mmnVar9);
                                                                valueOf2 = mmnVar9.c;
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                            case Barcode.WIFI /* 9 */:
                                                                mmn mmnVar10 = mmnVar2;
                                                                i18 = i2;
                                                                int i65 = (i19 << 3) | 4;
                                                                mpz a2 = mpt.a.a(b3.c.getClass());
                                                                if (b3.ah()) {
                                                                    i48 = mmo.e(a2, bArr, i6, i2, i65, mmnVar);
                                                                    mnnVar.l(b3.d, mmnVar10.c);
                                                                    mpnVar2 = this;
                                                                    obj5 = obj;
                                                                    break;
                                                                } else {
                                                                    Object k = mnnVar.k(b3.d);
                                                                    if (k == null) {
                                                                        k = a2.e();
                                                                        mnnVar.m(b3.d, k);
                                                                    }
                                                                    i17 = i7;
                                                                    i16 = i19;
                                                                    i48 = mmo.q(k, a2, bArr, i6, i2, i65, mmnVar);
                                                                    mpnVar2 = this;
                                                                    obj5 = obj;
                                                                    break;
                                                                }
                                                            case Barcode.GEO /* 10 */:
                                                                mpz a3 = mpt.a.a(b3.c.getClass());
                                                                if (b3.ah()) {
                                                                    mmn mmnVar11 = mmnVar2;
                                                                    i18 = i2;
                                                                    i48 = mmo.f(a3, bArr2, i6, i18, mmnVar11);
                                                                    mnnVar.l(b3.d, mmnVar11.c);
                                                                } else {
                                                                    i18 = i2;
                                                                    Object k2 = mnnVar.k(b3.d);
                                                                    if (k2 == null) {
                                                                        k2 = a3.e();
                                                                        mnnVar.m(b3.d, k2);
                                                                    }
                                                                    i48 = mmo.r(k2, a3, bArr, i6, i2, mmnVar);
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                break;
                                                            case Barcode.CALENDAR_EVENT /* 11 */:
                                                                i6 = mmo.c(bArr2, i6, mmnVar2);
                                                                valueOf2 = mmnVar2.c;
                                                                break;
                                                            case Barcode.BOARDING_PASS /* 13 */:
                                                                throw new IllegalStateException("Shouldn't reach here.");
                                                            case 16:
                                                                i6 = mmo.m(bArr2, i6, mmnVar2);
                                                                valueOf2 = Integer.valueOf(mnc.F(mmnVar2.a));
                                                                break;
                                                            case 17:
                                                                i6 = mmo.p(bArr2, i6, mmnVar2);
                                                                valueOf2 = Long.valueOf(mnc.G(mmnVar2.b));
                                                                break;
                                                            default:
                                                                i17 = i7;
                                                                i16 = i19;
                                                                i18 = i2;
                                                                valueOf2 = null;
                                                                if (!b3.ah()) {
                                                                }
                                                                mpnVar2 = this;
                                                                obj5 = obj;
                                                                i48 = i6;
                                                                break;
                                                        }
                                                        mmnVar5 = mmnVar;
                                                        i46 = i18;
                                                        mpnVar6 = mpnVar2;
                                                        obj12 = obj5;
                                                        i47 = i14;
                                                        i52 = i11;
                                                        i51 = i17;
                                                        i53 = i12;
                                                        i49 = i16;
                                                        i50 = i15;
                                                        unsafe6 = unsafe;
                                                    }
                                                    i17 = i7;
                                                    i16 = i19;
                                                    i18 = i2;
                                                    if (!b3.ah()) {
                                                    }
                                                    mpnVar2 = this;
                                                    obj5 = obj;
                                                    i48 = i6;
                                                    mmnVar5 = mmnVar;
                                                    i46 = i18;
                                                    mpnVar6 = mpnVar2;
                                                    obj12 = obj5;
                                                    i47 = i14;
                                                    i52 = i11;
                                                    i51 = i17;
                                                    i53 = i12;
                                                    i49 = i16;
                                                    i50 = i15;
                                                    unsafe6 = unsafe;
                                                }
                                                i17 = i7;
                                                i16 = i19;
                                                mmnVar5 = mmnVar;
                                                i46 = i18;
                                                mpnVar6 = mpnVar2;
                                                obj12 = obj5;
                                                i47 = i14;
                                                i52 = i11;
                                                i51 = i17;
                                                i53 = i12;
                                                i49 = i16;
                                                i50 = i15;
                                                unsafe6 = unsafe;
                                            }
                                        }
                                        i16 = i13;
                                        i17 = i7;
                                        i18 = i2;
                                        mpnVar2 = this;
                                        obj5 = obj;
                                        i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                        mmnVar5 = mmnVar;
                                        i46 = i18;
                                        mpnVar6 = mpnVar2;
                                        obj12 = obj5;
                                        i47 = i14;
                                        i52 = i11;
                                        i51 = i17;
                                        i53 = i12;
                                        i49 = i16;
                                        i50 = i15;
                                        unsafe6 = unsafe;
                                    }
                                } else {
                                    i52 |= i61;
                                    mqo.q(obj12, w, mmo.a(bArr2, i24));
                                    i48 = i24 + 8;
                                    i46 = i2;
                                    i51 = i23;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = mpnVar4;
                                    i50 = i22;
                                    break;
                                }
                            case 1:
                                mpnVar4 = this;
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 5) {
                                    i48 = i24 + 4;
                                    i52 |= i61;
                                    mqo.r(obj12, w, mmo.b(bArr2, i24));
                                    i46 = i2;
                                    i51 = i23;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = mpnVar4;
                                    i50 = i22;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 0) {
                                    int i66 = i52 | i61;
                                    int p = mmo.p(bArr2, i24, mmnVar5);
                                    unsafe6.putLong(obj, w, mmnVar5.b);
                                    i51 = i23;
                                    i50 = i22;
                                    i52 = i66;
                                    i48 = p;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    i46 = i2;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case 4:
                            case Barcode.CALENDAR_EVENT /* 11 */:
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 0) {
                                    i52 |= i61;
                                    i48 = mmo.m(bArr2, i24, mmnVar5);
                                    unsafe6.putInt(obj12, w, mmnVar5.a);
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.PRODUCT /* 5 */:
                            case 14:
                                i24 = i10;
                                i23 = i59;
                                if (i57 == 1) {
                                    int i67 = i24 + 8;
                                    unsafe6.putLong(obj, w, mmo.t(bArr2, i24));
                                    i51 = i23;
                                    i50 = i56;
                                    i48 = i67;
                                    i52 = i61 | i52;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    i46 = i2;
                                    break;
                                } else {
                                    z2 = true;
                                    i25 = i56;
                                    unsafe2 = unsafe6;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.SMS /* 6 */:
                            case Barcode.BOARDING_PASS /* 13 */:
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 5) {
                                    i48 = i24 + 4;
                                    i52 |= i61;
                                    unsafe6.putInt(obj12, w, mmo.d(bArr2, i24));
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.TEXT /* 7 */:
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 0) {
                                    i52 |= i61;
                                    i48 = mmo.p(bArr2, i24, mmnVar5);
                                    mqo.m(obj12, w, mmnVar5.b != 0);
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case 8:
                                i24 = i10;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 2) {
                                    i52 |= i61;
                                    if (M(i58)) {
                                        i48 = mmo.k(bArr2, i24, mmnVar5);
                                    } else {
                                        i48 = mmo.j(bArr2, i24, mmnVar5);
                                    }
                                    unsafe6.putObject(obj12, w, mmnVar5.c);
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.WIFI /* 9 */:
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 2) {
                                    int i68 = i52 | i61;
                                    Object C = C(obj12, i22);
                                    i48 = mmo.r(C, z(i22), bArr, i10, i2, mmnVar);
                                    J(obj12, i22, C);
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i52 = i68;
                                    mpnVar6 = this;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    break;
                                } else {
                                    i24 = i10;
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.GEO /* 10 */:
                                mpnVar3 = this;
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 2) {
                                    i52 |= i61;
                                    i48 = mmo.c(bArr2, i10, mmnVar5);
                                    unsafe6.putObject(obj12, w, mmnVar5.c);
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i47 = -1;
                                    mpnVar6 = mpnVar3;
                                    i53 = i21;
                                    break;
                                } else {
                                    i24 = i10;
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case Barcode.DRIVER_LICENSE /* 12 */:
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 0) {
                                    i48 = mmo.m(bArr2, i10, mmnVar5);
                                    int i69 = mmnVar5.a;
                                    mpnVar3 = this;
                                    mod y = mpnVar3.y(i22);
                                    if ((i58 & Integer.MIN_VALUE) != 0 && y != null && !y.a(i69)) {
                                        d(obj).e(i23, Long.valueOf(i69));
                                    } else {
                                        i52 |= i61;
                                        unsafe6.putInt(obj12, w, i69);
                                    }
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i47 = -1;
                                    mpnVar6 = mpnVar3;
                                    i53 = i21;
                                    break;
                                } else {
                                    i24 = i10;
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case 15:
                                i22 = i56;
                                i23 = i59;
                                if (i57 == 0) {
                                    i52 |= i61;
                                    i48 = mmo.m(bArr2, i10, mmnVar5);
                                    unsafe6.putInt(obj12, w, mnc.F(mmnVar5.a));
                                    i46 = i2;
                                    i51 = i23;
                                    i50 = i22;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    break;
                                } else {
                                    i24 = i10;
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    z2 = true;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            case 16:
                                if (i57 == 0) {
                                    int p2 = mmo.p(bArr2, i10, mmnVar5);
                                    unsafe6.putLong(obj, w, mnc.G(mmnVar5.b));
                                    i51 = i59;
                                    i52 |= i61;
                                    i48 = p2;
                                    i50 = i56;
                                    i49 = i55;
                                    i53 = i21;
                                    i47 = -1;
                                    mpnVar6 = this;
                                    i46 = i2;
                                    break;
                                } else {
                                    i23 = i59;
                                    i24 = i10;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    i25 = i56;
                                    z2 = true;
                                    i14 = -1;
                                    unsafe2 = unsafe6;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                            default:
                                i24 = i10;
                                i22 = i56;
                                z2 = true;
                                i23 = i59;
                                if (i57 == 3) {
                                    int i70 = i52 | i61;
                                    Object C2 = C(obj12, i22);
                                    int q = mmo.q(C2, z(i22), bArr, i24, i2, (i55 << 3) | 4, mmnVar);
                                    J(obj12, i22, C2);
                                    i46 = i2;
                                    unsafe6 = unsafe6;
                                    mmnVar5 = mmnVar5;
                                    i51 = i23;
                                    i48 = q;
                                    i47 = -1;
                                    i49 = i55;
                                    i52 = i70;
                                    mpnVar6 = this;
                                    i50 = i22;
                                    i53 = i21;
                                    break;
                                } else {
                                    i25 = i22;
                                    unsafe2 = unsafe6;
                                    i14 = -1;
                                    i26 = i52;
                                    mmnVar3 = mmnVar5;
                                    z = z2;
                                    i6 = i24;
                                    i15 = i25;
                                    i7 = i23;
                                    obj4 = obj12;
                                    i11 = i26;
                                    unsafe = unsafe2;
                                    str = str5;
                                    i13 = i55;
                                    i12 = i21;
                                    i5 = i3;
                                    mmnVar2 = mmnVar3;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                    break;
                                }
                                break;
                        }
                    } else {
                        i11 = i52;
                        Unsafe unsafe7 = unsafe6;
                        mmn mmnVar12 = mmnVar5;
                        i14 = -1;
                        int i71 = i10;
                        mpn mpnVar7 = mpnVar6;
                        int i72 = i59;
                        i12 = i53;
                        if (u != 27) {
                            Unsafe unsafe8 = unsafe7;
                            if (u <= 49) {
                                long j = i58;
                                Unsafe unsafe9 = b;
                                moo mooVar2 = (moo) unsafe9.getObject(obj12, w);
                                if (mooVar2.c()) {
                                    obj10 = "";
                                    mooVar = mooVar2;
                                } else {
                                    int size = mooVar2.size();
                                    obj10 = "";
                                    moo d = mooVar2.d(size + size);
                                    unsafe9.putObject(obj12, w, d);
                                    mooVar = d;
                                }
                                switch (u) {
                                    case 18:
                                    case 35:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar3 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        i42 = i2;
                                        if (i57 != 2) {
                                            if (i57 == 1) {
                                                i48 = i40 + 8;
                                                int i73 = mmo.a;
                                                mni mniVar = (mni) mooVar3;
                                                mniVar.f(mmo.a(bArr2, i40));
                                                while (i48 < i42) {
                                                    int m4 = mmo.m(bArr2, i48, mmnVar4);
                                                    if (i72 != mmnVar4.a) {
                                                        mmnVar5 = mmnVar;
                                                        break;
                                                    } else {
                                                        mniVar.f(mmo.a(bArr2, m4));
                                                        i48 = m4 + 8;
                                                        mmnVar4 = mmnVar;
                                                    }
                                                }
                                                mmnVar5 = mmnVar;
                                            }
                                            mmnVar5 = mmnVar;
                                            i48 = i40;
                                            break;
                                        } else {
                                            i48 = mmo.h(bArr2, i40, mooVar3, mmnVar4);
                                            mmnVar5 = mmnVar4;
                                            break;
                                        }
                                    case 19:
                                    case 36:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar4 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        i42 = i2;
                                        if (i57 != 2) {
                                            if (i57 == 5) {
                                                i48 = i40 + 4;
                                                int i74 = mmo.a;
                                                mnp mnpVar = (mnp) mooVar4;
                                                mnpVar.g(mmo.b(bArr2, i40));
                                                while (i48 < i42) {
                                                    int m5 = mmo.m(bArr2, i48, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        mnpVar.g(mmo.b(bArr2, m5));
                                                        i48 = m5 + 4;
                                                    } else {
                                                        mmnVar5 = mmnVar4;
                                                    }
                                                }
                                                mmnVar5 = mmnVar4;
                                            }
                                            mmnVar5 = mmnVar4;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i75 = mmo.a;
                                            mnp mnpVar2 = (mnp) mooVar4;
                                            m = mmo.m(bArr2, i40, mmnVar4);
                                            int i76 = mmnVar4.a;
                                            int i77 = m + i76;
                                            if (i77 <= bArr2.length) {
                                                int i78 = mnpVar2.d + (i76 / 4);
                                                int length = mnpVar2.c.length;
                                                if (i78 > length) {
                                                    if (length == 0) {
                                                        mnpVar2.c = new float[Math.max(i78, 10)];
                                                    } else {
                                                        while (length < i78) {
                                                            length = Math.max(((length * 3) / 2) + 1, 10);
                                                        }
                                                        mnpVar2.c = Arrays.copyOf(mnpVar2.c, length);
                                                    }
                                                }
                                                while (m < i77) {
                                                    mnpVar2.g(mmo.b(bArr2, m));
                                                    m += 4;
                                                }
                                                if (m != i77) {
                                                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i48 = m;
                                                mmnVar5 = mmnVar4;
                                                break;
                                            } else {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar5 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        i42 = i2;
                                        if (i57 != 2) {
                                            if (i57 != 0) {
                                                bArr2 = bArr;
                                                mmnVar5 = mmnVar4;
                                                i48 = i40;
                                                break;
                                            } else {
                                                int i79 = mmo.a;
                                                mpa mpaVar = (mpa) mooVar5;
                                                bArr2 = bArr;
                                                m = mmo.p(bArr2, i40, mmnVar4);
                                                mpaVar.f(mmnVar4.b);
                                                while (m < i42) {
                                                    int m6 = mmo.m(bArr2, m, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        m = mmo.p(bArr2, m6, mmnVar4);
                                                        mpaVar.f(mmnVar4.b);
                                                    }
                                                }
                                            }
                                        } else {
                                            int i80 = mmo.a;
                                            mpa mpaVar2 = (mpa) mooVar5;
                                            m = mmo.m(bArr2, i40, mmnVar4);
                                            int i81 = mmnVar4.a + m;
                                            while (m < i81) {
                                                m = mmo.p(bArr2, m, mmnVar4);
                                                mpaVar2.f(mmnVar4.b);
                                                bArr2 = bArr;
                                            }
                                            if (m != i81) {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            bArr2 = bArr;
                                        }
                                        i48 = m;
                                        mmnVar5 = mmnVar4;
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar6 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        unsafe4 = unsafe8;
                                        if (i57 != 2) {
                                            if (i57 != 0) {
                                                i42 = i2;
                                                unsafe8 = unsafe4;
                                                mmnVar5 = mmnVar;
                                                i48 = i40;
                                                break;
                                            } else {
                                                i42 = i2;
                                                unsafe8 = unsafe4;
                                                i48 = mmo.o(i72, bArr, i40, i2, mooVar6, mmnVar);
                                                mmnVar5 = mmnVar;
                                                break;
                                            }
                                        } else {
                                            i43 = mmo.i(bArr2, i40, mooVar6, mmnVar4);
                                            i42 = i2;
                                            i48 = i43;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            break;
                                        }
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar7 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        unsafe4 = unsafe8;
                                        if (i57 != 2) {
                                            if (i57 == 1) {
                                                i43 = i40 + 8;
                                                int i82 = mmo.a;
                                                mpa mpaVar3 = (mpa) mooVar7;
                                                mpaVar3.f(mmo.t(bArr2, i40));
                                                while (i43 < i2) {
                                                    int m7 = mmo.m(bArr2, i43, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        mpaVar3.f(mmo.t(bArr2, m7));
                                                        i43 = m7 + 8;
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i83 = mmo.a;
                                            mpa mpaVar4 = (mpa) mooVar7;
                                            i43 = mmo.m(bArr2, i40, mmnVar4);
                                            int i84 = mmnVar4.a;
                                            int i85 = i43 + i84;
                                            if (i85 <= bArr2.length) {
                                                int i86 = mpaVar4.c + (i84 / 8);
                                                int length2 = mpaVar4.b.length;
                                                if (i86 > length2) {
                                                    if (length2 == 0) {
                                                        mpaVar4.b = new long[Math.max(i86, 10)];
                                                    } else {
                                                        while (length2 < i86) {
                                                            length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                        }
                                                        mpaVar4.b = Arrays.copyOf(mpaVar4.b, length2);
                                                    }
                                                }
                                                while (i43 < i85) {
                                                    mpaVar4.f(mmo.t(bArr2, i43));
                                                    i43 += 8;
                                                }
                                                if (i43 != i85) {
                                                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i42 = i2;
                                        i48 = i43;
                                        unsafe8 = unsafe4;
                                        mmnVar5 = mmnVar4;
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar8 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        unsafe4 = unsafe8;
                                        if (i57 != 2) {
                                            if (i57 == 5) {
                                                i43 = i40 + 4;
                                                int i87 = mmo.a;
                                                moa moaVar = (moa) mooVar8;
                                                moaVar.g(mmo.d(bArr2, i40));
                                                while (i43 < i2) {
                                                    int m8 = mmo.m(bArr2, i43, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        moaVar.g(mmo.d(bArr2, m8));
                                                        i43 = m8 + 4;
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i88 = mmo.a;
                                            moa moaVar2 = (moa) mooVar8;
                                            i43 = mmo.m(bArr2, i40, mmnVar4);
                                            int i89 = mmnVar4.a;
                                            int i90 = i43 + i89;
                                            if (i90 <= bArr2.length) {
                                                int i91 = moaVar2.c + (i89 / 4);
                                                int length3 = moaVar2.b.length;
                                                if (i91 > length3) {
                                                    if (length3 == 0) {
                                                        moaVar2.b = new int[Math.max(i91, 10)];
                                                    } else {
                                                        while (length3 < i91) {
                                                            length3 = Math.max(((length3 * 3) / 2) + 1, 10);
                                                        }
                                                        moaVar2.b = Arrays.copyOf(moaVar2.b, length3);
                                                    }
                                                }
                                                while (i43 < i90) {
                                                    moaVar2.g(mmo.d(bArr2, i43));
                                                    i43 += 4;
                                                }
                                                if (i43 != i90) {
                                                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i42 = i2;
                                        i48 = i43;
                                        unsafe8 = unsafe4;
                                        mmnVar5 = mmnVar4;
                                        break;
                                    case 25:
                                    case 42:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar9 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        unsafe4 = unsafe8;
                                        if (i57 != 2) {
                                            if (i57 == 0) {
                                                int i92 = mmo.a;
                                                mmq mmqVar = (mmq) mooVar9;
                                                i43 = mmo.p(bArr2, i40, mmnVar4);
                                                mmqVar.e(mmnVar4.b != 0);
                                                while (i43 < i2) {
                                                    int m9 = mmo.m(bArr2, i43, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        i43 = mmo.p(bArr2, m9, mmnVar4);
                                                        mmqVar.e(mmnVar4.b != 0);
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i93 = mmo.a;
                                            mmq mmqVar2 = (mmq) mooVar9;
                                            i43 = mmo.m(bArr2, i40, mmnVar4);
                                            int i94 = mmnVar4.a + i43;
                                            while (i43 < i94) {
                                                i43 = mmo.p(bArr2, i43, mmnVar4);
                                                mmqVar2.e(mmnVar4.b != 0);
                                            }
                                            if (i43 != i94) {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i42 = i2;
                                        i48 = i43;
                                        unsafe8 = unsafe4;
                                        mmnVar5 = mmnVar4;
                                        break;
                                    case 26:
                                        mmnVar4 = mmnVar12;
                                        moo mooVar10 = mooVar;
                                        i40 = i71;
                                        i41 = i56;
                                        unsafe4 = unsafe8;
                                        if (i57 != 2) {
                                            i42 = i2;
                                            str4 = str5;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            i48 = i40;
                                            break;
                                        } else {
                                            if ((536870912 & j) == 0) {
                                                m2 = mmo.m(bArr2, i40, mmnVar4);
                                                int i95 = mmnVar4.a;
                                                if (i95 < 0) {
                                                    throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i95 == 0) {
                                                    obj11 = obj10;
                                                    mooVar10.add(obj11);
                                                    while (m2 < i2) {
                                                        int m10 = mmo.m(bArr2, m2, mmnVar4);
                                                        if (i72 == mmnVar4.a) {
                                                            m2 = mmo.m(bArr2, m10, mmnVar4);
                                                            i95 = mmnVar4.a;
                                                            if (i95 < 0) {
                                                                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i95 == 0) {
                                                                mooVar10.add(obj11);
                                                            } else {
                                                                mooVar10.add(new String(bArr2, m2, i95, mop.a));
                                                                m2 += i95;
                                                                while (m2 < i2) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    obj11 = obj10;
                                                    mooVar10.add(new String(bArr2, m2, i95, mop.a));
                                                    m2 += i95;
                                                    while (m2 < i2) {
                                                    }
                                                }
                                            } else {
                                                Object obj13 = obj10;
                                                m2 = mmo.m(bArr2, i40, mmnVar4);
                                                int i96 = mmnVar4.a;
                                                if (i96 < 0) {
                                                    throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i96 == 0) {
                                                    mooVar10.add(obj13);
                                                } else {
                                                    int i97 = m2 + i96;
                                                    if (mqq.d(bArr2, m2, i97)) {
                                                        mooVar10.add(new String(bArr2, m2, i96, mop.a));
                                                        m2 = i97;
                                                    } else {
                                                        throw new mor("Protocol message had invalid UTF-8.");
                                                    }
                                                }
                                                while (m2 < i2) {
                                                    int m11 = mmo.m(bArr2, m2, mmnVar4);
                                                    if (i72 == mmnVar4.a) {
                                                        m2 = mmo.m(bArr2, m11, mmnVar4);
                                                        int i98 = mmnVar4.a;
                                                        if (i98 < 0) {
                                                            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i98 == 0) {
                                                            mooVar10.add(obj13);
                                                        } else {
                                                            int i99 = m2 + i98;
                                                            if (mqq.d(bArr2, m2, i99)) {
                                                                mooVar10.add(new String(bArr2, m2, i98, mop.a));
                                                                m2 = i99;
                                                            } else {
                                                                throw new mor("Protocol message had invalid UTF-8.");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            unsafe8 = unsafe4;
                                            mmnVar5 = mmnVar4;
                                            i48 = m2;
                                            str4 = str5;
                                            break;
                                        }
                                    case 27:
                                        if (i57 != 2) {
                                            i40 = i71;
                                            i41 = i56;
                                            mmnVar5 = mmnVar12;
                                            unsafe8 = unsafe8;
                                            i42 = i2;
                                            str4 = str5;
                                            i48 = i40;
                                            break;
                                        } else {
                                            i40 = i71;
                                            int g = mmo.g(z(i56), i72, bArr, i71, i2, mooVar, mmnVar);
                                            i42 = i2;
                                            i41 = i56;
                                            str4 = str5;
                                            unsafe8 = unsafe8;
                                            mmnVar5 = mmnVar12;
                                            i48 = g;
                                            break;
                                        }
                                    case 28:
                                        if (i57 != 2) {
                                            mmnVar5 = mmnVar12;
                                            unsafe8 = unsafe8;
                                            i40 = i71;
                                            i42 = i2;
                                            str4 = str5;
                                            i41 = i56;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int m12 = mmo.m(bArr2, i71, mmnVar12);
                                            int i100 = mmnVar12.a;
                                            if (i100 >= 0) {
                                                if (i100 > bArr2.length - m12) {
                                                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i100 == 0) {
                                                    mooVar.add(mmy.b);
                                                    while (m12 < i2) {
                                                        int m13 = mmo.m(bArr2, m12, mmnVar12);
                                                        if (i72 != mmnVar12.a) {
                                                            mmnVar5 = mmnVar12;
                                                            unsafe8 = unsafe8;
                                                            i40 = i71;
                                                            i42 = i2;
                                                            str4 = str5;
                                                            i41 = i56;
                                                            i48 = m12;
                                                            break;
                                                        } else {
                                                            m12 = mmo.m(bArr2, m13, mmnVar12);
                                                            i100 = mmnVar12.a;
                                                            if (i100 >= 0) {
                                                                if (i100 > bArr2.length - m12) {
                                                                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                                }
                                                                if (i100 == 0) {
                                                                    mooVar.add(mmy.b);
                                                                } else {
                                                                    mooVar.add(mmy.r(bArr2, m12, i100));
                                                                    m12 += i100;
                                                                    while (m12 < i2) {
                                                                    }
                                                                }
                                                            } else {
                                                                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                        }
                                                    }
                                                    mmnVar5 = mmnVar12;
                                                    unsafe8 = unsafe8;
                                                    i40 = i71;
                                                    i42 = i2;
                                                    str4 = str5;
                                                    i41 = i56;
                                                    i48 = m12;
                                                } else {
                                                    mooVar.add(mmy.r(bArr2, m12, i100));
                                                    m12 += i100;
                                                    while (m12 < i2) {
                                                    }
                                                    mmnVar5 = mmnVar12;
                                                    unsafe8 = unsafe8;
                                                    i40 = i71;
                                                    i42 = i2;
                                                    str4 = str5;
                                                    i41 = i56;
                                                    i48 = m12;
                                                }
                                            } else {
                                                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        }
                                    case 30:
                                    case 44:
                                        if (i57 != 2) {
                                            if (i57 != 0) {
                                                mmnVar5 = mmnVar;
                                                i42 = i2;
                                                i40 = i71;
                                                str4 = str5;
                                                i41 = i56;
                                                i48 = i40;
                                                break;
                                            } else {
                                                i44 = i2;
                                                unsafe5 = unsafe8;
                                                mpnVar5 = this;
                                                o = mmo.o(i72, bArr, i71, i2, mooVar, mmnVar);
                                                i45 = i56;
                                            }
                                        } else {
                                            mpnVar5 = this;
                                            i44 = i2;
                                            o = mmo.i(bArr2, i71, mooVar, mmnVar12);
                                            i45 = i56;
                                            unsafe5 = unsafe8;
                                        }
                                        mqa.g(obj, i55, mooVar, mpnVar5.y(i45), null, mpnVar5.m);
                                        mmnVar5 = mmnVar;
                                        unsafe8 = unsafe5;
                                        i48 = o;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i45;
                                        i42 = i44;
                                        break;
                                    case 33:
                                    case 47:
                                        if (i57 != 2) {
                                            if (i57 == 0) {
                                                int i101 = mmo.a;
                                                moa moaVar3 = (moa) mooVar;
                                                m3 = mmo.m(bArr2, i71, mmnVar12);
                                                moaVar3.g(mnc.F(mmnVar12.a));
                                                while (m3 < i2) {
                                                    int m14 = mmo.m(bArr2, m3, mmnVar12);
                                                    if (i72 == mmnVar12.a) {
                                                        m3 = mmo.m(bArr2, m14, mmnVar12);
                                                        moaVar3.g(mnc.F(mmnVar12.a));
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            mmnVar5 = mmnVar12;
                                            i40 = i71;
                                            str4 = str5;
                                            i41 = i56;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i102 = mmo.a;
                                            moa moaVar4 = (moa) mooVar;
                                            m3 = mmo.m(bArr2, i71, mmnVar12);
                                            int i103 = mmnVar12.a + m3;
                                            while (m3 < i103) {
                                                m3 = mmo.m(bArr2, m3, mmnVar12);
                                                moaVar4.g(mnc.F(mmnVar12.a));
                                            }
                                            if (m3 != i103) {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i42 = i2;
                                        i48 = m3;
                                        mmnVar5 = mmnVar12;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        break;
                                    case 34:
                                    case 48:
                                        if (i57 != 2) {
                                            if (i57 == 0) {
                                                int i104 = mmo.a;
                                                mpa mpaVar5 = (mpa) mooVar;
                                                m3 = mmo.p(bArr2, i71, mmnVar12);
                                                mpaVar5.f(mnc.G(mmnVar12.b));
                                                while (m3 < i2) {
                                                    int m15 = mmo.m(bArr2, m3, mmnVar12);
                                                    if (i72 == mmnVar12.a) {
                                                        m3 = mmo.p(bArr2, m15, mmnVar12);
                                                        mpaVar5.f(mnc.G(mmnVar12.b));
                                                    }
                                                }
                                            }
                                            i42 = i2;
                                            mmnVar5 = mmnVar12;
                                            i40 = i71;
                                            str4 = str5;
                                            i41 = i56;
                                            i48 = i40;
                                            break;
                                        } else {
                                            int i105 = mmo.a;
                                            mpa mpaVar6 = (mpa) mooVar;
                                            m3 = mmo.m(bArr2, i71, mmnVar12);
                                            int i106 = mmnVar12.a + m3;
                                            while (m3 < i106) {
                                                m3 = mmo.p(bArr2, m3, mmnVar12);
                                                mpaVar6.f(mnc.G(mmnVar12.b));
                                            }
                                            if (m3 != i106) {
                                                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i42 = i2;
                                        i48 = m3;
                                        mmnVar5 = mmnVar12;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        break;
                                    default:
                                        moo mooVar11 = mooVar;
                                        i40 = i71;
                                        str4 = str5;
                                        i41 = i56;
                                        i42 = i2;
                                        if (i57 == 3) {
                                            int i107 = (i72 & (-8)) | 4;
                                            mpz z4 = z(i41);
                                            mmnVar5 = mmnVar;
                                            i48 = mmo.e(z4, bArr, i40, i2, i107, mmnVar);
                                            mooVar11.add(mmnVar5.c);
                                            while (i48 < i42) {
                                                int m16 = mmo.m(bArr2, i48, mmnVar5);
                                                if (i72 != mmnVar5.a) {
                                                    break;
                                                } else {
                                                    i48 = mmo.e(z4, bArr, m16, i2, i107, mmnVar);
                                                    mooVar11.add(mmnVar5.c);
                                                }
                                            }
                                            break;
                                        }
                                        mmnVar5 = mmnVar;
                                        i48 = i40;
                                        break;
                                }
                                if (i48 != i40) {
                                    obj12 = obj;
                                    i51 = i72;
                                    i46 = i42;
                                    i50 = i41;
                                    i47 = -1;
                                    i52 = i11;
                                    i53 = i12;
                                    i49 = i55;
                                    unsafe6 = unsafe8;
                                    mpnVar6 = this;
                                } else {
                                    obj4 = obj;
                                    i5 = i3;
                                    i6 = i48;
                                    i7 = i72;
                                    str = str4;
                                    i15 = i41;
                                    mmnVar2 = mmnVar5;
                                    i13 = i55;
                                    unsafe = unsafe8;
                                    z = true;
                                    if (i7 != i5) {
                                    }
                                    if (this.h) {
                                    }
                                    i16 = i13;
                                    i17 = i7;
                                    i18 = i2;
                                    mpnVar2 = this;
                                    obj5 = obj;
                                    i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                    mmnVar5 = mmnVar;
                                    i46 = i18;
                                    mpnVar6 = mpnVar2;
                                    obj12 = obj5;
                                    i47 = i14;
                                    i52 = i11;
                                    i51 = i17;
                                    i53 = i12;
                                    i49 = i16;
                                    i50 = i15;
                                    unsafe6 = unsafe;
                                }
                            } else {
                                mmnVar5 = mmnVar12;
                                i27 = i56;
                                if (u != 50) {
                                    unsafe = unsafe8;
                                    Unsafe unsafe10 = b;
                                    long j2 = iArr[i27 + 2] & 1048575;
                                    switch (u) {
                                        case 51:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            z = true;
                                            i28 = i71;
                                            if (i57 == 1) {
                                                i29 = i28 + 8;
                                                unsafe10.putObject(obj4, w, Double.valueOf(mmo.a(bArr2, i28)));
                                                unsafe10.putInt(obj4, j2, i13);
                                                break;
                                            }
                                            i29 = i28;
                                            break;
                                        case 52:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 5) {
                                                i30 = i28 + 4;
                                                unsafe10.putObject(obj4, w, Float.valueOf(mmo.b(bArr2, i28)));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 53:
                                        case 54:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 0) {
                                                i30 = mmo.p(bArr2, i28, mmnVar2);
                                                unsafe10.putObject(obj4, w, Long.valueOf(mmnVar2.b));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 55:
                                        case 62:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 0) {
                                                i30 = mmo.m(bArr2, i28, mmnVar2);
                                                unsafe10.putObject(obj4, w, Integer.valueOf(mmnVar2.a));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 56:
                                        case 65:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            z = true;
                                            i28 = i71;
                                            if (i57 == 1) {
                                                i30 = i28 + 8;
                                                unsafe10.putObject(obj4, w, Long.valueOf(mmo.t(bArr2, i28)));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            i29 = i28;
                                            break;
                                        case 57:
                                        case 64:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 5) {
                                                i30 = i28 + 4;
                                                unsafe10.putObject(obj4, w, Integer.valueOf(mmo.d(bArr2, i28)));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 58:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 0) {
                                                i30 = mmo.p(bArr2, i28, mmnVar2);
                                                unsafe10.putObject(obj4, w, Boolean.valueOf(mmnVar2.b != 0));
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = i30;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 59:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            i28 = i71;
                                            if (i57 == 2) {
                                                int m17 = mmo.m(bArr2, i28, mmnVar2);
                                                int i108 = mmnVar2.a;
                                                if (i108 == 0) {
                                                    unsafe10.putObject(obj4, w, "");
                                                } else {
                                                    int i109 = m17 + i108;
                                                    if ((i58 & 536870912) != 0 && !mqq.d(bArr2, m17, i109)) {
                                                        throw new mor("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe10.putObject(obj4, w, new String(bArr2, m17, i108, mop.a));
                                                    m17 = i109;
                                                }
                                                unsafe10.putInt(obj4, j2, i13);
                                                i29 = m17;
                                                z = true;
                                                break;
                                            }
                                            z = true;
                                            i29 = i28;
                                            break;
                                        case 60:
                                            obj6 = obj;
                                            str = str5;
                                            i31 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i32 = i55;
                                            z3 = true;
                                            if (i57 != 2) {
                                                z = z3;
                                                i13 = i32;
                                                obj4 = obj6;
                                                i15 = i31;
                                                i28 = i71;
                                                i29 = i28;
                                                break;
                                            } else {
                                                Object D = D(obj6, i32, i31);
                                                int r2 = mmo.r(D, z(i31), bArr, i71, i2, mmnVar);
                                                K(obj6, i32, i31, D);
                                                i29 = r2;
                                                i15 = i31;
                                                z = true;
                                                i13 = i32;
                                                obj4 = obj6;
                                                i28 = i71;
                                                break;
                                            }
                                        case 61:
                                            obj6 = obj;
                                            str = str5;
                                            i31 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i32 = i55;
                                            z3 = true;
                                            if (i57 == 2) {
                                                c = mmo.c(bArr2, i71, mmnVar2);
                                                unsafe10.putObject(obj6, w, mmnVar2.c);
                                                unsafe10.putInt(obj6, j2, i32);
                                                i13 = i32;
                                                obj4 = obj6;
                                                i15 = i31;
                                                i28 = i71;
                                                boolean z5 = z3;
                                                i29 = c;
                                                z = z5;
                                                break;
                                            }
                                            z = z3;
                                            i13 = i32;
                                            obj4 = obj6;
                                            i15 = i31;
                                            i28 = i71;
                                            i29 = i28;
                                            break;
                                        case 63:
                                            obj7 = obj;
                                            str = str5;
                                            i33 = i27;
                                            mmnVar2 = mmnVar5;
                                            i34 = i55;
                                            z3 = true;
                                            if (i57 == 0) {
                                                c = mmo.m(bArr2, i71, mmnVar2);
                                                int i110 = mmnVar2.a;
                                                mod y2 = y(i33);
                                                if (y2 != null && !y2.a(i110)) {
                                                    i35 = i72;
                                                    d(obj).e(i35, Long.valueOf(i110));
                                                } else {
                                                    i35 = i72;
                                                    unsafe10.putObject(obj7, w, Integer.valueOf(i110));
                                                    unsafe10.putInt(obj7, j2, i34);
                                                }
                                                i13 = i34;
                                                obj4 = obj7;
                                                i15 = i33;
                                                i7 = i35;
                                                i28 = i71;
                                                boolean z52 = z3;
                                                i29 = c;
                                                z = z52;
                                                break;
                                            }
                                            z = z3;
                                            i13 = i34;
                                            obj4 = obj7;
                                            i15 = i33;
                                            i7 = i72;
                                            i28 = i71;
                                            i29 = i28;
                                            break;
                                        case 66:
                                            obj7 = obj;
                                            str = str5;
                                            i33 = i27;
                                            mmnVar2 = mmnVar5;
                                            i34 = i55;
                                            z3 = true;
                                            if (i57 == 0) {
                                                c = mmo.m(bArr2, i71, mmnVar2);
                                                unsafe10.putObject(obj7, w, Integer.valueOf(mnc.F(mmnVar2.a)));
                                                unsafe10.putInt(obj7, j2, i34);
                                                i13 = i34;
                                                obj4 = obj7;
                                                i15 = i33;
                                                i7 = i72;
                                                i28 = i71;
                                                boolean z522 = z3;
                                                i29 = c;
                                                z = z522;
                                                break;
                                            }
                                            z = z3;
                                            i13 = i34;
                                            obj4 = obj7;
                                            i15 = i33;
                                            i7 = i72;
                                            i28 = i71;
                                            i29 = i28;
                                            break;
                                        case 67:
                                            obj7 = obj;
                                            str = str5;
                                            i33 = i27;
                                            mmnVar2 = mmnVar5;
                                            i34 = i55;
                                            z3 = true;
                                            if (i57 == 0) {
                                                c = mmo.p(bArr2, i71, mmnVar2);
                                                unsafe10.putObject(obj7, w, Long.valueOf(mnc.G(mmnVar2.b)));
                                                unsafe10.putInt(obj7, j2, i34);
                                                i13 = i34;
                                                obj4 = obj7;
                                                i15 = i33;
                                                i7 = i72;
                                                i28 = i71;
                                                boolean z5222 = z3;
                                                i29 = c;
                                                z = z5222;
                                                break;
                                            }
                                            z = z3;
                                            i13 = i34;
                                            obj4 = obj7;
                                            i15 = i33;
                                            i7 = i72;
                                            i28 = i71;
                                            i29 = i28;
                                            break;
                                        case 68:
                                            if (i57 != 3) {
                                                str = str5;
                                                mmnVar2 = mmnVar5;
                                                obj4 = obj;
                                                i28 = i71;
                                                i15 = i27;
                                                i7 = i72;
                                                i13 = i55;
                                                z = true;
                                                i29 = i28;
                                                break;
                                            } else {
                                                Object D2 = D(obj, i55, i27);
                                                str = str5;
                                                mmnVar2 = mmnVar5;
                                                int q2 = mmo.q(D2, z(i27), bArr, i71, i2, (i72 & (-8)) | 4, mmnVar);
                                                K(obj, i55, i27, D2);
                                                z = true;
                                                i13 = i55;
                                                obj4 = obj;
                                                i15 = i27;
                                                i29 = q2;
                                                i7 = i72;
                                                i28 = i71;
                                                break;
                                            }
                                        default:
                                            obj4 = obj;
                                            str = str5;
                                            i15 = i27;
                                            mmnVar2 = mmnVar5;
                                            i7 = i72;
                                            i13 = i55;
                                            z = true;
                                            i28 = i71;
                                            i29 = i28;
                                            break;
                                    }
                                    if (i29 != i28) {
                                        i46 = i2;
                                        i48 = i29;
                                        i49 = i13;
                                        obj12 = obj4;
                                        mmnVar5 = mmnVar2;
                                        i51 = i7;
                                        i47 = -1;
                                        i52 = i11;
                                        i53 = i12;
                                        i50 = i15;
                                    } else {
                                        i5 = i3;
                                        i6 = i29;
                                        if (i7 != i5) {
                                        }
                                        if (this.h) {
                                        }
                                        i16 = i13;
                                        i17 = i7;
                                        i18 = i2;
                                        mpnVar2 = this;
                                        obj5 = obj;
                                        i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                                        mmnVar5 = mmnVar;
                                        i46 = i18;
                                        mpnVar6 = mpnVar2;
                                        obj12 = obj5;
                                        i47 = i14;
                                        i52 = i11;
                                        i51 = i17;
                                        i53 = i12;
                                        i49 = i16;
                                        i50 = i15;
                                        unsafe6 = unsafe;
                                    }
                                } else if (i57 == 2) {
                                    Unsafe unsafe11 = b;
                                    Object B = B(i27);
                                    Object object = unsafe11.getObject(obj, w);
                                    if (mic.p(object)) {
                                        Object r3 = mic.r();
                                        mic.q(r3, object);
                                        unsafe11.putObject(obj, w, r3);
                                        object = r3;
                                    }
                                    mpe o2 = mic.o(B);
                                    mpf mpfVar = (mpf) object;
                                    int m18 = mmo.m(bArr2, i71, mmnVar5);
                                    int i111 = mmnVar5.a;
                                    if (i111 >= 0 && i111 <= i2 - m18) {
                                        i6 = m18 + i111;
                                        Object obj14 = o2.a;
                                        Object obj15 = o2.b;
                                        while (m18 < i6) {
                                            int i112 = m18 + 1;
                                            byte b4 = bArr2[m18];
                                            if (b4 < 0) {
                                                i112 = mmo.n(b4, bArr2, i112, mmnVar5);
                                                b4 = mmnVar5.a;
                                            }
                                            int i113 = b4 >>> 3;
                                            int i114 = b4 & 7;
                                            if (i113 == 1) {
                                                obj8 = obj14;
                                                str3 = str5;
                                                unsafe3 = unsafe8;
                                                i38 = i72;
                                                i39 = i2;
                                                mqr mqrVar = (mqr) o2.c;
                                                if (i114 == mqrVar.t) {
                                                    m18 = U(bArr, i112, i2, mqrVar, null, mmnVar);
                                                    obj14 = mmnVar5.c;
                                                    obj15 = obj15;
                                                    i72 = i38;
                                                    unsafe8 = unsafe3;
                                                    str5 = str3;
                                                }
                                            } else if (i113 == 2) {
                                                mqr mqrVar2 = (mqr) o2.d;
                                                if (i114 == mqrVar2.t) {
                                                    str3 = str5;
                                                    m18 = U(bArr, i112, i2, mqrVar2, o2.b.getClass(), mmnVar);
                                                    obj15 = mmnVar5.c;
                                                    obj14 = obj14;
                                                    i72 = i72;
                                                    str5 = str3;
                                                } else {
                                                    obj8 = obj14;
                                                    str3 = str5;
                                                    unsafe3 = unsafe8;
                                                    i38 = i72;
                                                    i39 = i2;
                                                }
                                            } else {
                                                obj9 = obj15;
                                                obj8 = obj14;
                                                str3 = str5;
                                                unsafe3 = unsafe8;
                                                i38 = i72;
                                                i39 = i2;
                                                m18 = mmo.s(b4, bArr2, i112, i39, mmnVar5);
                                                obj15 = obj9;
                                                obj14 = obj8;
                                                i72 = i38;
                                                unsafe8 = unsafe3;
                                                str5 = str3;
                                            }
                                            obj9 = obj15;
                                            m18 = mmo.s(b4, bArr2, i112, i39, mmnVar5);
                                            obj15 = obj9;
                                            obj14 = obj8;
                                            i72 = i38;
                                            unsafe8 = unsafe3;
                                            str5 = str3;
                                        }
                                        Object obj16 = obj15;
                                        Object obj17 = obj14;
                                        String str6 = str5;
                                        unsafe = unsafe8;
                                        i37 = i72;
                                        if (m18 == i6) {
                                            mpfVar.put(obj17, obj16);
                                            if (i6 != i71) {
                                                obj12 = obj;
                                                i46 = i2;
                                                i48 = i6;
                                                i50 = i27;
                                                i47 = -1;
                                                i52 = i11;
                                                i53 = i12;
                                                i51 = i37;
                                                i49 = i55;
                                            } else {
                                                obj4 = obj;
                                                str = str6;
                                                i15 = i27;
                                                mmnVar2 = mmnVar5;
                                                i7 = i37;
                                                i13 = i55;
                                            }
                                        } else {
                                            throw new mor(str6);
                                        }
                                    }
                                } else {
                                    i36 = i71;
                                    str2 = str5;
                                    unsafe = unsafe8;
                                    i37 = i72;
                                }
                                unsafe6 = unsafe;
                                mpnVar6 = this;
                            }
                        } else if (i57 == 2) {
                            moo mooVar12 = (moo) unsafe7.getObject(obj12, w);
                            if (!mooVar12.c()) {
                                int size2 = mooVar12.size();
                                mooVar12 = mooVar12.d(size2 == 0 ? 10 : size2 + size2);
                                unsafe7.putObject(obj12, w, mooVar12);
                            }
                            int g2 = mmo.g(mpnVar7.z(i56), i72, bArr, i71, i2, mooVar12, mmnVar);
                            i46 = i2;
                            unsafe6 = unsafe7;
                            mmnVar5 = mmnVar12;
                            i48 = g2;
                            i47 = -1;
                            i52 = i11;
                            i53 = i12;
                            i49 = i55;
                            mpnVar6 = mpnVar7;
                            i50 = i56;
                            i51 = i72;
                        } else {
                            i36 = i71;
                            i27 = i56;
                            unsafe = unsafe7;
                            str2 = str5;
                            mmnVar5 = mmnVar12;
                            i37 = i72;
                        }
                        obj4 = obj;
                        str = str2;
                        i6 = i36;
                        i15 = i27;
                        mmnVar2 = mmnVar5;
                        i7 = i37;
                        i13 = i55;
                    }
                }
                z = true;
                i5 = i3;
                if (i7 != i5) {
                }
                if (this.h) {
                }
                i16 = i13;
                i17 = i7;
                i18 = i2;
                mpnVar2 = this;
                obj5 = obj;
                i48 = mmo.l(i17, bArr, i6, i2, d(obj), mmnVar);
                mmnVar5 = mmnVar;
                i46 = i18;
                mpnVar6 = mpnVar2;
                obj12 = obj5;
                i47 = i14;
                i52 = i11;
                i51 = i17;
                i53 = i12;
                i49 = i16;
                i50 = i15;
                unsafe6 = unsafe;
            } else {
                mpnVar = mpnVar6;
                str = "Failed to parse the message.";
                unsafe = unsafe6;
                i4 = i46;
                obj2 = null;
                obj3 = obj12;
                i5 = i3;
                i6 = i48;
                i7 = i51;
                i8 = 1048575;
            }
        }
    }

    @Override // defpackage.mpz
    public final Object e() {
        return ((mnz) this.g).newMutableInstance();
    }

    @Override // defpackage.mpz
    public final void g(Object obj) {
        if (Q(obj)) {
            if (obj instanceof mnz) {
                mnz mnzVar = (mnz) obj;
                mnzVar.clearMemoizedSerializedSize();
                mnzVar.clearMemoizedHashCode();
                mnzVar.markImmutable();
            }
            int[] iArr = this.c;
            for (int i = 0; i < iArr.length; i += 3) {
                int v = v(i);
                long w = w(v);
                int u = u(v);
                if (u != 9) {
                    if (u != 60 && u != 68) {
                        switch (u) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                mic.s(obj, w).b();
                                break;
                            case 50:
                                Unsafe unsafe = b;
                                Object object = unsafe.getObject(obj, w);
                                if (object != null) {
                                    ((mpf) object).c();
                                    unsafe.putObject(obj, w, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (R(obj, p(i), i)) {
                        z(i).g(b.getObject(obj, w));
                    }
                }
                if (N(obj, i)) {
                    z(i).g(b.getObject(obj, w));
                }
            }
            this.m.e(obj);
            if (this.h) {
                mic.x(obj);
            }
        }
    }

    @Override // defpackage.mpz
    public final void h(Object obj, Object obj2) {
        E(obj);
        obj2.getClass();
        for (int i = 0; i < this.c.length; i += 3) {
            int v = v(i);
            long w = w(v);
            int p = p(i);
            switch (u(v)) {
                case 0:
                    if (N(obj2, i)) {
                        mqo.q(obj, w, mqo.b(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (N(obj2, i)) {
                        mqo.r(obj, w, mqo.c(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (N(obj2, i)) {
                        mqo.t(obj, w, mqo.f(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (N(obj2, i)) {
                        mqo.t(obj, w, mqo.f(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.PRODUCT /* 5 */:
                    if (N(obj2, i)) {
                        mqo.t(obj, w, mqo.f(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.SMS /* 6 */:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.TEXT /* 7 */:
                    if (N(obj2, i)) {
                        mqo.m(obj, w, mqo.w(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (N(obj2, i)) {
                        mqo.u(obj, w, mqo.h(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.WIFI /* 9 */:
                    F(obj, obj2, i);
                    break;
                case Barcode.GEO /* 10 */:
                    if (N(obj2, i)) {
                        mqo.u(obj, w, mqo.h(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.CALENDAR_EVENT /* 11 */:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.DRIVER_LICENSE /* 12 */:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case Barcode.BOARDING_PASS /* 13 */:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (N(obj2, i)) {
                        mqo.t(obj, w, mqo.f(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (N(obj2, i)) {
                        mqo.s(obj, w, mqo.d(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (N(obj2, i)) {
                        mqo.t(obj, w, mqo.f(obj2, w));
                        H(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    F(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    moo s = mic.s(obj, w);
                    moo s2 = mic.s(obj2, w);
                    int size = s.size();
                    int size2 = s2.size();
                    if (size > 0 && size2 > 0) {
                        if (!s.c()) {
                            s = s.d(size2 + size);
                        }
                        s.addAll(s2);
                    }
                    if (size > 0) {
                        s2 = s;
                    }
                    mqo.u(obj, w, s2);
                    break;
                case 50:
                    mqi mqiVar = mqa.a;
                    mqo.u(obj, w, mic.q(mqo.h(obj, w), mqo.h(obj2, w)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (R(obj2, p, i)) {
                        mqo.u(obj, w, mqo.h(obj2, w));
                        I(obj, p, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    G(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (R(obj2, p, i)) {
                        mqo.u(obj, w, mqo.h(obj2, w));
                        I(obj, p, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    G(obj, obj2, i);
                    break;
            }
        }
        mqa.n(obj, obj2);
        if (this.h) {
            mqa.m(obj, obj2);
        }
    }

    @Override // defpackage.mpz
    public final void i(Object obj, byte[] bArr, int i, int i2, mmn mmnVar) {
        c(obj, bArr, i, i2, 0, mmnVar);
    }

    @Override // defpackage.mpz
    public final boolean j(Object obj, Object obj2) {
        boolean m;
        for (int i = 0; i < this.c.length; i += 3) {
            int v = v(i);
            long w = w(v);
            switch (u(v)) {
                case 0:
                    if (L(obj, obj2, i) && Double.doubleToLongBits(mqo.b(obj, w)) == Double.doubleToLongBits(mqo.b(obj2, w))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (L(obj, obj2, i) && Float.floatToIntBits(mqo.c(obj, w)) == Float.floatToIntBits(mqo.c(obj2, w))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (L(obj, obj2, i) && mqo.f(obj, w) == mqo.f(obj2, w)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (L(obj, obj2, i) && mqo.f(obj, w) == mqo.f(obj2, w)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case Barcode.PRODUCT /* 5 */:
                    if (L(obj, obj2, i) && mqo.f(obj, w) == mqo.f(obj2, w)) {
                        continue;
                    }
                    return false;
                case Barcode.SMS /* 6 */:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case Barcode.TEXT /* 7 */:
                    if (L(obj, obj2, i) && mqo.w(obj, w) == mqo.w(obj2, w)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (L(obj, obj2, i)) {
                        Object h = mqo.h(obj, w);
                        Object h2 = mqo.h(obj2, w);
                        mqi mqiVar = mqa.a;
                        if (a.m(h, h2)) {
                            continue;
                        }
                    }
                    return false;
                case Barcode.WIFI /* 9 */:
                    if (L(obj, obj2, i)) {
                        Object h3 = mqo.h(obj, w);
                        Object h4 = mqo.h(obj2, w);
                        mqi mqiVar2 = mqa.a;
                        if (a.m(h3, h4)) {
                            continue;
                        }
                    }
                    return false;
                case Barcode.GEO /* 10 */:
                    if (L(obj, obj2, i)) {
                        Object h5 = mqo.h(obj, w);
                        Object h6 = mqo.h(obj2, w);
                        mqi mqiVar3 = mqa.a;
                        if (a.m(h5, h6)) {
                            continue;
                        }
                    }
                    return false;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case Barcode.BOARDING_PASS /* 13 */:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (L(obj, obj2, i) && mqo.f(obj, w) == mqo.f(obj2, w)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (L(obj, obj2, i) && mqo.d(obj, w) == mqo.d(obj2, w)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (L(obj, obj2, i) && mqo.f(obj, w) == mqo.f(obj2, w)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (L(obj, obj2, i)) {
                        Object h7 = mqo.h(obj, w);
                        Object h8 = mqo.h(obj2, w);
                        mqi mqiVar4 = mqa.a;
                        if (a.m(h7, h8)) {
                            continue;
                        }
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    Object h9 = mqo.h(obj, w);
                    Object h10 = mqo.h(obj2, w);
                    mqi mqiVar5 = mqa.a;
                    m = a.m(h9, h10);
                    break;
                case 50:
                    Object h11 = mqo.h(obj, w);
                    Object h12 = mqo.h(obj2, w);
                    mqi mqiVar6 = mqa.a;
                    m = a.m(h11, h12);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long s = s(i) & 1048575;
                    if (mqo.d(obj, s) == mqo.d(obj2, s)) {
                        Object h13 = mqo.h(obj, w);
                        Object h14 = mqo.h(obj2, w);
                        mqi mqiVar7 = mqa.a;
                        if (a.m(h13, h14)) {
                            continue;
                        }
                    }
                    return false;
                default:
            }
            if (!m) {
                return false;
            }
        }
        if (!mqi.f(obj).equals(mqi.f(obj2))) {
            return false;
        }
        if (this.h) {
            return mic.u(obj).equals(mic.u(obj2));
        }
        return true;
    }

    @Override // defpackage.mpz
    public final boolean k(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.k) {
            int i6 = this.j[i4];
            int p = p(i6);
            int v = v(i6);
            int i7 = this.c[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i3 = b.getInt(obj, i8);
                }
                i2 = i3;
                i = i8;
            } else {
                i = i5;
                i2 = i3;
            }
            if ((268435456 & v) != 0 && !O(obj, i6, i, i2, i9)) {
                return false;
            }
            int u = u(v);
            if (u != 9 && u != 17) {
                if (u != 27) {
                    if (u != 60 && u != 68) {
                        if (u != 49) {
                            if (u != 50) {
                                continue;
                            } else {
                                mpf mpfVar = (mpf) mqo.h(obj, w(v));
                                if (!mpfVar.isEmpty() && ((mqr) mic.o(B(i6)).d).s == mqs.MESSAGE) {
                                    mpz mpzVar = null;
                                    for (Object obj2 : mpfVar.values()) {
                                        if (mpzVar == null) {
                                            mpzVar = mpt.a.a(obj2.getClass());
                                        }
                                        if (!mpzVar.k(obj2)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    } else if (R(obj, p, i6) && !P(obj, v, z(i6))) {
                        return false;
                    }
                }
                List list = (List) mqo.h(obj, w(v));
                if (list.isEmpty()) {
                    continue;
                } else {
                    mpz z = z(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!z.k(list.get(i10))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (O(obj, i6, i, i2, i9) && !P(obj, v, z(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        if (this.h && !mic.u(obj).i()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x019a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x03f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:488:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(Object obj, mnd mndVar, mnl mnlVar) {
        Object obj2;
        mnx b2;
        mpk valueOf;
        Object k;
        mnlVar.getClass();
        E(obj);
        mqi mqiVar = this.m;
        Object obj3 = null;
        mnn mnnVar = null;
        while (true) {
            try {
                int c = mndVar.c();
                int r = r(c);
                int i = Integer.MAX_VALUE;
                if (r < 0) {
                    if (c == Integer.MAX_VALUE) {
                        obj2 = obj3;
                        for (int i2 = this.k; i2 < this.l; i2++) {
                            obj2 = A(obj, this.j[i2], obj2, mqiVar, obj);
                        }
                    } else {
                        if (!this.h) {
                            b2 = null;
                        } else {
                            b2 = mnlVar.b(this.g, c);
                        }
                        if (b2 != null) {
                            if (mnnVar == null) {
                                mnnVar = mic.v(obj);
                            }
                            int i3 = b2.d.a;
                            if (b2.ad() == mqr.ENUM) {
                                int f = mndVar.f();
                                if (mso.b(f) == null) {
                                    obj3 = mqa.h(obj, i3, f, obj3, mqiVar);
                                } else {
                                    valueOf = Integer.valueOf(f);
                                    if (b2.ah()) {
                                        mnnVar.l(b2.d, valueOf);
                                    } else {
                                        int ordinal = b2.ad().ordinal();
                                        if ((ordinal == 9 || ordinal == 10) && (k = mnnVar.k(b2.d)) != null) {
                                            byte[] bArr = mop.b;
                                            valueOf = ((mpk) k).toBuilder().d((mpk) valueOf).n();
                                        }
                                        mnnVar.m(b2.d, valueOf);
                                    }
                                }
                            } else {
                                switch (b2.ad().ordinal()) {
                                    case 0:
                                        valueOf = Double.valueOf(mndVar.a());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 1:
                                        valueOf = Float.valueOf(mndVar.b());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 2:
                                        valueOf = Long.valueOf(mndVar.k());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 3:
                                        valueOf = Long.valueOf(mndVar.n());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 4:
                                        valueOf = Integer.valueOf(mndVar.f());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.PRODUCT /* 5 */:
                                        valueOf = Long.valueOf(mndVar.j());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.SMS /* 6 */:
                                        valueOf = Integer.valueOf(mndVar.e());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.TEXT /* 7 */:
                                        valueOf = Boolean.valueOf(mndVar.O());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 8:
                                        valueOf = mndVar.u();
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.WIFI /* 9 */:
                                        if (!b2.ah()) {
                                            Object k2 = mnnVar.k(b2.d);
                                            if (k2 instanceof mnz) {
                                                mpz b3 = mpt.a.b(k2);
                                                if (!((mnz) k2).isMutable()) {
                                                    Object e = b3.e();
                                                    b3.h(e, k2);
                                                    mnnVar.m(b2.d, e);
                                                    k2 = e;
                                                }
                                                mndVar.w(k2, b3, mnlVar);
                                                break;
                                            }
                                        }
                                        Class<?> cls = b2.c.getClass();
                                        mndVar.N(3);
                                        valueOf = mndVar.r(mpt.a.a(cls), mnlVar);
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.GEO /* 10 */:
                                        if (!b2.ah()) {
                                            Object k3 = mnnVar.k(b2.d);
                                            if (k3 instanceof mnz) {
                                                mpz b4 = mpt.a.b(k3);
                                                if (!((mnz) k3).isMutable()) {
                                                    Object e2 = b4.e();
                                                    b4.h(e2, k3);
                                                    mnnVar.m(b2.d, e2);
                                                    k3 = e2;
                                                }
                                                mndVar.x(k3, b4, mnlVar);
                                                break;
                                            }
                                        }
                                        valueOf = mndVar.t(b2.c.getClass(), mnlVar);
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.CALENDAR_EVENT /* 11 */:
                                        valueOf = mndVar.o();
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.DRIVER_LICENSE /* 12 */:
                                        valueOf = Integer.valueOf(mndVar.i());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case Barcode.BOARDING_PASS /* 13 */:
                                        throw new IllegalStateException("Shouldn't reach here.");
                                    case 14:
                                        valueOf = Integer.valueOf(mndVar.g());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 15:
                                        valueOf = Long.valueOf(mndVar.l());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 16:
                                        valueOf = Integer.valueOf(mndVar.h());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    case 17:
                                        valueOf = Long.valueOf(mndVar.m());
                                        if (b2.ah()) {
                                        }
                                        break;
                                    default:
                                        valueOf = null;
                                        if (b2.ah()) {
                                        }
                                        break;
                                }
                            }
                        } else {
                            if (obj3 == null) {
                                obj3 = mqiVar.b(obj);
                            }
                            if (!mqiVar.a(obj3, mndVar, 0)) {
                                obj2 = obj3;
                                for (int i4 = this.k; i4 < this.l; i4++) {
                                    obj2 = A(obj, this.j[i4], obj2, mqiVar, obj);
                                }
                            }
                        }
                    }
                } else {
                    int v = v(r);
                    try {
                        int i5 = 1;
                        switch (u(v)) {
                            case 0:
                                mqo.q(obj, w(v), mndVar.a());
                                H(obj, r);
                                break;
                            case 1:
                                mqo.r(obj, w(v), mndVar.b());
                                H(obj, r);
                                break;
                            case 2:
                                mqo.t(obj, w(v), mndVar.k());
                                H(obj, r);
                                break;
                            case 3:
                                mqo.t(obj, w(v), mndVar.n());
                                H(obj, r);
                                break;
                            case 4:
                                mqo.s(obj, w(v), mndVar.f());
                                H(obj, r);
                                break;
                            case Barcode.PRODUCT /* 5 */:
                                mqo.t(obj, w(v), mndVar.j());
                                H(obj, r);
                                break;
                            case Barcode.SMS /* 6 */:
                                mqo.s(obj, w(v), mndVar.e());
                                H(obj, r);
                                break;
                            case Barcode.TEXT /* 7 */:
                                mqo.m(obj, w(v), mndVar.O());
                                H(obj, r);
                                break;
                            case 8:
                                T(obj, v, mndVar);
                                H(obj, r);
                                break;
                            case Barcode.WIFI /* 9 */:
                                mpk mpkVar = (mpk) C(obj, r);
                                mndVar.x(mpkVar, z(r), mnlVar);
                                J(obj, r, mpkVar);
                                break;
                            case Barcode.GEO /* 10 */:
                                mqo.u(obj, w(v), mndVar.o());
                                H(obj, r);
                                break;
                            case Barcode.CALENDAR_EVENT /* 11 */:
                                mqo.s(obj, w(v), mndVar.i());
                                H(obj, r);
                                break;
                            case Barcode.DRIVER_LICENSE /* 12 */:
                                int d = mndVar.d();
                                mod y = y(r);
                                if (y != null && !y.a(d)) {
                                    obj3 = mqa.h(obj, c, d, obj3, mqiVar);
                                    break;
                                }
                                mqo.s(obj, w(v), d);
                                H(obj, r);
                                break;
                            case Barcode.BOARDING_PASS /* 13 */:
                                mqo.s(obj, w(v), mndVar.g());
                                H(obj, r);
                                break;
                            case 14:
                                mqo.t(obj, w(v), mndVar.l());
                                H(obj, r);
                                break;
                            case 15:
                                mqo.s(obj, w(v), mndVar.h());
                                H(obj, r);
                                break;
                            case 16:
                                mqo.t(obj, w(v), mndVar.m());
                                H(obj, r);
                                break;
                            case 17:
                                mpk mpkVar2 = (mpk) C(obj, r);
                                mndVar.w(mpkVar2, z(r), mnlVar);
                                J(obj, r, mpkVar2);
                                break;
                            case 18:
                                mndVar.z(mic.t(obj, w(v)));
                                break;
                            case 19:
                                mndVar.D(mic.t(obj, w(v)));
                                break;
                            case 20:
                                mndVar.F(mic.t(obj, w(v)));
                                break;
                            case 21:
                                mndVar.M(mic.t(obj, w(v)));
                                break;
                            case 22:
                                mndVar.E(mic.t(obj, w(v)));
                                break;
                            case 23:
                                mndVar.C(mic.t(obj, w(v)));
                                break;
                            case 24:
                                mndVar.B(mic.t(obj, w(v)));
                                break;
                            case 25:
                                mndVar.y(mic.t(obj, w(v)));
                                break;
                            case 26:
                                if (M(v)) {
                                    mndVar.K(mic.t(obj, w(v)), true);
                                    break;
                                } else {
                                    mndVar.K(mic.t(obj, w(v)), false);
                                    break;
                                }
                            case 27:
                                mpz z = z(r);
                                List t = mic.t(obj, w(v));
                                int i6 = mndVar.a;
                                if (mqt.b(i6) != 2) {
                                    throw new moq();
                                }
                                while (true) {
                                    t.add(mndVar.s(z, mnlVar));
                                    if (!((mnc) mndVar.c).C() && mndVar.b == 0) {
                                        int m = ((mnc) mndVar.c).m();
                                        if (m != i6) {
                                            mndVar.b = m;
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 28:
                                List t2 = mic.t(obj, w(v));
                                if (mqt.b(mndVar.a) != 2) {
                                    throw new moq();
                                }
                                while (true) {
                                    t2.add(mndVar.o());
                                    if (((mnc) mndVar.c).C()) {
                                        break;
                                    }
                                    int m2 = ((mnc) mndVar.c).m();
                                    if (m2 != mndVar.a) {
                                        mndVar.b = m2;
                                        break;
                                    }
                                }
                                break;
                            case 29:
                                mndVar.L(mic.t(obj, w(v)));
                                break;
                            case 30:
                                List t3 = mic.t(obj, w(v));
                                mndVar.A(t3);
                                obj3 = mqa.g(obj, c, t3, y(r), obj3, mqiVar);
                                break;
                            case 31:
                                mndVar.G(mic.t(obj, w(v)));
                                break;
                            case 32:
                                mndVar.H(mic.t(obj, w(v)));
                                break;
                            case 33:
                                mndVar.I(mic.t(obj, w(v)));
                                break;
                            case 34:
                                mndVar.J(mic.t(obj, w(v)));
                                break;
                            case 35:
                                mndVar.z(mic.t(obj, w(v)));
                                break;
                            case 36:
                                mndVar.D(mic.t(obj, w(v)));
                                break;
                            case 37:
                                mndVar.F(mic.t(obj, w(v)));
                                break;
                            case 38:
                                mndVar.M(mic.t(obj, w(v)));
                                break;
                            case 39:
                                mndVar.E(mic.t(obj, w(v)));
                                break;
                            case 40:
                                mndVar.C(mic.t(obj, w(v)));
                                break;
                            case 41:
                                mndVar.B(mic.t(obj, w(v)));
                                break;
                            case 42:
                                mndVar.y(mic.t(obj, w(v)));
                                break;
                            case 43:
                                mndVar.L(mic.t(obj, w(v)));
                                break;
                            case 44:
                                List t4 = mic.t(obj, w(v));
                                mndVar.A(t4);
                                obj3 = mqa.g(obj, c, t4, y(r), obj3, mqiVar);
                                break;
                            case 45:
                                mndVar.G(mic.t(obj, w(v)));
                                break;
                            case 46:
                                mndVar.H(mic.t(obj, w(v)));
                                break;
                            case 47:
                                mndVar.I(mic.t(obj, w(v)));
                                break;
                            case 48:
                                mndVar.J(mic.t(obj, w(v)));
                                break;
                            case 49:
                                long w = w(v);
                                mpz z2 = z(r);
                                List t5 = mic.t(obj, w);
                                int i7 = mndVar.a;
                                if (mqt.b(i7) != 3) {
                                    throw new moq();
                                }
                                while (true) {
                                    t5.add(mndVar.r(z2, mnlVar));
                                    if (!((mnc) mndVar.c).C() && mndVar.b == 0) {
                                        int m3 = ((mnc) mndVar.c).m();
                                        if (m3 != i7) {
                                            mndVar.b = m3;
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 50:
                                Object B = B(r);
                                long w2 = w(v(r));
                                Object h = mqo.h(obj, w2);
                                if (h == null) {
                                    h = mic.r();
                                    mqo.u(obj, w2, h);
                                } else if (mic.p(h)) {
                                    Object r2 = mic.r();
                                    mic.q(r2, h);
                                    mqo.u(obj, w2, r2);
                                    h = r2;
                                }
                                mpf mpfVar = (mpf) h;
                                mpe o = mic.o(B);
                                mndVar.N(2);
                                int e3 = ((mnc) mndVar.c).e(((mnc) mndVar.c).n());
                                Object obj4 = o.a;
                                Object obj5 = o.b;
                                while (true) {
                                    try {
                                        int c2 = mndVar.c();
                                        if (c2 != i && !((mnc) mndVar.c).C()) {
                                            if (c2 != i5) {
                                                if (c2 != 2) {
                                                    try {
                                                        if (!mndVar.P()) {
                                                            throw new mor("Unable to parse map entry.");
                                                            break;
                                                        }
                                                    } catch (moq unused) {
                                                        try {
                                                            if (!mndVar.P()) {
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            ((mnc) mndVar.c).A(e3);
                                                            throw th;
                                                        }
                                                    }
                                                } else {
                                                    obj5 = mndVar.q((mqr) o.d, o.b.getClass(), mnlVar);
                                                }
                                            } else {
                                                try {
                                                    obj4 = mndVar.q((mqr) o.c, null, null);
                                                } catch (moq unused2) {
                                                    if (!mndVar.P()) {
                                                        i = Integer.MAX_VALUE;
                                                        i5 = 1;
                                                    } else {
                                                        throw new mor("Unable to parse map entry.");
                                                    }
                                                }
                                            }
                                            i = Integer.MAX_VALUE;
                                            i5 = 1;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                mpfVar.put(obj4, obj5);
                                ((mnc) mndVar.c).A(e3);
                                break;
                            case 51:
                                mqo.u(obj, w(v), Double.valueOf(mndVar.a()));
                                I(obj, c, r);
                                break;
                            case 52:
                                mqo.u(obj, w(v), Float.valueOf(mndVar.b()));
                                I(obj, c, r);
                                break;
                            case 53:
                                mqo.u(obj, w(v), Long.valueOf(mndVar.k()));
                                I(obj, c, r);
                                break;
                            case 54:
                                mqo.u(obj, w(v), Long.valueOf(mndVar.n()));
                                I(obj, c, r);
                                break;
                            case 55:
                                mqo.u(obj, w(v), Integer.valueOf(mndVar.f()));
                                I(obj, c, r);
                                break;
                            case 56:
                                mqo.u(obj, w(v), Long.valueOf(mndVar.j()));
                                I(obj, c, r);
                                break;
                            case 57:
                                mqo.u(obj, w(v), Integer.valueOf(mndVar.e()));
                                I(obj, c, r);
                                break;
                            case 58:
                                mqo.u(obj, w(v), Boolean.valueOf(mndVar.O()));
                                I(obj, c, r);
                                break;
                            case 59:
                                T(obj, v, mndVar);
                                I(obj, c, r);
                                break;
                            case 60:
                                mpk mpkVar3 = (mpk) D(obj, c, r);
                                mndVar.x(mpkVar3, z(r), mnlVar);
                                K(obj, c, r, mpkVar3);
                                break;
                            case 61:
                                mqo.u(obj, w(v), mndVar.o());
                                I(obj, c, r);
                                break;
                            case 62:
                                mqo.u(obj, w(v), Integer.valueOf(mndVar.i()));
                                I(obj, c, r);
                                break;
                            case 63:
                                int d2 = mndVar.d();
                                mod y2 = y(r);
                                if (y2 != null && !y2.a(d2)) {
                                    obj3 = mqa.h(obj, c, d2, obj3, mqiVar);
                                    break;
                                }
                                mqo.u(obj, w(v), Integer.valueOf(d2));
                                I(obj, c, r);
                                break;
                            case 64:
                                mqo.u(obj, w(v), Integer.valueOf(mndVar.g()));
                                I(obj, c, r);
                                break;
                            case 65:
                                mqo.u(obj, w(v), Long.valueOf(mndVar.l()));
                                I(obj, c, r);
                                break;
                            case 66:
                                mqo.u(obj, w(v), Integer.valueOf(mndVar.h()));
                                I(obj, c, r);
                                break;
                            case 67:
                                mqo.u(obj, w(v), Long.valueOf(mndVar.m()));
                                I(obj, c, r);
                                break;
                            case 68:
                                mpk mpkVar4 = (mpk) D(obj, c, r);
                                mndVar.w(mpkVar4, z(r), mnlVar);
                                K(obj, c, r, mpkVar4);
                                break;
                            default:
                                if (obj3 == null) {
                                    try {
                                        obj3 = mqiVar.b(obj);
                                    } catch (moq unused3) {
                                        if (obj3 == null) {
                                            obj3 = mqiVar.b(obj);
                                        }
                                        if (!mqiVar.a(obj3, mndVar, 0)) {
                                            obj2 = obj3;
                                            for (int i8 = this.k; i8 < this.l; i8++) {
                                                obj2 = A(obj, this.j[i8], obj2, mqiVar, obj);
                                            }
                                            if (obj2 == null) {
                                            }
                                        }
                                    }
                                }
                                if (!mqiVar.a(obj3, mndVar, 0)) {
                                    obj2 = obj3;
                                    for (int i9 = this.k; i9 < this.l; i9++) {
                                        obj2 = A(obj, this.j[i9], obj2, mqiVar, obj);
                                    }
                                }
                                break;
                        }
                    } catch (moq unused4) {
                    }
                }
            } catch (Throwable th3) {
                Object obj6 = obj3;
                for (int i10 = this.k; i10 < this.l; i10++) {
                    obj6 = A(obj, this.j[i10], obj6, mqiVar, obj);
                }
                if (obj6 != null) {
                    mqi.g(obj, (mqj) obj6);
                }
                throw th3;
            }
        }
        if (obj2 == null) {
            mqi.g(obj, (mqj) obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x064b  */
    @Override // defpackage.mpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Object obj, nzl nzlVar) {
        Map.Entry entry;
        Iterator it;
        int[] iArr;
        int i;
        int i2;
        Map.Entry entry2;
        int i3;
        int[] iArr2;
        Map.Entry entry3;
        Map.Entry entry4;
        if (this.h) {
            mnn u = mic.u(obj);
            if (!u.h()) {
                Iterator d = u.d();
                entry = (Map.Entry) d.next();
                it = d;
                iArr = this.c;
                Unsafe unsafe = b;
                int i4 = 1048575;
                int i5 = 1048575;
                int i6 = 0;
                i = 0;
                while (i < iArr.length) {
                    int v = v(i);
                    int p = p(i);
                    int u2 = u(v);
                    if (u2 <= 17) {
                        int i7 = this.c[i + 2];
                        int i8 = i7 & i4;
                        if (i8 != i5) {
                            if (i8 == i4) {
                                entry4 = entry;
                                i6 = 0;
                            } else {
                                entry4 = entry;
                                i6 = unsafe.getInt(obj, i8);
                            }
                            i5 = i8;
                        } else {
                            entry4 = entry;
                        }
                        i2 = i5;
                        i3 = 1 << (i7 >>> 20);
                        entry2 = entry4;
                    } else {
                        i2 = i5;
                        entry2 = entry;
                        i3 = 0;
                    }
                    int i9 = i6;
                    while (entry2 != null && ((mnw) entry2.getKey()).a <= p) {
                        mic.E(nzlVar, entry2);
                        if (it.hasNext()) {
                            entry2 = (Map.Entry) it.next();
                        } else {
                            entry2 = null;
                        }
                    }
                    long w = w(v);
                    switch (u2) {
                        case 0:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.i(p, mqo.b(obj, w));
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 1:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.m(p, mqo.c(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 2:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.p(p, unsafe.getLong(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 3:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.y(p, unsafe.getLong(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 4:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.o(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.PRODUCT /* 5 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.l(p, unsafe.getLong(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.SMS /* 6 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.k(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.TEXT /* 7 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.g(p, mqo.w(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 8:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                V(p, unsafe.getObject(obj, w), nzlVar);
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.WIFI /* 9 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.q(p, unsafe.getObject(obj, w), z(i));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.GEO /* 10 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.h(p, (mmy) unsafe.getObject(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.CALENDAR_EVENT /* 11 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.x(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.DRIVER_LICENSE /* 12 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.j(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case Barcode.BOARDING_PASS /* 13 */:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.s(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 14:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.t(p, unsafe.getLong(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 15:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.u(p, unsafe.getInt(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 16:
                            iArr2 = iArr;
                            entry3 = entry2;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.v(p, unsafe.getLong(obj, w));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 17:
                            entry3 = entry2;
                            iArr2 = iArr;
                            if (O(obj, i, i2, i9, i3)) {
                                nzlVar.n(p, unsafe.getObject(obj, w), z(i));
                            } else {
                                continue;
                            }
                            i += 3;
                            i5 = i2;
                            entry = entry3;
                            i6 = i9;
                            iArr = iArr2;
                            i4 = 1048575;
                        case 18:
                            mqa.q(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 19:
                            mqa.u(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 20:
                            mqa.x(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 21:
                            mqa.F(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 22:
                            mqa.w(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 23:
                            mqa.t(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 24:
                            mqa.s(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 25:
                            mqa.o(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 26:
                            mqa.D(p(i), (List) unsafe.getObject(obj, w), nzlVar);
                            break;
                        case 27:
                            mqa.y(p(i), (List) unsafe.getObject(obj, w), nzlVar, z(i));
                            break;
                        case 28:
                            mqa.p(p(i), (List) unsafe.getObject(obj, w), nzlVar);
                            break;
                        case 29:
                            mqa.E(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 30:
                            mqa.r(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 31:
                            mqa.z(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 32:
                            mqa.A(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 33:
                            mqa.B(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 34:
                            mqa.C(p(i), (List) unsafe.getObject(obj, w), nzlVar, false);
                            break;
                        case 35:
                            mqa.q(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 36:
                            mqa.u(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 37:
                            mqa.x(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 38:
                            mqa.F(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 39:
                            mqa.w(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 40:
                            mqa.t(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 41:
                            mqa.s(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 42:
                            mqa.o(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 43:
                            mqa.E(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 44:
                            mqa.r(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 45:
                            mqa.z(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 46:
                            mqa.A(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 47:
                            mqa.B(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 48:
                            mqa.C(p(i), (List) unsafe.getObject(obj, w), nzlVar, true);
                            break;
                        case 49:
                            mqa.v(p(i), (List) unsafe.getObject(obj, w), nzlVar, z(i));
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, w);
                            if (object != null) {
                                mpe o = mic.o(B(i));
                                Object obj2 = nzlVar.a;
                                Iterator it2 = ((mpf) object).entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry5 = (Map.Entry) it2.next();
                                    ((mnh) nzlVar.a).A(p, 2);
                                    ((mnh) nzlVar.a).C(nzl.d(o, entry5.getKey(), entry5.getValue()));
                                    nzl.e((mnh) nzlVar.a, o, entry5.getKey(), entry5.getValue());
                                }
                                break;
                            }
                            break;
                        case 51:
                            if (R(obj, p, i)) {
                                nzlVar.i(p, n(obj, w));
                                break;
                            }
                            break;
                        case 52:
                            if (R(obj, p, i)) {
                                nzlVar.m(p, o(obj, w));
                                break;
                            }
                            break;
                        case 53:
                            if (R(obj, p, i)) {
                                nzlVar.p(p, x(obj, w));
                                break;
                            }
                            break;
                        case 54:
                            if (R(obj, p, i)) {
                                nzlVar.y(p, x(obj, w));
                                break;
                            }
                            break;
                        case 55:
                            if (R(obj, p, i)) {
                                nzlVar.o(p, q(obj, w));
                                break;
                            }
                            break;
                        case 56:
                            if (R(obj, p, i)) {
                                nzlVar.l(p, x(obj, w));
                                break;
                            }
                            break;
                        case 57:
                            if (R(obj, p, i)) {
                                nzlVar.k(p, q(obj, w));
                                break;
                            }
                            break;
                        case 58:
                            if (R(obj, p, i)) {
                                nzlVar.g(p, S(obj, w));
                                break;
                            }
                            break;
                        case 59:
                            if (R(obj, p, i)) {
                                V(p, unsafe.getObject(obj, w), nzlVar);
                                break;
                            }
                            break;
                        case 60:
                            if (R(obj, p, i)) {
                                nzlVar.q(p, unsafe.getObject(obj, w), z(i));
                                break;
                            }
                            break;
                        case 61:
                            if (R(obj, p, i)) {
                                nzlVar.h(p, (mmy) unsafe.getObject(obj, w));
                                break;
                            }
                            break;
                        case 62:
                            if (R(obj, p, i)) {
                                nzlVar.x(p, q(obj, w));
                                break;
                            }
                            break;
                        case 63:
                            if (R(obj, p, i)) {
                                nzlVar.j(p, q(obj, w));
                                break;
                            }
                            break;
                        case 64:
                            if (R(obj, p, i)) {
                                nzlVar.s(p, q(obj, w));
                                break;
                            }
                            break;
                        case 65:
                            if (R(obj, p, i)) {
                                nzlVar.t(p, x(obj, w));
                                break;
                            }
                            break;
                        case 66:
                            if (R(obj, p, i)) {
                                nzlVar.u(p, q(obj, w));
                                break;
                            }
                            break;
                        case 67:
                            if (R(obj, p, i)) {
                                nzlVar.v(p, x(obj, w));
                                break;
                            }
                            break;
                        case 68:
                            if (R(obj, p, i)) {
                                nzlVar.n(p, unsafe.getObject(obj, w), z(i));
                                break;
                            }
                            break;
                    }
                    iArr2 = iArr;
                    entry3 = entry2;
                    i += 3;
                    i5 = i2;
                    entry = entry3;
                    i6 = i9;
                    iArr = iArr2;
                    i4 = 1048575;
                }
                while (entry != null) {
                    mic.E(nzlVar, entry);
                    if (it.hasNext()) {
                        entry = (Map.Entry) it.next();
                    } else {
                        entry = null;
                    }
                }
                mqi.f(obj).f(nzlVar);
            }
        }
        entry = null;
        it = null;
        iArr = this.c;
        Unsafe unsafe2 = b;
        int i42 = 1048575;
        int i52 = 1048575;
        int i62 = 0;
        i = 0;
        while (i < iArr.length) {
        }
        while (entry != null) {
        }
        mqi.f(obj).f(nzlVar);
    }
}
