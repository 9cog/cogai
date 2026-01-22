package com.google.android.gms.internal.play_billing;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p3<T> implements x3<T> {

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f6873o = new int[0];

    /* renamed from: p  reason: collision with root package name */
    private static final Unsafe f6874p = y4.l();

    /* renamed from: a  reason: collision with root package name */
    private final int[] f6875a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f6876b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6877c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6878d;

    /* renamed from: e  reason: collision with root package name */
    private final m3 f6879e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f6880f;

    /* renamed from: g  reason: collision with root package name */
    private final int[] f6881g;

    /* renamed from: h  reason: collision with root package name */
    private final int f6882h;

    /* renamed from: i  reason: collision with root package name */
    private final int f6883i;

    /* renamed from: j  reason: collision with root package name */
    private final a3 f6884j;

    /* renamed from: k  reason: collision with root package name */
    private final o4 f6885k;

    /* renamed from: l  reason: collision with root package name */
    private final t1 f6886l;

    /* renamed from: m  reason: collision with root package name */
    private final r3 f6887m;

    /* renamed from: n  reason: collision with root package name */
    private final h3 f6888n;

    private p3(int[] iArr, Object[] objArr, int i10, int i11, m3 m3Var, int i12, boolean z9, int[] iArr2, int i13, int i14, r3 r3Var, a3 a3Var, o4 o4Var, t1 t1Var, h3 h3Var) {
        this.f6875a = iArr;
        this.f6876b = objArr;
        this.f6877c = i10;
        this.f6878d = i11;
        boolean z10 = false;
        if (t1Var != null && t1Var.c(m3Var)) {
            z10 = true;
        }
        this.f6880f = z10;
        this.f6881g = iArr2;
        this.f6882h = i13;
        this.f6883i = i14;
        this.f6887m = r3Var;
        this.f6884j = a3Var;
        this.f6885k = o4Var;
        this.f6886l = t1Var;
        this.f6879e = m3Var;
        this.f6888n = h3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p3 A(Class cls, j3 j3Var, r3 r3Var, a3 a3Var, o4 o4Var, t1 t1Var, h3 h3Var) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char charAt3;
        int i17;
        char charAt4;
        int i18;
        char charAt5;
        int i19;
        char charAt6;
        int i20;
        char charAt7;
        int i21;
        char charAt8;
        int i22;
        char charAt9;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int i27;
        w3 w3Var;
        int i28;
        String str;
        int i29;
        int i30;
        int i31;
        Field O;
        char charAt11;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field O2;
        Object obj2;
        Field O3;
        int i35;
        char charAt12;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        if (!(j3Var instanceof w3)) {
            l4 l4Var = (l4) j3Var;
            throw null;
        }
        w3 w3Var2 = (w3) j3Var;
        String b10 = w3Var2.b();
        int length = b10.length();
        char c10 = 55296;
        if (b10.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i10 = i39 + 1;
                if (b10.charAt(i39) < 55296) {
                    break;
                }
                i39 = i10;
            }
        } else {
            i10 = 1;
        }
        int i40 = i10 + 1;
        int charAt16 = b10.charAt(i10);
        if (charAt16 >= 55296) {
            int i41 = charAt16 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                charAt15 = b10.charAt(i40);
                if (charAt15 < 55296) {
                    break;
                }
                i41 |= (charAt15 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            charAt16 = i41 | (charAt15 << i42);
            i40 = i38;
        }
        if (charAt16 == 0) {
            iArr = f6873o;
            i14 = 0;
            charAt = 0;
            charAt2 = 0;
            i12 = 0;
            i15 = 0;
            i11 = 0;
            i13 = 0;
        } else {
            int i43 = i40 + 1;
            int charAt17 = b10.charAt(i40);
            if (charAt17 >= 55296) {
                int i44 = charAt17 & 8191;
                int i45 = 13;
                while (true) {
                    i23 = i43 + 1;
                    charAt10 = b10.charAt(i43);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i44 |= (charAt10 & 8191) << i45;
                    i45 += 13;
                    i43 = i23;
                }
                charAt17 = i44 | (charAt10 << i45);
                i43 = i23;
            }
            int i46 = i43 + 1;
            int charAt18 = b10.charAt(i43);
            if (charAt18 >= 55296) {
                int i47 = charAt18 & 8191;
                int i48 = 13;
                while (true) {
                    i22 = i46 + 1;
                    charAt9 = b10.charAt(i46);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i47 |= (charAt9 & 8191) << i48;
                    i48 += 13;
                    i46 = i22;
                }
                charAt18 = i47 | (charAt9 << i48);
                i46 = i22;
            }
            int i49 = i46 + 1;
            int charAt19 = b10.charAt(i46);
            if (charAt19 >= 55296) {
                int i50 = charAt19 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    charAt8 = b10.charAt(i49);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i50 |= (charAt8 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                charAt19 = i50 | (charAt8 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            int charAt20 = b10.charAt(i49);
            if (charAt20 >= 55296) {
                int i53 = charAt20 & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    charAt7 = b10.charAt(i52);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i53 |= (charAt7 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                charAt20 = i53 | (charAt7 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            charAt = b10.charAt(i52);
            if (charAt >= 55296) {
                int i56 = charAt & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    charAt6 = b10.charAt(i55);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i56 |= (charAt6 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                charAt = i56 | (charAt6 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            charAt2 = b10.charAt(i55);
            if (charAt2 >= 55296) {
                int i59 = charAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    charAt5 = b10.charAt(i58);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i59 |= (charAt5 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                charAt2 = i59 | (charAt5 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int charAt21 = b10.charAt(i58);
            if (charAt21 >= 55296) {
                int i62 = charAt21 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    charAt4 = b10.charAt(i61);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i62 |= (charAt4 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                charAt21 = i62 | (charAt4 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int charAt22 = b10.charAt(i61);
            if (charAt22 >= 55296) {
                int i65 = charAt22 & 8191;
                int i66 = 13;
                while (true) {
                    i16 = i64 + 1;
                    charAt3 = b10.charAt(i64);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i65 |= (charAt3 & 8191) << i66;
                    i66 += 13;
                    i64 = i16;
                }
                charAt22 = i65 | (charAt3 << i66);
                i64 = i16;
            }
            i11 = charAt17 + charAt17 + charAt18;
            iArr = new int[charAt22 + charAt2 + charAt21];
            i12 = charAt19;
            i13 = charAt22;
            i14 = charAt17;
            i15 = charAt20;
            i40 = i64;
        }
        Unsafe unsafe = f6874p;
        Object[] c11 = w3Var2.c();
        Class<?> cls2 = w3Var2.zza().getClass();
        int i67 = i13 + charAt2;
        int i68 = charAt + charAt;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr = new Object[i68];
        int i69 = i13;
        int i70 = i67;
        int i71 = 0;
        int i72 = 0;
        while (i40 < length) {
            int i73 = i40 + 1;
            int charAt23 = b10.charAt(i40);
            if (charAt23 >= c10) {
                int i74 = charAt23 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i37 = i75 + 1;
                    charAt14 = b10.charAt(i75);
                    if (charAt14 < c10) {
                        break;
                    }
                    i74 |= (charAt14 & 8191) << i76;
                    i76 += 13;
                    i75 = i37;
                }
                charAt23 = i74 | (charAt14 << i76);
                i24 = i37;
            } else {
                i24 = i73;
            }
            int i77 = i24 + 1;
            int charAt24 = b10.charAt(i24);
            if (charAt24 >= c10) {
                int i78 = charAt24 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i36 = i79 + 1;
                    charAt13 = b10.charAt(i79);
                    if (charAt13 < c10) {
                        break;
                    }
                    i78 |= (charAt13 & 8191) << i80;
                    i80 += 13;
                    i79 = i36;
                }
                charAt24 = i78 | (charAt13 << i80);
                i25 = i36;
            } else {
                i25 = i77;
            }
            if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i81 = charAt24 & 255;
            int i82 = charAt24 & RecognitionOptions.PDF417;
            int i83 = length;
            if (i81 >= 51) {
                int i84 = i25 + 1;
                int charAt25 = b10.charAt(i25);
                char c12 = 55296;
                if (charAt25 >= 55296) {
                    int i85 = 13;
                    int i86 = charAt25 & 8191;
                    int i87 = i84;
                    while (true) {
                        i35 = i87 + 1;
                        charAt12 = b10.charAt(i87);
                        if (charAt12 < c12) {
                            break;
                        }
                        i86 |= (charAt12 & 8191) << i85;
                        i85 += 13;
                        i87 = i35;
                        c12 = 55296;
                    }
                    charAt25 = i86 | (charAt12 << i85);
                    i33 = i35;
                } else {
                    i33 = i84;
                }
                int i88 = i33;
                int i89 = i81 - 51;
                i27 = i15;
                if (i89 == 9 || i89 == 17) {
                    i34 = i11 + 1;
                    int i90 = i72 / 3;
                    objArr[i90 + i90 + 1] = c11[i11];
                } else {
                    if (i89 == 12) {
                        if (w3Var2.a() == 1 || i82 != 0) {
                            i34 = i11 + 1;
                            int i91 = i72 / 3;
                            objArr[i91 + i91 + 1] = c11[i11];
                        } else {
                            i82 = 0;
                        }
                    }
                    int i92 = charAt25 + charAt25;
                    obj = c11[i92];
                    if (obj instanceof Field) {
                        O2 = O(cls2, (String) obj);
                        c11[i92] = O2;
                    } else {
                        O2 = (Field) obj;
                    }
                    i26 = i12;
                    i31 = (int) unsafe.objectFieldOffset(O2);
                    int i93 = i92 + 1;
                    obj2 = c11[i93];
                    if (obj2 instanceof Field) {
                        O3 = O(cls2, (String) obj2);
                        c11[i93] = O3;
                    } else {
                        O3 = (Field) obj2;
                    }
                    str = b10;
                    i28 = (int) unsafe.objectFieldOffset(O3);
                    i29 = i88;
                    i30 = 0;
                    w3Var = w3Var2;
                }
                i11 = i34;
                int i922 = charAt25 + charAt25;
                obj = c11[i922];
                if (obj instanceof Field) {
                }
                i26 = i12;
                i31 = (int) unsafe.objectFieldOffset(O2);
                int i932 = i922 + 1;
                obj2 = c11[i932];
                if (obj2 instanceof Field) {
                }
                str = b10;
                i28 = (int) unsafe.objectFieldOffset(O3);
                i29 = i88;
                i30 = 0;
                w3Var = w3Var2;
            } else {
                i26 = i12;
                i27 = i15;
                int i94 = i11 + 1;
                Field O4 = O(cls2, (String) c11[i11]);
                if (i81 == 9 || i81 == 17) {
                    w3Var = w3Var2;
                    int i95 = i72 / 3;
                    objArr[i95 + i95 + 1] = O4.getType();
                } else {
                    if (i81 == 27) {
                        w3Var = w3Var2;
                        i32 = i94 + 1;
                    } else if (i81 == 49) {
                        i32 = i94 + 1;
                        w3Var = w3Var2;
                    } else if (i81 == 12 || i81 == 30 || i81 == 44) {
                        w3Var = w3Var2;
                        if (w3Var2.a() == 1 || i82 != 0) {
                            i32 = i94 + 1;
                            int i96 = i72 / 3;
                            objArr[i96 + i96 + 1] = c11[i94];
                            i94 = i32;
                        } else {
                            i82 = 0;
                        }
                    } else {
                        if (i81 == 50) {
                            int i97 = i94 + 1;
                            int i98 = i69 + 1;
                            iArr[i69] = i72;
                            int i99 = i72 / 3;
                            int i100 = i99 + i99;
                            objArr[i100] = c11[i94];
                            if (i82 != 0) {
                                i94 = i97 + 1;
                                objArr[i100 + 1] = c11[i97];
                                i69 = i98;
                            } else {
                                i94 = i97;
                                i69 = i98;
                                i82 = 0;
                            }
                        }
                        w3Var = w3Var2;
                    }
                    int i101 = i72 / 3;
                    objArr[i101 + i101 + 1] = c11[i94];
                    i94 = i32;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(O4);
                i28 = 1048575;
                if ((charAt24 & RecognitionOptions.AZTEC) == 0 || i81 > 17) {
                    str = b10;
                    i29 = i25;
                    i30 = 0;
                } else {
                    int i102 = i25 + 1;
                    int charAt26 = b10.charAt(i25);
                    if (charAt26 >= 55296) {
                        int i103 = charAt26 & 8191;
                        int i104 = 13;
                        while (true) {
                            i29 = i102 + 1;
                            charAt11 = b10.charAt(i102);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i103 |= (charAt11 & 8191) << i104;
                            i104 += 13;
                            i102 = i29;
                        }
                        charAt26 = i103 | (charAt11 << i104);
                    } else {
                        i29 = i102;
                    }
                    int i105 = i14 + i14 + (charAt26 / 32);
                    Object obj3 = c11[i105];
                    str = b10;
                    if (obj3 instanceof Field) {
                        O = (Field) obj3;
                    } else {
                        O = O(cls2, (String) obj3);
                        c11[i105] = O;
                    }
                    i30 = charAt26 % 32;
                    i28 = (int) unsafe.objectFieldOffset(O);
                }
                if (i81 >= 18 && i81 <= 49) {
                    iArr[i70] = objectFieldOffset;
                    i70++;
                }
                i11 = i94;
                i31 = objectFieldOffset;
            }
            int i106 = i72 + 1;
            iArr2[i72] = charAt23;
            int i107 = i106 + 1;
            iArr2[i106] = i31 | ((charAt24 & RecognitionOptions.QR_CODE) != 0 ? 268435456 : 0) | ((charAt24 & RecognitionOptions.UPC_A) != 0 ? 536870912 : 0) | (i82 != 0 ? Integer.MIN_VALUE : 0) | (i81 << 20);
            i72 = i107 + 1;
            iArr2[i107] = (i30 << 20) | i28;
            i40 = i29;
            length = i83;
            w3Var2 = w3Var;
            b10 = str;
            i15 = i27;
            i12 = i26;
            c10 = 55296;
        }
        w3 w3Var3 = w3Var2;
        return new p3(iArr2, objArr, i12, i15, w3Var3.zza(), w3Var3.a(), false, iArr, i13, i67, r3Var, a3Var, o4Var, t1Var, h3Var);
    }

    private static double B(Object obj, long j10) {
        return ((Double) y4.k(obj, j10)).doubleValue();
    }

    private static float C(Object obj, long j10) {
        return ((Float) y4.k(obj, j10)).floatValue();
    }

    private static int D(Object obj, long j10) {
        return ((Integer) y4.k(obj, j10)).intValue();
    }

    private final int E(int i10) {
        return this.f6875a[i10 + 2];
    }

    private final int F(int i10, int i11) {
        int length = (this.f6875a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f6875a[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int G(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int H(int i10) {
        return this.f6875a[i10 + 1];
    }

    private static long I(Object obj, long j10) {
        return ((Long) y4.k(obj, j10)).longValue();
    }

    private final k2 J(int i10) {
        int i11 = i10 / 3;
        return (k2) this.f6876b[i11 + i11 + 1];
    }

    private final x3 K(int i10) {
        Object[] objArr = this.f6876b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        x3 x3Var = (x3) objArr[i12];
        if (x3Var != null) {
            return x3Var;
        }
        x3 b10 = u3.a().b((Class) objArr[i12 + 1]);
        this.f6876b[i12] = b10;
        return b10;
    }

    private final Object L(int i10) {
        int i11 = i10 / 3;
        return this.f6876b[i11 + i11];
    }

    private final Object M(Object obj, int i10) {
        x3 K = K(i10);
        int H = H(i10) & 1048575;
        if (r(obj, i10)) {
            Object object = f6874p.getObject(obj, H);
            if (u(object)) {
                return object;
            }
            Object b10 = K.b();
            if (object != null) {
                K.f(b10, object);
            }
            return b10;
        }
        return K.b();
    }

    private final Object N(Object obj, int i10, int i11) {
        x3 K = K(i11);
        if (v(obj, i10, i11)) {
            Object object = f6874p.getObject(obj, H(i11) & 1048575);
            if (u(object)) {
                return object;
            }
            Object b10 = K.b();
            if (object != null) {
                K.f(b10, object);
            }
            return b10;
        }
        return K.b();
    }

    private static Field O(Class cls, String str) {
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

    private static void j(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void k(Object obj, Object obj2, int i10) {
        if (r(obj2, i10)) {
            Unsafe unsafe = f6874p;
            long H = H(i10) & 1048575;
            Object object = unsafe.getObject(obj2, H);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6875a[i10] + " is present but null: " + obj2.toString());
            }
            x3 K = K(i10);
            if (!r(obj, i10)) {
                if (u(object)) {
                    Object b10 = K.b();
                    K.f(b10, object);
                    unsafe.putObject(obj, H, b10);
                } else {
                    unsafe.putObject(obj, H, object);
                }
                m(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, H);
            if (!u(object2)) {
                Object b11 = K.b();
                K.f(b11, object2);
                unsafe.putObject(obj, H, b11);
                object2 = b11;
            }
            K.f(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i10) {
        int i11 = this.f6875a[i10];
        if (v(obj2, i11, i10)) {
            Unsafe unsafe = f6874p;
            long H = H(i10) & 1048575;
            Object object = unsafe.getObject(obj2, H);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6875a[i10] + " is present but null: " + obj2.toString());
            }
            x3 K = K(i10);
            if (!v(obj, i11, i10)) {
                if (u(object)) {
                    Object b10 = K.b();
                    K.f(b10, object);
                    unsafe.putObject(obj, H, b10);
                } else {
                    unsafe.putObject(obj, H, object);
                }
                n(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, H);
            if (!u(object2)) {
                Object b11 = K.b();
                K.f(b11, object2);
                unsafe.putObject(obj, H, b11);
                object2 = b11;
            }
            K.f(object2, object);
        }
    }

    private final void m(Object obj, int i10) {
        int E = E(i10);
        long j10 = 1048575 & E;
        if (j10 == 1048575) {
            return;
        }
        y4.v(obj, j10, (1 << (E >>> 20)) | y4.h(obj, j10));
    }

    private final void n(Object obj, int i10, int i11) {
        y4.v(obj, E(i11) & 1048575, i10);
    }

    private final void o(Object obj, int i10, Object obj2) {
        f6874p.putObject(obj, H(i10) & 1048575, obj2);
        m(obj, i10);
    }

    private final void p(Object obj, int i10, int i11, Object obj2) {
        f6874p.putObject(obj, H(i11) & 1048575, obj2);
        n(obj, i10, i11);
    }

    private final boolean q(Object obj, Object obj2, int i10) {
        return r(obj, i10) == r(obj2, i10);
    }

    private final boolean r(Object obj, int i10) {
        int E = E(i10);
        long j10 = E & 1048575;
        if (j10 != 1048575) {
            return (y4.h(obj, j10) & (1 << (E >>> 20))) != 0;
        }
        int H = H(i10);
        long j11 = H & 1048575;
        switch (G(H)) {
            case 0:
                return Double.doubleToRawLongBits(y4.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(y4.g(obj, j11)) != 0;
            case 2:
                return y4.i(obj, j11) != 0;
            case 3:
                return y4.i(obj, j11) != 0;
            case 4:
                return y4.h(obj, j11) != 0;
            case 5:
                return y4.i(obj, j11) != 0;
            case 6:
                return y4.h(obj, j11) != 0;
            case 7:
                return y4.B(obj, j11);
            case 8:
                Object k10 = y4.k(obj, j11);
                if (k10 instanceof String) {
                    return !((String) k10).isEmpty();
                } else if (k10 instanceof f1) {
                    return !f1.f6798f.equals(k10);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return y4.k(obj, j11) != null;
            case 10:
                return !f1.f6798f.equals(y4.k(obj, j11));
            case 11:
                return y4.h(obj, j11) != 0;
            case 12:
                return y4.h(obj, j11) != 0;
            case 13:
                return y4.h(obj, j11) != 0;
            case 14:
                return y4.i(obj, j11) != 0;
            case 15:
                return y4.h(obj, j11) != 0;
            case 16:
                return y4.i(obj, j11) != 0;
            case 17:
                return y4.k(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? r(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean t(Object obj, int i10, x3 x3Var) {
        return x3Var.c(y4.k(obj, i10 & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof g2) {
            return ((g2) obj).y();
        }
        return true;
    }

    private final boolean v(Object obj, int i10, int i11) {
        return y4.h(obj, (long) (E(i11) & 1048575)) == i10;
    }

    private static boolean w(Object obj, long j10) {
        return ((Boolean) y4.k(obj, j10)).booleanValue();
    }

    private static final void x(int i10, Object obj, h5 h5Var) {
        if (obj instanceof String) {
            h5Var.w(i10, (String) obj);
        } else {
            h5Var.c(i10, (f1) obj);
        }
    }

    static p4 z(Object obj) {
        g2 g2Var = (g2) obj;
        p4 p4Var = g2Var.zzc;
        if (p4Var == p4.c()) {
            p4 f10 = p4.f();
            g2Var.zzc = f10;
            return f10;
        }
        return p4Var;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void a(Object obj) {
        int i10;
        if (u(obj)) {
            if (obj instanceof g2) {
                g2 g2Var = (g2) obj;
                g2Var.w(Integer.MAX_VALUE);
                g2Var.zza = 0;
                g2Var.u();
            }
            int[] iArr = this.f6875a;
            while (i10 < iArr.length) {
                int H = H(i10);
                int i11 = 1048575 & H;
                int G = G(H);
                long j10 = i11;
                if (G != 9) {
                    if (G != 60 && G != 68) {
                        switch (G) {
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
                                this.f6884j.a(obj, j10);
                                break;
                            case 50:
                                Unsafe unsafe = f6874p;
                                Object object = unsafe.getObject(obj, j10);
                                if (object == null) {
                                    break;
                                } else {
                                    ((g3) object).e();
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                }
                        }
                    } else {
                        if (!v(obj, this.f6875a[i10], i10)) {
                        }
                        K(i10).a(f6874p.getObject(obj, j10));
                    }
                }
                i10 = r(obj, i10) ? 0 : i10 + 3;
                K(i10).a(f6874p.getObject(obj, j10));
            }
            this.f6885k.g(obj);
            if (this.f6880f) {
                this.f6886l.b(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final Object b() {
        return ((g2) this.f6879e).m();
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f6882h) {
            int[] iArr = this.f6881g;
            int[] iArr2 = this.f6875a;
            int i15 = iArr[i14];
            int i16 = iArr2[i15];
            int H = H(i15);
            int i17 = this.f6875a[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f6874p.getInt(obj, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & H) != 0 && !s(obj, i15, i10, i11, i19)) {
                return false;
            }
            int G = G(H);
            if (G != 9 && G != 17) {
                if (G != 27) {
                    if (G == 60 || G == 68) {
                        if (v(obj, i16, i15) && !t(obj, H, K(i15))) {
                            return false;
                        }
                    } else if (G != 49) {
                        if (G == 50 && !((g3) y4.k(obj, H & 1048575)).isEmpty()) {
                            f3 f3Var = (f3) L(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) y4.k(obj, H & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    x3 K = K(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!K.c(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (s(obj, i15, i10, i11, i19) && !t(obj, H, K(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        if (this.f6880f) {
            this.f6886l.a(obj);
            throw null;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00cc, code lost:
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e0, code lost:
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e2, code lost:
        r6 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e6, code lost:
        r1 = r1 + r6;
     */
    @Override // com.google.android.gms.internal.play_billing.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(Object obj) {
        int i10;
        double f10;
        int i11;
        float g10;
        long i12;
        int h10;
        boolean B;
        int i13;
        Object k10;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f6875a.length; i15 += 3) {
            int H = H(i15);
            int[] iArr = this.f6875a;
            int i16 = 1048575 & H;
            int G = G(H);
            int i17 = iArr[i15];
            long j10 = i16;
            int i18 = 37;
            switch (G) {
                case 0:
                    i10 = i14 * 53;
                    f10 = y4.f(obj, j10);
                    i12 = Double.doubleToLongBits(f10);
                    byte[] bArr = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 1:
                    i11 = i14 * 53;
                    g10 = y4.g(obj, j10);
                    h10 = Float.floatToIntBits(g10);
                    i14 = i11 + h10;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i14 * 53;
                    i12 = y4.i(obj, j10);
                    byte[] bArr2 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i11 = i14 * 53;
                    h10 = y4.h(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 7:
                    i11 = i14 * 53;
                    B = y4.B(obj, j10);
                    h10 = o2.a(B);
                    i14 = i11 + h10;
                    break;
                case 8:
                    i11 = i14 * 53;
                    h10 = ((String) y4.k(obj, j10)).hashCode();
                    i14 = i11 + h10;
                    break;
                case 9:
                    i13 = i14 * 53;
                    k10 = y4.k(obj, j10);
                    break;
                case 10:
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
                case 50:
                    i11 = i14 * 53;
                    h10 = y4.k(obj, j10).hashCode();
                    i14 = i11 + h10;
                    break;
                case 17:
                    i13 = i14 * 53;
                    k10 = y4.k(obj, j10);
                    break;
                case 51:
                    if (v(obj, i17, i15)) {
                        i10 = i14 * 53;
                        f10 = B(obj, j10);
                        i12 = Double.doubleToLongBits(f10);
                        byte[] bArr22 = o2.f6865d;
                        i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (v(obj, i17, i15)) {
                        i11 = i14 * 53;
                        g10 = C(obj, j10);
                        h10 = Float.floatToIntBits(g10);
                        i14 = i11 + h10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i10 = i14 * 53;
                    i12 = I(obj, j10);
                    byte[] bArr222 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 54:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i10 = i14 * 53;
                    i12 = I(obj, j10);
                    byte[] bArr2222 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 55:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 56:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i10 = i14 * 53;
                    i12 = I(obj, j10);
                    byte[] bArr22222 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 57:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 58:
                    if (v(obj, i17, i15)) {
                        i11 = i14 * 53;
                        B = w(obj, j10);
                        h10 = o2.a(B);
                        i14 = i11 + h10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = ((String) y4.k(obj, j10)).hashCode();
                    i14 = i11 + h10;
                    break;
                case 60:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = y4.k(obj, j10).hashCode();
                    i14 = i11 + h10;
                    break;
                case 61:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = y4.k(obj, j10).hashCode();
                    i14 = i11 + h10;
                    break;
                case 62:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 63:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 64:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 65:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i10 = i14 * 53;
                    i12 = I(obj, j10);
                    byte[] bArr222222 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 66:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = D(obj, j10);
                    i14 = i11 + h10;
                    break;
                case 67:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i10 = i14 * 53;
                    i12 = I(obj, j10);
                    byte[] bArr2222222 = o2.f6865d;
                    i14 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 68:
                    if (!v(obj, i17, i15)) {
                        break;
                    }
                    i11 = i14 * 53;
                    h10 = y4.k(obj, j10).hashCode();
                    i14 = i11 + h10;
                    break;
            }
        }
        int hashCode = (i14 * 53) + this.f6885k.d(obj).hashCode();
        if (this.f6880f) {
            this.f6886l.a(obj);
            throw null;
        }
        return hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:244:0x0500, code lost:
        if ((r1 instanceof com.google.android.gms.internal.play_billing.f1) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0503, code lost:
        r0 = com.google.android.gms.internal.play_billing.n1.w(r0);
        r1 = com.google.android.gms.internal.play_billing.n1.v((java.lang.String) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d1, code lost:
        if ((r1 instanceof com.google.android.gms.internal.play_billing.f1) != false) goto L60;
     */
    @Override // com.google.android.gms.internal.play_billing.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(Object obj) {
        int i10;
        int i11;
        int i12;
        long j10;
        int i13;
        long j11;
        long j12;
        int i14;
        Object object;
        Object object2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j13;
        Object object3;
        int j14;
        int m10;
        int size;
        int i21;
        int r9;
        int w9;
        int w10;
        int w11;
        int k10;
        int i22;
        Unsafe unsafe = f6874p;
        int i23 = 1048575;
        boolean z9 = false;
        int i24 = 1048575;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i26 < this.f6875a.length) {
            int H = H(i26);
            int G = G(H);
            int[] iArr = this.f6875a;
            int i28 = iArr[i26];
            int i29 = iArr[i26 + 2];
            int i30 = i29 & i23;
            if (G <= 17) {
                if (i30 != i24) {
                    i25 = i30 == i23 ? 0 : unsafe.getInt(obj, i30);
                    i24 = i30;
                }
                i12 = 1 << (i29 >>> 20);
                i10 = i24;
                i11 = i25;
            } else {
                i10 = i24;
                i11 = i25;
                i12 = 0;
            }
            int i31 = H & i23;
            if (G >= y1.zzJ.zza()) {
                y1.zzW.zza();
            }
            long j15 = i31;
            switch (G) {
                case 0:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 1:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 2:
                    j10 = j15;
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    i13 = i28 << 3;
                    j11 = unsafe.getLong(obj, j10);
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 3:
                    j10 = j15;
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    i13 = i28 << 3;
                    j11 = unsafe.getLong(obj, j10);
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 4:
                    j12 = j15;
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    i13 = i28 << 3;
                    i17 = unsafe.getInt(obj, j12);
                    j11 = i17;
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 5:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 6:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 7:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 1;
                    i27 += j14;
                    break;
                case 8:
                    if (s(obj, i26, i10, i11, i12)) {
                        i14 = i28 << 3;
                        object = unsafe.getObject(obj, j15);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (s(obj, i26, i10, i11, i12)) {
                        object2 = unsafe.getObject(obj, j15);
                        j14 = z3.n(i28, object2, K(i26));
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (s(obj, i26, i10, i11, i12)) {
                        i14 = i28 << 3;
                        object = unsafe.getObject(obj, j15);
                        int w12 = n1.w(i14);
                        int o10 = ((f1) object).o();
                        j14 = w12 + n1.w(o10) + o10;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (s(obj, i26, i10, i11, i12)) {
                        i15 = i28 << 3;
                        i16 = unsafe.getInt(obj, j15);
                        r9 = n1.w(i15);
                        w11 = n1.w(i16);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    j12 = j15;
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    i13 = i28 << 3;
                    i17 = unsafe.getInt(obj, j12);
                    j11 = i17;
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 13:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 14:
                    if (!s(obj, i26, i10, i11, i12)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 15:
                    if (s(obj, i26, i10, i11, i12)) {
                        i18 = i28 << 3;
                        i19 = unsafe.getInt(obj, j15);
                        r9 = n1.w(i18);
                        i16 = (i19 >> 31) ^ (i19 + i19);
                        w11 = n1.w(i16);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (s(obj, i26, i10, i11, i12)) {
                        i20 = i28 << 3;
                        j13 = unsafe.getLong(obj, j15);
                        r9 = n1.w(i20);
                        j11 = (j13 >> 63) ^ (j13 + j13);
                        w11 = n1.x(j11);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (s(obj, i26, i10, i11, i12)) {
                        object3 = unsafe.getObject(obj, j15);
                        j14 = n1.t(i28, (m3) object3, K(i26));
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 18:
                case 23:
                case 32:
                    j14 = z3.j(i28, (List) unsafe.getObject(obj, j15), z9);
                    i27 += j14;
                    break;
                case 19:
                case 24:
                case 31:
                    j14 = z3.h(i28, (List) unsafe.getObject(obj, j15), z9);
                    i27 += j14;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j15);
                    int i32 = z3.f6984d;
                    if (list.size() != 0) {
                        m10 = z3.m(list) + (list.size() * n1.w(i28 << 3));
                        i27 += m10;
                        break;
                    }
                    m10 = 0;
                    i27 += m10;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j15);
                    int i33 = z3.f6984d;
                    size = list2.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.r(list2);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j15);
                    int i34 = z3.f6984d;
                    size = list3.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.l(list3);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 25:
                    int i35 = z3.f6984d;
                    int size2 = ((List) unsafe.getObject(obj, j15)).size();
                    if (size2 != 0) {
                        j14 = size2 * (n1.w(i28 << 3) + 1);
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 26:
                    List list4 = (List) unsafe.getObject(obj, j15);
                    int i36 = z3.f6984d;
                    int size3 = list4.size();
                    if (size3 != 0) {
                        m10 = n1.w(i28 << 3) * size3;
                        if (list4 instanceof u2) {
                            u2 u2Var = (u2) list4;
                            for (int i37 = 0; i37 < size3; i37++) {
                                Object c10 = u2Var.c(i37);
                                if (c10 instanceof f1) {
                                    int o11 = ((f1) c10).o();
                                    m10 += n1.w(o11) + o11;
                                } else {
                                    m10 += n1.v((String) c10);
                                }
                            }
                        } else {
                            for (int i38 = 0; i38 < size3; i38++) {
                                Object obj2 = list4.get(i38);
                                if (obj2 instanceof f1) {
                                    int o12 = ((f1) obj2).o();
                                    m10 += n1.w(o12) + o12;
                                } else {
                                    m10 += n1.v((String) obj2);
                                }
                            }
                        }
                        i27 += m10;
                        break;
                    }
                    m10 = 0;
                    i27 += m10;
                case 27:
                    List list5 = (List) unsafe.getObject(obj, j15);
                    x3 K = K(i26);
                    int i39 = z3.f6984d;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        w9 = 0;
                    } else {
                        w9 = n1.w(i28 << 3) * size4;
                        for (int i40 = 0; i40 < size4; i40++) {
                            Object obj3 = list5.get(i40);
                            if (obj3 instanceof s2) {
                                int a10 = ((s2) obj3).a();
                                w9 += n1.w(a10) + a10;
                            } else {
                                w9 += n1.u((m3) obj3, K);
                            }
                        }
                    }
                    i27 += w9;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(obj, j15);
                    int i41 = z3.f6984d;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        w10 = 0;
                    } else {
                        w10 = size5 * n1.w(i28 << 3);
                        for (int i42 = 0; i42 < list6.size(); i42++) {
                            int o13 = ((f1) list6.get(i42)).o();
                            w10 += n1.w(o13) + o13;
                        }
                    }
                    i27 += w10;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(obj, j15);
                    int i43 = z3.f6984d;
                    size = list7.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.q(list7);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 30:
                    List list8 = (List) unsafe.getObject(obj, j15);
                    int i44 = z3.f6984d;
                    size = list8.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.g(list8);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 33:
                    List list9 = (List) unsafe.getObject(obj, j15);
                    int i45 = z3.f6984d;
                    size = list9.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.o(list9);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 34:
                    List list10 = (List) unsafe.getObject(obj, j15);
                    int i46 = z3.f6984d;
                    size = list10.size();
                    if (size != 0) {
                        i21 = i28 << 3;
                        r9 = z3.p(list10);
                        w11 = size * n1.w(i21);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    }
                    j14 = 0;
                    i27 += j14;
                case 35:
                    k10 = z3.k((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 36:
                    k10 = z3.i((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 37:
                    k10 = z3.m((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 38:
                    k10 = z3.r((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 39:
                    k10 = z3.l((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 40:
                    k10 = z3.k((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 41:
                    k10 = z3.i((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 42:
                    int i47 = z3.f6984d;
                    k10 = ((List) unsafe.getObject(obj, j15)).size();
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 43:
                    k10 = z3.q((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 44:
                    k10 = z3.g((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 45:
                    k10 = z3.i((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 46:
                    k10 = z3.k((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 47:
                    k10 = z3.o((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 48:
                    k10 = z3.p((List) unsafe.getObject(obj, j15));
                    if (k10 <= 0) {
                        break;
                    }
                    w10 = n1.w(i28 << 3) + n1.w(k10) + k10;
                    i27 += w10;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(obj, j15);
                    x3 K2 = K(i26);
                    int i48 = z3.f6984d;
                    int size6 = list11.size();
                    if (size6 == 0) {
                        i22 = 0;
                    } else {
                        i22 = 0;
                        for (int i49 = 0; i49 < size6; i49++) {
                            i22 += n1.t(i28, (m3) list11.get(i49), K2);
                        }
                    }
                    i27 += i22;
                    break;
                case 50:
                    g3 g3Var = (g3) unsafe.getObject(obj, j15);
                    f3 f3Var = (f3) L(i26);
                    if (g3Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = g3Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                        break;
                    }
                case 51:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 52:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 53:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    i13 = i28 << 3;
                    j11 = I(obj, j15);
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 54:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    i13 = i28 << 3;
                    j11 = I(obj, j15);
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 55:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    i13 = i28 << 3;
                    i17 = D(obj, j15);
                    j11 = i17;
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 56:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 57:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 58:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 1;
                    i27 += j14;
                    break;
                case 59:
                    if (v(obj, i28, i26)) {
                        i14 = i28 << 3;
                        object = unsafe.getObject(obj, j15);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (v(obj, i28, i26)) {
                        object2 = unsafe.getObject(obj, j15);
                        j14 = z3.n(i28, object2, K(i26));
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (v(obj, i28, i26)) {
                        i14 = i28 << 3;
                        object = unsafe.getObject(obj, j15);
                        int w122 = n1.w(i14);
                        int o102 = ((f1) object).o();
                        j14 = w122 + n1.w(o102) + o102;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (v(obj, i28, i26)) {
                        i15 = i28 << 3;
                        i16 = D(obj, j15);
                        r9 = n1.w(i15);
                        w11 = n1.w(i16);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    i13 = i28 << 3;
                    i17 = D(obj, j15);
                    j11 = i17;
                    r9 = n1.w(i13);
                    w11 = n1.x(j11);
                    j14 = r9 + w11;
                    i27 += j14;
                    break;
                case 64:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 4;
                    i27 += j14;
                    break;
                case 65:
                    if (!v(obj, i28, i26)) {
                        break;
                    }
                    j14 = n1.w(i28 << 3) + 8;
                    i27 += j14;
                    break;
                case 66:
                    if (v(obj, i28, i26)) {
                        i18 = i28 << 3;
                        i19 = D(obj, j15);
                        r9 = n1.w(i18);
                        i16 = (i19 >> 31) ^ (i19 + i19);
                        w11 = n1.w(i16);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (v(obj, i28, i26)) {
                        i20 = i28 << 3;
                        j13 = I(obj, j15);
                        r9 = n1.w(i20);
                        j11 = (j13 >> 63) ^ (j13 + j13);
                        w11 = n1.x(j11);
                        j14 = r9 + w11;
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (v(obj, i28, i26)) {
                        object3 = unsafe.getObject(obj, j15);
                        j14 = n1.t(i28, (m3) object3, K(i26));
                        i27 += j14;
                        break;
                    } else {
                        break;
                    }
            }
            i26 += 3;
            i24 = i10;
            i25 = i11;
            i23 = 1048575;
            z9 = false;
        }
        o4 o4Var = this.f6885k;
        int a11 = i27 + o4Var.a(o4Var.d(obj));
        if (this.f6880f) {
            this.f6886l.a(obj);
            throw null;
        }
        return a11;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void f(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f6875a.length; i10 += 3) {
            int H = H(i10);
            int i11 = 1048575 & H;
            int[] iArr = this.f6875a;
            int G = G(H);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (G) {
                case 0:
                    if (r(obj2, i10)) {
                        y4.t(obj, j10, y4.f(obj2, j10));
                        m(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (r(obj2, i10)) {
                        y4.u(obj, j10, y4.g(obj2, j10));
                        m(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.w(obj, j10, y4.i(obj2, j10));
                    m(obj, i10);
                    break;
                case 3:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.w(obj, j10, y4.i(obj2, j10));
                    m(obj, i10);
                    break;
                case 4:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 5:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.w(obj, j10, y4.i(obj2, j10));
                    m(obj, i10);
                    break;
                case 6:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 7:
                    if (r(obj2, i10)) {
                        y4.r(obj, j10, y4.B(obj2, j10));
                        m(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.x(obj, j10, y4.k(obj2, j10));
                    m(obj, i10);
                    break;
                case 9:
                case 17:
                    k(obj, obj2, i10);
                    break;
                case 10:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.x(obj, j10, y4.k(obj2, j10));
                    m(obj, i10);
                    break;
                case 11:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 12:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 13:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 14:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.w(obj, j10, y4.i(obj2, j10));
                    m(obj, i10);
                    break;
                case 15:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.v(obj, j10, y4.h(obj2, j10));
                    m(obj, i10);
                    break;
                case 16:
                    if (!r(obj2, i10)) {
                        break;
                    }
                    y4.w(obj, j10, y4.i(obj2, j10));
                    m(obj, i10);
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
                    this.f6884j.b(obj, obj2, j10);
                    break;
                case 50:
                    int i13 = z3.f6984d;
                    y4.x(obj, j10, h3.a(y4.k(obj, j10), y4.k(obj2, j10)));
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
                    if (!v(obj2, i12, i10)) {
                        break;
                    }
                    y4.x(obj, j10, y4.k(obj2, j10));
                    n(obj, i12, i10);
                    break;
                case 60:
                case 68:
                    l(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!v(obj2, i12, i10)) {
                        break;
                    }
                    y4.x(obj, j10, y4.k(obj2, j10));
                    n(obj, i12, i10);
                    break;
            }
        }
        z3.v(this.f6885k, obj, obj2);
        if (this.f6880f) {
            this.f6886l.a(obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final boolean g(Object obj, Object obj2) {
        for (int i10 = 0; i10 < this.f6875a.length; i10 += 3) {
            int H = H(i10);
            long j10 = H & 1048575;
            switch (G(H)) {
                case 0:
                    if (q(obj, obj2, i10) && Double.doubleToLongBits(y4.f(obj, j10)) == Double.doubleToLongBits(y4.f(obj2, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (q(obj, obj2, i10) && Float.floatToIntBits(y4.g(obj, j10)) == Float.floatToIntBits(y4.g(obj2, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (q(obj, obj2, i10) && y4.i(obj, j10) == y4.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (q(obj, obj2, i10) && y4.i(obj, j10) == y4.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (q(obj, obj2, i10) && y4.i(obj, j10) == y4.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (q(obj, obj2, i10) && y4.B(obj, j10) == y4.B(obj2, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (q(obj, obj2, i10) && z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (q(obj, obj2, i10) && z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (q(obj, obj2, i10) && z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (q(obj, obj2, i10) && y4.i(obj, j10) == y4.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (q(obj, obj2, i10) && y4.h(obj, j10) == y4.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (q(obj, obj2, i10) && y4.i(obj, j10) == y4.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (q(obj, obj2, i10) && z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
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
                case 50:
                    if (z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
                    } else {
                        return false;
                    }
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
                    long E = E(i10) & 1048575;
                    if (y4.h(obj, E) == y4.h(obj2, E) && z3.f(y4.k(obj, j10), y4.k(obj2, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (this.f6885k.d(obj).equals(this.f6885k.d(obj2))) {
            if (this.f6880f) {
                this.f6886l.a(obj);
                this.f6886l.a(obj2);
                throw null;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void h(Object obj, h5 h5Var) {
        int i10;
        int i11;
        int i12;
        double f10;
        float g10;
        long j10;
        long j11;
        int i13;
        long j12;
        int i14;
        boolean B;
        Object object;
        Object object2;
        Object object3;
        int i15;
        int i16;
        int i17;
        long j13;
        int i18;
        long j14;
        Object object4;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        List list;
        if (this.f6880f) {
            this.f6886l.a(obj);
            throw null;
        }
        int[] iArr = this.f6875a;
        Unsafe unsafe = f6874p;
        int i27 = 1048575;
        int i28 = 1048575;
        int i29 = 0;
        int i30 = 0;
        while (i30 < iArr.length) {
            int H = H(i30);
            int[] iArr2 = this.f6875a;
            int G = G(H);
            int i31 = iArr2[i30];
            boolean z9 = true;
            if (G <= 17) {
                int i32 = iArr2[i30 + 2];
                int i33 = i32 & i27;
                if (i33 != i28) {
                    i29 = i33 == i27 ? 0 : unsafe.getInt(obj, i33);
                    i28 = i33;
                }
                i10 = i28;
                i11 = i29;
                i12 = 1 << (i32 >>> 20);
            } else {
                i10 = i28;
                i11 = i29;
                i12 = 0;
            }
            long j15 = H & i27;
            switch (G) {
                case 0:
                    if (s(obj, i30, i10, i11, i12)) {
                        f10 = y4.f(obj, j15);
                        h5Var.o(i31, f10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (s(obj, i30, i10, i11, i12)) {
                        g10 = y4.g(obj, j15);
                        h5Var.q(i31, g10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (s(obj, i30, i10, i11, i12)) {
                        j10 = unsafe.getLong(obj, j15);
                        h5Var.h(i31, j10);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (s(obj, i30, i10, i11, i12)) {
                        j11 = unsafe.getLong(obj, j15);
                        h5Var.F(i31, j11);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (s(obj, i30, i10, i11, i12)) {
                        i13 = unsafe.getInt(obj, j15);
                        h5Var.n(i31, i13);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (s(obj, i30, i10, i11, i12)) {
                        j12 = unsafe.getLong(obj, j15);
                        h5Var.u(i31, j12);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (s(obj, i30, i10, i11, i12)) {
                        i14 = unsafe.getInt(obj, j15);
                        h5Var.f(i31, i14);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (s(obj, i30, i10, i11, i12)) {
                        B = y4.B(obj, j15);
                        h5Var.g(i31, B);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (s(obj, i30, i10, i11, i12)) {
                        object = unsafe.getObject(obj, j15);
                        x(i31, object, h5Var);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (s(obj, i30, i10, i11, i12)) {
                        object2 = unsafe.getObject(obj, j15);
                        h5Var.z(i31, object2, K(i30));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (s(obj, i30, i10, i11, i12)) {
                        object3 = unsafe.getObject(obj, j15);
                        h5Var.c(i31, (f1) object3);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (s(obj, i30, i10, i11, i12)) {
                        i15 = unsafe.getInt(obj, j15);
                        h5Var.a(i31, i15);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (s(obj, i30, i10, i11, i12)) {
                        i16 = unsafe.getInt(obj, j15);
                        h5Var.l(i31, i16);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (s(obj, i30, i10, i11, i12)) {
                        i17 = unsafe.getInt(obj, j15);
                        h5Var.B(i31, i17);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (s(obj, i30, i10, i11, i12)) {
                        j13 = unsafe.getLong(obj, j15);
                        h5Var.x(i31, j13);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (s(obj, i30, i10, i11, i12)) {
                        i18 = unsafe.getInt(obj, j15);
                        h5Var.v(i31, i18);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (s(obj, i30, i10, i11, i12)) {
                        j14 = unsafe.getLong(obj, j15);
                        h5Var.J(i31, j14);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (s(obj, i30, i10, i11, i12)) {
                        object4 = unsafe.getObject(obj, j15);
                        h5Var.I(i31, object4, K(i30));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    z9 = false;
                    i19 = this.f6875a[i30];
                    z3.y(i19, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 19:
                    z9 = false;
                    i20 = this.f6875a[i30];
                    z3.C(i20, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 20:
                    z9 = false;
                    i21 = this.f6875a[i30];
                    z3.E(i21, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 21:
                    z9 = false;
                    i22 = this.f6875a[i30];
                    z3.e(i22, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 22:
                    z9 = false;
                    i23 = this.f6875a[i30];
                    z3.D(i23, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 23:
                    z9 = false;
                    i24 = this.f6875a[i30];
                    z3.B(i24, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 24:
                    z9 = false;
                    i25 = this.f6875a[i30];
                    z3.A(i25, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 25:
                    i26 = this.f6875a[i30];
                    list = (List) unsafe.getObject(obj, j15);
                    z9 = false;
                    z3.x(i26, list, h5Var, z9);
                    break;
                case 26:
                    int i34 = this.f6875a[i30];
                    List list2 = (List) unsafe.getObject(obj, j15);
                    int i35 = z3.f6984d;
                    if (list2 != null && !list2.isEmpty()) {
                        h5Var.A(i34, list2);
                        break;
                    }
                    break;
                case 27:
                    int i36 = this.f6875a[i30];
                    List list3 = (List) unsafe.getObject(obj, j15);
                    x3 K = K(i30);
                    int i37 = z3.f6984d;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i38 = 0; i38 < list3.size(); i38++) {
                            ((o1) h5Var).z(i36, list3.get(i38), K);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i39 = this.f6875a[i30];
                    List list4 = (List) unsafe.getObject(obj, j15);
                    int i40 = z3.f6984d;
                    if (list4 != null && !list4.isEmpty()) {
                        h5Var.e(i39, list4);
                        break;
                    }
                    break;
                case 29:
                    z3.d(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 30:
                    z3.z(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 31:
                    z3.F(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 32:
                    z3.a(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 33:
                    z3.b(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 34:
                    z3.c(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, false);
                    break;
                case 35:
                    i19 = this.f6875a[i30];
                    z3.y(i19, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 36:
                    i20 = this.f6875a[i30];
                    z3.C(i20, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 37:
                    i21 = this.f6875a[i30];
                    z3.E(i21, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 38:
                    i22 = this.f6875a[i30];
                    z3.e(i22, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 39:
                    i23 = this.f6875a[i30];
                    z3.D(i23, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 40:
                    i24 = this.f6875a[i30];
                    z3.B(i24, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 41:
                    i25 = this.f6875a[i30];
                    z3.A(i25, (List) unsafe.getObject(obj, j15), h5Var, z9);
                    break;
                case 42:
                    i26 = this.f6875a[i30];
                    list = (List) unsafe.getObject(obj, j15);
                    z3.x(i26, list, h5Var, z9);
                    break;
                case 43:
                    z3.d(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 44:
                    z3.z(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 45:
                    z3.F(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 46:
                    z3.a(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 47:
                    z3.b(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 48:
                    z3.c(this.f6875a[i30], (List) unsafe.getObject(obj, j15), h5Var, true);
                    break;
                case 49:
                    int i41 = this.f6875a[i30];
                    List list5 = (List) unsafe.getObject(obj, j15);
                    x3 K2 = K(i30);
                    int i42 = z3.f6984d;
                    if (list5 != null && !list5.isEmpty()) {
                        for (int i43 = 0; i43 < list5.size(); i43++) {
                            ((o1) h5Var).I(i41, list5.get(i43), K2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j15) != null) {
                        f3 f3Var = (f3) L(i30);
                        throw null;
                    }
                    break;
                case 51:
                    if (v(obj, i31, i30)) {
                        f10 = B(obj, j15);
                        h5Var.o(i31, f10);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (v(obj, i31, i30)) {
                        g10 = C(obj, j15);
                        h5Var.q(i31, g10);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (v(obj, i31, i30)) {
                        j10 = I(obj, j15);
                        h5Var.h(i31, j10);
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (v(obj, i31, i30)) {
                        j11 = I(obj, j15);
                        h5Var.F(i31, j11);
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (v(obj, i31, i30)) {
                        i13 = D(obj, j15);
                        h5Var.n(i31, i13);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (v(obj, i31, i30)) {
                        j12 = I(obj, j15);
                        h5Var.u(i31, j12);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (v(obj, i31, i30)) {
                        i14 = D(obj, j15);
                        h5Var.f(i31, i14);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (v(obj, i31, i30)) {
                        B = w(obj, j15);
                        h5Var.g(i31, B);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (v(obj, i31, i30)) {
                        object = unsafe.getObject(obj, j15);
                        x(i31, object, h5Var);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (v(obj, i31, i30)) {
                        object2 = unsafe.getObject(obj, j15);
                        h5Var.z(i31, object2, K(i30));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (v(obj, i31, i30)) {
                        object3 = unsafe.getObject(obj, j15);
                        h5Var.c(i31, (f1) object3);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (v(obj, i31, i30)) {
                        i15 = D(obj, j15);
                        h5Var.a(i31, i15);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (v(obj, i31, i30)) {
                        i16 = D(obj, j15);
                        h5Var.l(i31, i16);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (v(obj, i31, i30)) {
                        i17 = D(obj, j15);
                        h5Var.B(i31, i17);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (v(obj, i31, i30)) {
                        j13 = I(obj, j15);
                        h5Var.x(i31, j13);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (v(obj, i31, i30)) {
                        i18 = D(obj, j15);
                        h5Var.v(i31, i18);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (v(obj, i31, i30)) {
                        j14 = I(obj, j15);
                        h5Var.J(i31, j14);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (v(obj, i31, i30)) {
                        object4 = unsafe.getObject(obj, j15);
                        h5Var.I(i31, object4, K(i30));
                        break;
                    } else {
                        break;
                    }
            }
            i30 += 3;
            i28 = i10;
            i29 = i11;
            i27 = 1048575;
        }
        o4 o4Var = this.f6885k;
        o4Var.i(o4Var.d(obj), h5Var);
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void i(Object obj, byte[] bArr, int i10, int i11, r0 r0Var) {
        y(obj, bArr, i10, i11, 0, r0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x061e, code lost:
        if (r1 == 0) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0620, code lost:
        r13.add(com.google.android.gms.internal.play_billing.f1.f6798f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0626, code lost:
        r13.add(com.google.android.gms.internal.play_billing.f1.A(r37, r0, r1));
        r0 = r0 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x062e, code lost:
        if (r0 >= r8) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0630, code lost:
        r1 = com.google.android.gms.internal.play_billing.s0.h(r37, r0, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0636, code lost:
        if (r14 != r10.f6905a) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0638, code lost:
        r0 = com.google.android.gms.internal.play_billing.s0.h(r37, r1, r10);
        r1 = r10.f6905a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x063e, code lost:
        if (r1 < 0) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0642, code lost:
        if (r1 > (r37.length - r0)) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0644, code lost:
        if (r1 != 0) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x064b, code lost:
        throw com.google.android.gms.internal.play_billing.q2.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0650, code lost:
        throw com.google.android.gms.internal.play_billing.q2.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0651, code lost:
        r1 = r0;
        r7 = r14;
        r0 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x079c, code lost:
        if (r3.f6906b != 0) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x079e, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x07a0, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x07a1, code lost:
        r13.m(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x07a4, code lost:
        if (r2 >= r6) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x07a6, code lost:
        r8 = com.google.android.gms.internal.play_billing.s0.h(r37, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x07ac, code lost:
        if (r7 != r3.f6905a) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x07ae, code lost:
        r2 = com.google.android.gms.internal.play_billing.s0.k(r37, r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x07b6, code lost:
        if (r3.f6906b == 0) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x0c3a, code lost:
        if (r6 == 1048575) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x0c3c, code lost:
        r33.putInt(r7, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0c42, code lost:
        r2 = r0.f6882h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0c46, code lost:
        if (r2 >= r0.f6883i) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0c48, code lost:
        r3 = r0.f6881g;
        r5 = r0.f6875a;
        r3 = r3[r2];
        r5 = r5[r3];
        r5 = com.google.android.gms.internal.play_billing.y4.k(r7, r0.H(r3) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0c5a, code lost:
        if (r5 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0c61, code lost:
        if (r0.J(r3) != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0c63, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0c66, code lost:
        r5 = (com.google.android.gms.internal.play_billing.g3) r5;
        r1 = (com.google.android.gms.internal.play_billing.f3) r0.L(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0c6e, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0c71, code lost:
        if (r8 != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0c73, code lost:
        if (r1 != r39) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0c7a, code lost:
        throw com.google.android.gms.internal.play_billing.q2.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0c7b, code lost:
        if (r1 > r39) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0c7d, code lost:
        if (r4 != r8) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0c7f, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0c84, code lost:
        throw com.google.android.gms.internal.play_billing.q2.e();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0210  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:260:0x0626 -> B:261:0x062e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:268:0x0644 -> B:259:0x0620). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:293:0x06cc -> B:294:0x06d0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:299:0x06e2 -> B:291:0x06c1). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:313:0x0716 -> B:314:0x071a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:319:0x072c -> B:309:0x0703). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:351:0x07a0 -> B:352:0x07a1). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:357:0x07b6 -> B:350:0x079e). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int y(Object obj, byte[] bArr, int i10, int i11, int i12, r0 r0Var) {
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int F;
        int i17;
        int i18;
        int i19;
        int i20;
        r0 r0Var2;
        int i21;
        int i22;
        s1 s1Var;
        int i23;
        int i24;
        int i25;
        int i26;
        int k10;
        long j10;
        Unsafe unsafe2;
        Object obj2;
        int i27;
        int i28;
        int i29;
        Unsafe unsafe3;
        r0 r0Var3;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj3;
        r0 r0Var4;
        int i34;
        int i35;
        r0 r0Var5;
        int i36;
        int i37;
        int i38;
        int f10;
        r0 r0Var6;
        int i39;
        int i40;
        int i41;
        int j11;
        int i42;
        int i43;
        int h10;
        int i44;
        int i45;
        int i46;
        Object valueOf;
        long j12;
        int i47;
        int a10;
        Object obj4;
        p3<T> p3Var = this;
        Object obj5 = obj;
        int i48 = i11;
        int i49 = i12;
        r0 r0Var7 = r0Var;
        j(obj);
        Unsafe unsafe4 = f6874p;
        int i50 = 0;
        int i51 = i10;
        int i52 = -1;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        int i56 = 1048575;
        while (true) {
            if (i51 < i48) {
                int i57 = i51 + 1;
                int i58 = bArr[i51];
                if (i58 < 0) {
                    i15 = s0.i(i58, bArr, i57, r0Var7);
                    i14 = r0Var7.f6905a;
                } else {
                    i14 = i58;
                    i15 = i57;
                }
                int i59 = i14 >>> 3;
                if (i59 > i52) {
                    F = (i59 < p3Var.f6877c || i59 > p3Var.f6878d) ? -1 : p3Var.F(i59, i53 / 3);
                } else if (i59 < p3Var.f6877c || i59 > p3Var.f6878d) {
                    i16 = -1;
                    i53 = -1;
                    if (i53 != i16) {
                        i17 = i15;
                        i18 = i55;
                        i19 = i56;
                        i20 = i59;
                        unsafe = unsafe4;
                        r0Var2 = r0Var7;
                        i13 = i49;
                        i21 = 0;
                        i22 = i14;
                    } else {
                        int i60 = i14 & 7;
                        int[] iArr = p3Var.f6875a;
                        int i61 = iArr[i53 + 1];
                        int i62 = i14;
                        int G = G(i61);
                        long j13 = i61 & 1048575;
                        if (G <= 17) {
                            int i63 = iArr[i53 + 2];
                            int i64 = 1 << (i63 >>> 20);
                            int i65 = 1048575;
                            int i66 = i63 & 1048575;
                            if (i66 != i56) {
                                if (i56 != 1048575) {
                                    unsafe4.putInt(obj5, i56, i55);
                                    i31 = i66;
                                    i65 = 1048575;
                                } else {
                                    i31 = i66;
                                }
                                i19 = i31;
                                i55 = i31 == i65 ? 0 : unsafe4.getInt(obj5, i31);
                            } else {
                                i19 = i56;
                            }
                            switch (G) {
                                case 0:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 1) {
                                        i51 = i23 + 8;
                                        i55 |= i64;
                                        y4.t(obj5, j13, Double.longBitsToDouble(s0.n(bArr, i23)));
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 1:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 5) {
                                        i51 = i23 + 4;
                                        i55 |= i64;
                                        y4.u(obj5, j13, Float.intBitsToFloat(s0.b(bArr, i23)));
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 2:
                                case 3:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 0) {
                                        i26 = i64 | i55;
                                        k10 = s0.k(bArr, i23, r0Var7);
                                        j10 = r0Var7.f6906b;
                                        unsafe2 = unsafe4;
                                        obj2 = obj;
                                        unsafe2.putLong(obj2, j13, j10);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i55 = i26;
                                        i51 = k10;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 4:
                                case 11:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 0) {
                                        i55 |= i64;
                                        i51 = s0.h(bArr, i23, r0Var7);
                                        i27 = r0Var7.f6905a;
                                        unsafe4.putInt(obj5, j13, i27);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 5:
                                case 14:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 1) {
                                        k10 = i23 + 8;
                                        i26 = i64 | i55;
                                        j10 = s0.n(bArr, i23);
                                        unsafe2 = unsafe4;
                                        obj2 = obj;
                                        unsafe2.putLong(obj2, j13, j10);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i55 = i26;
                                        i51 = k10;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 5) {
                                        i51 = i23 + 4;
                                        i55 |= i64;
                                        i27 = s0.b(bArr, i23);
                                        unsafe4.putInt(obj5, j13, i27);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 7:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 0) {
                                        i55 |= i64;
                                        i51 = s0.k(bArr, i23, r0Var7);
                                        y4.r(obj5, j13, r0Var7.f6906b != 0);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 8:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 2) {
                                        if ((i61 & 536870912) != 0) {
                                            i51 = s0.h(bArr, i23, r0Var7);
                                            int i67 = r0Var7.f6905a;
                                            if (i67 < 0) {
                                                throw q2.d();
                                            }
                                            int i68 = i55 | i64;
                                            if (i67 == 0) {
                                                r0Var7.f6907c = "";
                                                i28 = i68;
                                            } else {
                                                int i69 = e5.f6795b;
                                                int length = bArr.length;
                                                if ((((length - i51) - i67) | i51 | i67) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i51), Integer.valueOf(i67)));
                                                }
                                                int i70 = i51 + i67;
                                                char[] cArr = new char[i67];
                                                int i71 = 0;
                                                while (i51 < i70) {
                                                    byte b10 = bArr[i51];
                                                    if (z4.d(b10)) {
                                                        i51++;
                                                        cArr[i71] = (char) b10;
                                                        i71++;
                                                    } else {
                                                        while (i51 < i70) {
                                                            int i72 = i51 + 1;
                                                            byte b11 = bArr[i51];
                                                            if (z4.d(b11)) {
                                                                int i73 = i71 + 1;
                                                                cArr[i71] = (char) b11;
                                                                i51 = i72;
                                                                while (true) {
                                                                    i71 = i73;
                                                                    if (i51 < i70) {
                                                                        byte b12 = bArr[i51];
                                                                        if (z4.d(b12)) {
                                                                            i51++;
                                                                            i73 = i71 + 1;
                                                                            cArr[i71] = (char) b12;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (b11 >= -32) {
                                                                if (b11 >= -16) {
                                                                    i29 = i68;
                                                                    if (i72 >= i70 - 2) {
                                                                        throw q2.c();
                                                                    }
                                                                    int i74 = i72 + 1;
                                                                    byte b13 = bArr[i72];
                                                                    int i75 = i74 + 1;
                                                                    z4.a(b11, b13, bArr[i74], bArr[i75], cArr, i71);
                                                                    i71 += 2;
                                                                    i51 = i75 + 1;
                                                                } else if (i72 >= i70 - 1) {
                                                                    throw q2.c();
                                                                } else {
                                                                    int i76 = i72 + 1;
                                                                    i29 = i68;
                                                                    z4.b(b11, bArr[i72], bArr[i76], cArr, i71);
                                                                    i71++;
                                                                    i51 = i76 + 1;
                                                                }
                                                                i68 = i29;
                                                            } else if (i72 >= i70) {
                                                                throw q2.c();
                                                            } else {
                                                                z4.c(b11, bArr[i72], cArr, i71);
                                                                i71++;
                                                                i51 = i72 + 1;
                                                            }
                                                        }
                                                        i28 = i68;
                                                        r0Var7.f6907c = new String(cArr, 0, i71);
                                                        i51 = i70;
                                                    }
                                                }
                                                while (i51 < i70) {
                                                }
                                                i28 = i68;
                                                r0Var7.f6907c = new String(cArr, 0, i71);
                                                i51 = i70;
                                            }
                                            i55 = i28;
                                        } else {
                                            i51 = s0.h(bArr, i23, r0Var7);
                                            int i77 = r0Var7.f6905a;
                                            if (i77 < 0) {
                                                throw q2.d();
                                            }
                                            int i78 = i55 | i64;
                                            if (i77 == 0) {
                                                r0Var7.f6907c = "";
                                            } else {
                                                r0Var7.f6907c = new String(bArr, i51, i77, o2.f6863b);
                                                i51 += i77;
                                            }
                                            i55 = i78;
                                        }
                                        unsafe4.putObject(obj5, j13, r0Var7.f6907c);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                    break;
                                case 9:
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 2) {
                                        Object M = p3Var.M(obj5, i24);
                                        i51 = s0.m(M, p3Var.K(i24), bArr, i15, i11, r0Var);
                                        p3Var.o(obj5, i24, M);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i55 = i64 | i55;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i23 = i15;
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 10:
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 2) {
                                        i55 |= i64;
                                        i51 = s0.a(bArr, i15, r0Var7);
                                        unsafe4.putObject(obj5, j13, r0Var7.f6907c);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i23 = i15;
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 12:
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 != 0) {
                                        i23 = i15;
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i51 = s0.h(bArr, i15, r0Var7);
                                        i27 = r0Var7.f6905a;
                                        k2 J = p3Var.J(i24);
                                        if ((i61 & Integer.MIN_VALUE) == 0 || J == null || J.a(i27)) {
                                            i55 |= i64;
                                            unsafe4.putInt(obj5, j13, i27);
                                            i48 = i11;
                                            i49 = i12;
                                            i53 = i24;
                                            i54 = i25;
                                            i52 = i59;
                                            i56 = i19;
                                            i50 = 0;
                                            break;
                                        } else {
                                            z(obj).j(i25, Long.valueOf(i27));
                                            i48 = i11;
                                            i49 = i12;
                                            i53 = i24;
                                            i54 = i25;
                                            i52 = i59;
                                            i56 = i19;
                                            i50 = 0;
                                        }
                                    }
                                case 15:
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 0) {
                                        i55 |= i64;
                                        i51 = s0.h(bArr, i15, r0Var7);
                                        i27 = j1.a(r0Var7.f6905a);
                                        unsafe4.putInt(obj5, j13, i27);
                                        i48 = i11;
                                        i49 = i12;
                                        i53 = i24;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i23 = i15;
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                case 16:
                                    if (i60 == 0) {
                                        int k11 = s0.k(bArr, i15, r0Var7);
                                        unsafe4.putLong(obj, j13, j1.b(r0Var7.f6906b));
                                        i51 = k11;
                                        i48 = i11;
                                        i49 = i12;
                                        i55 |= i64;
                                        i54 = i62;
                                        i53 = i53;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        break;
                                    } else {
                                        i23 = i15;
                                        i30 = i55;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                                default:
                                    i23 = i15;
                                    i24 = i53;
                                    i25 = i62;
                                    if (i60 == 3) {
                                        Object M2 = p3Var.M(obj5, i24);
                                        i53 = i24;
                                        int l10 = s0.l(M2, p3Var.K(i24), bArr, i23, i11, (i59 << 3) | 4, r0Var);
                                        p3Var.o(obj5, i53, M2);
                                        i49 = i12;
                                        r0Var7 = r0Var7;
                                        i48 = i11;
                                        unsafe4 = unsafe4;
                                        i51 = l10;
                                        i54 = i25;
                                        i52 = i59;
                                        i56 = i19;
                                        i50 = 0;
                                        i55 |= i64;
                                        break;
                                    } else {
                                        i53 = i24;
                                        i62 = i25;
                                        unsafe3 = unsafe4;
                                        r0Var3 = r0Var7;
                                        i30 = i55;
                                        r0Var2 = r0Var3;
                                        i21 = i53;
                                        i17 = i23;
                                        unsafe = unsafe3;
                                        i18 = i30;
                                        i22 = i62;
                                        i20 = i59;
                                        i13 = i12;
                                        break;
                                    }
                            }
                        } else {
                            i18 = i55;
                            i19 = i56;
                            Unsafe unsafe5 = unsafe4;
                            int i79 = i15;
                            r0 r0Var8 = r0Var7;
                            int i80 = i59;
                            if (G == 27) {
                                if (i60 == 2) {
                                    n2 n2Var = (n2) unsafe5.getObject(obj5, j13);
                                    if (!n2Var.a()) {
                                        int size = n2Var.size();
                                        n2Var = n2Var.e(size == 0 ? 10 : size + size);
                                        unsafe5.putObject(obj5, j13, n2Var);
                                    }
                                    int e10 = s0.e(p3Var.K(i53), i62, bArr, i79, i11, n2Var, r0Var);
                                    i49 = i12;
                                    r0Var7 = r0Var8;
                                    i52 = i80;
                                    i48 = i11;
                                    unsafe4 = unsafe5;
                                    i51 = e10;
                                    i54 = i62;
                                    i55 = i18;
                                    i56 = i19;
                                    i50 = 0;
                                } else {
                                    unsafe = unsafe5;
                                    i32 = i79;
                                    r0Var2 = r0Var8;
                                    i33 = i62;
                                }
                            } else if (G <= 49) {
                                long j14 = i61;
                                int i81 = i53;
                                Unsafe unsafe6 = f6874p;
                                n2 n2Var2 = (n2) unsafe6.getObject(obj5, j13);
                                if (n2Var2.a()) {
                                    obj3 = "";
                                } else {
                                    int size2 = n2Var2.size();
                                    if (size2 == 0) {
                                        obj3 = "";
                                        i44 = 10;
                                    } else {
                                        obj3 = "";
                                        i44 = size2 + size2;
                                    }
                                    n2Var2 = n2Var2.e(i44);
                                    unsafe6.putObject(obj5, j13, n2Var2);
                                }
                                n2 n2Var3 = n2Var2;
                                switch (G) {
                                    case 18:
                                    case 35:
                                        r0Var4 = r0Var8;
                                        i48 = i11;
                                        i34 = i79;
                                        i35 = i62;
                                        i21 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 1) {
                                                i51 = i34 + 8;
                                                p1 p1Var = (p1) n2Var3;
                                                p1Var.m(Double.longBitsToDouble(s0.n(bArr, i34)));
                                                while (i51 < i48) {
                                                    int h11 = s0.h(bArr, i51, r0Var4);
                                                    if (i35 != r0Var4.f6905a) {
                                                        break;
                                                    } else {
                                                        p1Var.m(Double.longBitsToDouble(s0.n(bArr, h11)));
                                                        i51 = h11 + 8;
                                                    }
                                                }
                                                break;
                                            }
                                            i51 = i34;
                                            break;
                                        } else {
                                            p1 p1Var2 = (p1) n2Var3;
                                            i51 = s0.h(bArr, i34, r0Var4);
                                            int i82 = r0Var4.f6905a + i51;
                                            while (i51 < i82) {
                                                p1Var2.m(Double.longBitsToDouble(s0.n(bArr, i51)));
                                                i51 += 8;
                                            }
                                            if (i51 != i82) {
                                                throw q2.g();
                                            }
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        r0Var4 = r0Var8;
                                        i48 = i11;
                                        i34 = i79;
                                        i35 = i62;
                                        i21 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 5) {
                                                i51 = i34 + 4;
                                                z1 z1Var = (z1) n2Var3;
                                                z1Var.m(Float.intBitsToFloat(s0.b(bArr, i34)));
                                                while (i51 < i48) {
                                                    int h12 = s0.h(bArr, i51, r0Var4);
                                                    if (i35 != r0Var4.f6905a) {
                                                        break;
                                                    } else {
                                                        z1Var.m(Float.intBitsToFloat(s0.b(bArr, h12)));
                                                        i51 = h12 + 4;
                                                    }
                                                }
                                                break;
                                            }
                                            i51 = i34;
                                            break;
                                        } else {
                                            z1 z1Var2 = (z1) n2Var3;
                                            i51 = s0.h(bArr, i34, r0Var4);
                                            int i83 = r0Var4.f6905a + i51;
                                            while (i51 < i83) {
                                                z1Var2.m(Float.intBitsToFloat(s0.b(bArr, i51)));
                                                i51 += 4;
                                            }
                                            if (i51 != i83) {
                                                throw q2.g();
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        r0Var4 = r0Var8;
                                        i48 = i11;
                                        i34 = i79;
                                        i35 = i62;
                                        i21 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 0) {
                                                b3 b3Var = (b3) n2Var3;
                                                i51 = s0.k(bArr, i34, r0Var4);
                                                while (true) {
                                                    b3Var.o(r0Var4.f6906b);
                                                    if (i51 >= i48) {
                                                        break;
                                                    } else {
                                                        int h13 = s0.h(bArr, i51, r0Var4);
                                                        if (i35 != r0Var4.f6905a) {
                                                            break;
                                                        } else {
                                                            i51 = s0.k(bArr, h13, r0Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            i51 = i34;
                                            break;
                                        } else {
                                            b3 b3Var2 = (b3) n2Var3;
                                            i51 = s0.h(bArr, i34, r0Var4);
                                            int i84 = r0Var4.f6905a + i51;
                                            while (i51 < i84) {
                                                i51 = s0.k(bArr, i51, r0Var4);
                                                b3Var2.o(r0Var4.f6906b);
                                            }
                                            if (i51 != i84) {
                                                throw q2.g();
                                            }
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        r0Var5 = r0Var8;
                                        i36 = i11;
                                        i37 = i79;
                                        i35 = i62;
                                        i38 = i81;
                                        unsafe = unsafe5;
                                        if (i60 == 2) {
                                            f10 = s0.f(bArr, i37, n2Var3, r0Var5);
                                            i34 = i37;
                                            i51 = f10;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            break;
                                        } else {
                                            if (i60 == 0) {
                                                i34 = i37;
                                                r0Var4 = r0Var5;
                                                i21 = i38;
                                                i48 = i36;
                                                i51 = s0.j(i35, bArr, i34, i11, n2Var3, r0Var);
                                                break;
                                            }
                                            i34 = i37;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            i51 = i34;
                                            break;
                                        }
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        r0Var5 = r0Var8;
                                        i36 = i11;
                                        i37 = i79;
                                        i35 = i62;
                                        i38 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 1) {
                                                f10 = i37 + 8;
                                                b3 b3Var3 = (b3) n2Var3;
                                                b3Var3.o(s0.n(bArr, i37));
                                                while (f10 < i36) {
                                                    int h14 = s0.h(bArr, f10, r0Var5);
                                                    if (i35 == r0Var5.f6905a) {
                                                        b3Var3.o(s0.n(bArr, h14));
                                                        f10 = h14 + 8;
                                                    }
                                                }
                                            }
                                            i34 = i37;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            i51 = i34;
                                            break;
                                        } else {
                                            b3 b3Var4 = (b3) n2Var3;
                                            f10 = s0.h(bArr, i37, r0Var5);
                                            int i85 = r0Var5.f6905a + f10;
                                            while (f10 < i85) {
                                                b3Var4.o(s0.n(bArr, f10));
                                                f10 += 8;
                                            }
                                            if (f10 != i85) {
                                                throw q2.g();
                                            }
                                        }
                                        i34 = i37;
                                        i51 = f10;
                                        r0Var4 = r0Var5;
                                        i21 = i38;
                                        i48 = i36;
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        r0Var5 = r0Var8;
                                        i36 = i11;
                                        i37 = i79;
                                        i35 = i62;
                                        i38 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 5) {
                                                f10 = i37 + 4;
                                                h2 h2Var = (h2) n2Var3;
                                                h2Var.d(s0.b(bArr, i37));
                                                while (f10 < i36) {
                                                    int h15 = s0.h(bArr, f10, r0Var5);
                                                    if (i35 == r0Var5.f6905a) {
                                                        h2Var.d(s0.b(bArr, h15));
                                                        f10 = h15 + 4;
                                                    }
                                                }
                                            }
                                            i34 = i37;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            i51 = i34;
                                            break;
                                        } else {
                                            h2 h2Var2 = (h2) n2Var3;
                                            f10 = s0.h(bArr, i37, r0Var5);
                                            int i86 = r0Var5.f6905a + f10;
                                            while (f10 < i86) {
                                                h2Var2.d(s0.b(bArr, f10));
                                                f10 += 4;
                                            }
                                            if (f10 != i86) {
                                                throw q2.g();
                                            }
                                        }
                                        i34 = i37;
                                        i51 = f10;
                                        r0Var4 = r0Var5;
                                        i21 = i38;
                                        i48 = i36;
                                        break;
                                    case 25:
                                    case 42:
                                        r0Var5 = r0Var8;
                                        i36 = i11;
                                        i37 = i79;
                                        i35 = i62;
                                        i38 = i81;
                                        unsafe = unsafe5;
                                        if (i60 != 2) {
                                            if (i60 == 0) {
                                                t0 t0Var = (t0) n2Var3;
                                                f10 = s0.k(bArr, i37, r0Var5);
                                                break;
                                            }
                                            i34 = i37;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            i51 = i34;
                                            break;
                                        } else {
                                            t0 t0Var2 = (t0) n2Var3;
                                            f10 = s0.h(bArr, i37, r0Var5);
                                            int i87 = r0Var5.f6905a + f10;
                                            while (f10 < i87) {
                                                f10 = s0.k(bArr, f10, r0Var5);
                                                t0Var2.m(r0Var5.f6906b != 0);
                                            }
                                            if (f10 != i87) {
                                                throw q2.g();
                                            }
                                        }
                                        i34 = i37;
                                        i51 = f10;
                                        r0Var4 = r0Var5;
                                        i21 = i38;
                                        i48 = i36;
                                        break;
                                    case 26:
                                        r0Var5 = r0Var8;
                                        i36 = i11;
                                        i37 = i79;
                                        i35 = i62;
                                        i38 = i81;
                                        unsafe = unsafe5;
                                        if (i60 == 2) {
                                            if ((j14 & 536870912) == 0) {
                                                f10 = s0.h(bArr, i37, r0Var5);
                                                int i88 = r0Var5.f6905a;
                                                if (i88 < 0) {
                                                    throw q2.d();
                                                }
                                                Object obj6 = obj3;
                                                if (i88 != 0) {
                                                    String str = new String(bArr, f10, i88, o2.f6863b);
                                                    n2Var3.add(str);
                                                    f10 += i88;
                                                    if (f10 < i36) {
                                                        int h16 = s0.h(bArr, f10, r0Var5);
                                                        if (i35 == r0Var5.f6905a) {
                                                            f10 = s0.h(bArr, h16, r0Var5);
                                                            i88 = r0Var5.f6905a;
                                                            if (i88 < 0) {
                                                                throw q2.d();
                                                            }
                                                            if (i88 != 0) {
                                                                str = new String(bArr, f10, i88, o2.f6863b);
                                                                n2Var3.add(str);
                                                                f10 += i88;
                                                                if (f10 < i36) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                n2Var3.add(obj6);
                                                if (f10 < i36) {
                                                }
                                            } else {
                                                Object obj7 = obj3;
                                                f10 = s0.h(bArr, i37, r0Var5);
                                                int i89 = r0Var5.f6905a;
                                                if (i89 < 0) {
                                                    throw q2.d();
                                                }
                                                if (i89 != 0) {
                                                    int i90 = f10 + i89;
                                                    if (!e5.e(bArr, f10, i90)) {
                                                        throw q2.c();
                                                    }
                                                    String str2 = new String(bArr, f10, i89, o2.f6863b);
                                                    n2Var3.add(str2);
                                                    f10 = i90;
                                                    if (f10 < i36) {
                                                        int h17 = s0.h(bArr, f10, r0Var5);
                                                        if (i35 == r0Var5.f6905a) {
                                                            f10 = s0.h(bArr, h17, r0Var5);
                                                            int i91 = r0Var5.f6905a;
                                                            if (i91 < 0) {
                                                                throw q2.d();
                                                            }
                                                            if (i91 != 0) {
                                                                i90 = f10 + i91;
                                                                if (!e5.e(bArr, f10, i90)) {
                                                                    throw q2.c();
                                                                }
                                                                str2 = new String(bArr, f10, i91, o2.f6863b);
                                                                n2Var3.add(str2);
                                                                f10 = i90;
                                                                if (f10 < i36) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                n2Var3.add(obj7);
                                                if (f10 < i36) {
                                                }
                                            }
                                            i34 = i37;
                                            i51 = f10;
                                            r0Var4 = r0Var5;
                                            i21 = i38;
                                            i48 = i36;
                                            break;
                                        }
                                        i34 = i37;
                                        r0Var4 = r0Var5;
                                        i21 = i38;
                                        i48 = i36;
                                        i51 = i34;
                                        break;
                                    case 27:
                                        r0Var6 = r0Var8;
                                        i39 = i11;
                                        i40 = i62;
                                        i41 = i81;
                                        unsafe = unsafe5;
                                        if (i60 == 2) {
                                            p3Var = this;
                                            i35 = i40;
                                            int e11 = s0.e(p3Var.K(i41), i40, bArr, i79, i11, n2Var3, r0Var);
                                            i80 = i80;
                                            r0Var4 = r0Var6;
                                            i21 = i41;
                                            i48 = i39;
                                            i34 = i79;
                                            i51 = e11;
                                            break;
                                        }
                                        p3Var = this;
                                        i35 = i40;
                                        i48 = i39;
                                        i34 = i79;
                                        i21 = i41;
                                        r0Var4 = r0Var6;
                                        i51 = i34;
                                        break;
                                    case 28:
                                        r0Var6 = r0Var8;
                                        i39 = i11;
                                        i40 = i62;
                                        i41 = i81;
                                        unsafe = unsafe5;
                                        if (i60 == 2) {
                                            int h18 = s0.h(bArr, i79, r0Var6);
                                            int i92 = r0Var6.f6905a;
                                            if (i92 < 0) {
                                                throw q2.d();
                                            }
                                            if (i92 > bArr.length - h18) {
                                                throw q2.g();
                                            }
                                        }
                                        p3Var = this;
                                        i35 = i40;
                                        i48 = i39;
                                        i34 = i79;
                                        i21 = i41;
                                        r0Var4 = r0Var6;
                                        i51 = i34;
                                        break;
                                    case 30:
                                    case 44:
                                        if (i60 == 2) {
                                            j11 = s0.f(bArr, i79, n2Var3, r0Var8);
                                            r0Var6 = r0Var8;
                                            i39 = i11;
                                            i41 = i81;
                                            unsafe = unsafe5;
                                        } else if (i60 != 0) {
                                            unsafe = unsafe5;
                                            p3Var = this;
                                            r0Var4 = r0Var8;
                                            i34 = i79;
                                            i35 = i62;
                                            i21 = i81;
                                            i48 = i11;
                                            i51 = i34;
                                            break;
                                        } else {
                                            r0Var6 = r0Var8;
                                            i41 = i81;
                                            i39 = i11;
                                            unsafe = unsafe5;
                                            j11 = s0.j(i62, bArr, i79, i11, n2Var3, r0Var);
                                        }
                                        k2 J2 = p3Var.J(i41);
                                        o4 o4Var = p3Var.f6885k;
                                        int i93 = z3.f6984d;
                                        if (J2 == null) {
                                            i42 = j11;
                                        } else if (n2Var3 instanceof RandomAccess) {
                                            int size3 = n2Var3.size();
                                            i42 = j11;
                                            Object obj8 = null;
                                            int i94 = 0;
                                            for (int i95 = 0; i95 < size3; i95++) {
                                                int intValue = ((Integer) n2Var3.get(i95)).intValue();
                                                if (J2.a(intValue)) {
                                                    if (i95 != i94) {
                                                        n2Var3.set(i94, Integer.valueOf(intValue));
                                                    }
                                                    i94++;
                                                } else {
                                                    obj8 = z3.u(obj5, i80, intValue, obj8, o4Var);
                                                }
                                            }
                                            if (i94 != size3) {
                                                n2Var3.subList(i94, size3).clear();
                                            }
                                        } else {
                                            i42 = j11;
                                            Iterator it = n2Var3.iterator();
                                            Object obj9 = null;
                                            while (it.hasNext()) {
                                                int intValue2 = ((Integer) it.next()).intValue();
                                                if (!J2.a(intValue2)) {
                                                    obj9 = z3.u(obj5, i80, intValue2, obj9, o4Var);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        p3Var = this;
                                        i51 = i42;
                                        i35 = i62;
                                        i48 = i39;
                                        i34 = i79;
                                        i21 = i41;
                                        r0Var4 = r0Var6;
                                        break;
                                    case 33:
                                    case 47:
                                        i43 = i62;
                                        if (i60 == 2) {
                                            h2 h2Var3 = (h2) n2Var3;
                                            h10 = s0.h(bArr, i79, r0Var8);
                                            int i96 = r0Var8.f6905a + h10;
                                            while (h10 < i96) {
                                                h10 = s0.h(bArr, h10, r0Var8);
                                                h2Var3.d(j1.a(r0Var8.f6905a));
                                            }
                                            if (h10 != i96) {
                                                throw q2.g();
                                            }
                                        } else if (i60 != 0) {
                                            r0Var4 = r0Var8;
                                            i34 = i79;
                                            i35 = i43;
                                            i21 = i81;
                                            unsafe = unsafe5;
                                            i48 = i11;
                                            i51 = i34;
                                            break;
                                        } else {
                                            h2 h2Var4 = (h2) n2Var3;
                                            h10 = s0.h(bArr, i79, r0Var8);
                                            while (true) {
                                                h2Var4.d(j1.a(r0Var8.f6905a));
                                                if (h10 < i11) {
                                                    int h19 = s0.h(bArr, h10, r0Var8);
                                                    if (i43 == r0Var8.f6905a) {
                                                        h10 = s0.h(bArr, h19, r0Var8);
                                                    }
                                                }
                                            }
                                        }
                                        r0Var4 = r0Var8;
                                        i51 = h10;
                                        i34 = i79;
                                        i35 = i43;
                                        i21 = i81;
                                        unsafe = unsafe5;
                                        i48 = i11;
                                        break;
                                    case 34:
                                    case 48:
                                        if (i60 == 2) {
                                            b3 b3Var5 = (b3) n2Var3;
                                            int h20 = s0.h(bArr, i79, r0Var8);
                                            int i97 = r0Var8.f6905a + h20;
                                            while (h20 < i97) {
                                                h20 = s0.k(bArr, h20, r0Var8);
                                                b3Var5.o(j1.b(r0Var8.f6906b));
                                            }
                                            if (h20 == i97) {
                                                r0Var4 = r0Var8;
                                                i51 = h20;
                                                i48 = i11;
                                                i34 = i79;
                                                i35 = i62;
                                                i21 = i81;
                                                unsafe = unsafe5;
                                                break;
                                            } else {
                                                throw q2.g();
                                            }
                                        } else if (i60 == 0) {
                                            b3 b3Var6 = (b3) n2Var3;
                                            h10 = s0.k(bArr, i79, r0Var8);
                                            b3Var6.o(j1.b(r0Var8.f6906b));
                                            while (true) {
                                                if (h10 < i11) {
                                                    int h21 = s0.h(bArr, h10, r0Var8);
                                                    i43 = i62;
                                                    if (i43 == r0Var8.f6905a) {
                                                        h10 = s0.k(bArr, h21, r0Var8);
                                                        b3Var6.o(j1.b(r0Var8.f6906b));
                                                        i62 = i43;
                                                    }
                                                } else {
                                                    i43 = i62;
                                                }
                                            }
                                            r0Var4 = r0Var8;
                                            i51 = h10;
                                            i34 = i79;
                                            i35 = i43;
                                            i21 = i81;
                                            unsafe = unsafe5;
                                            i48 = i11;
                                            break;
                                        } else {
                                            r0Var4 = r0Var8;
                                            i48 = i11;
                                            i34 = i79;
                                            i35 = i62;
                                            i21 = i81;
                                            unsafe = unsafe5;
                                            i51 = i34;
                                            break;
                                        }
                                    default:
                                        r0Var4 = r0Var8;
                                        i48 = i11;
                                        i34 = i79;
                                        i35 = i62;
                                        i21 = i81;
                                        unsafe = unsafe5;
                                        if (i60 == 3) {
                                            int i98 = (i35 & (-8)) | 4;
                                            x3 K = p3Var.K(i21);
                                            i51 = s0.c(K, bArr, i34, i11, i98, r0Var);
                                            while (true) {
                                                n2Var3.add(r0Var4.f6907c);
                                                if (i51 >= i48) {
                                                    break;
                                                } else {
                                                    int h22 = s0.h(bArr, i51, r0Var4);
                                                    if (i35 != r0Var4.f6905a) {
                                                        break;
                                                    } else {
                                                        i51 = s0.c(K, bArr, h22, i11, i98, r0Var);
                                                    }
                                                }
                                            }
                                        }
                                        i51 = i34;
                                        break;
                                }
                                if (i51 != i34) {
                                    i49 = i12;
                                    i54 = i35;
                                    i53 = i21;
                                    i52 = i80;
                                    i55 = i18;
                                    i56 = i19;
                                    unsafe4 = unsafe;
                                    i50 = 0;
                                    obj5 = obj;
                                    r0Var7 = r0Var4;
                                } else {
                                    i13 = i12;
                                    i17 = i51;
                                    r0Var2 = r0Var4;
                                    i20 = i80;
                                    i22 = i35;
                                    obj5 = obj;
                                }
                            } else {
                                unsafe = unsafe5;
                                r0Var2 = r0Var8;
                                i32 = i79;
                                if (G != 50) {
                                    obj5 = obj;
                                    Unsafe unsafe7 = f6874p;
                                    long j15 = iArr[i53 + 2] & 1048575;
                                    switch (G) {
                                        case 51:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 1) {
                                                i51 = i46 + 8;
                                                valueOf = Double.valueOf(Double.longBitsToDouble(s0.n(bArr, i46)));
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 52:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 5) {
                                                i51 = i46 + 4;
                                                valueOf = Float.valueOf(Float.intBitsToFloat(s0.b(bArr, i46)));
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 53:
                                        case 54:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 0) {
                                                i51 = s0.k(bArr, i46, r0Var2);
                                                j12 = r0Var2.f6906b;
                                                valueOf = Long.valueOf(j12);
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 55:
                                        case 62:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 0) {
                                                i51 = s0.h(bArr, i46, r0Var2);
                                                i47 = r0Var2.f6905a;
                                                valueOf = Integer.valueOf(i47);
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 56:
                                        case 65:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 1) {
                                                i51 = i46 + 8;
                                                j12 = s0.n(bArr, i46);
                                                valueOf = Long.valueOf(j12);
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 57:
                                        case 64:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 5) {
                                                i51 = i46 + 4;
                                                i47 = s0.b(bArr, i46);
                                                valueOf = Integer.valueOf(i47);
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 58:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            if (i60 == 0) {
                                                i51 = s0.k(bArr, i46, r0Var2);
                                                valueOf = Boolean.valueOf(r0Var2.f6906b != 0);
                                                unsafe7.putObject(obj5, j13, valueOf);
                                                unsafe7.putInt(obj5, j15, i20);
                                                break;
                                            }
                                            i51 = i46;
                                            break;
                                        case 59:
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            int i99 = i53;
                                            if (i60 == 2) {
                                                int h23 = s0.h(bArr, i46, r0Var2);
                                                int i100 = r0Var2.f6905a;
                                                if (i100 == 0) {
                                                    unsafe7.putObject(obj5, j13, "");
                                                    i45 = i99;
                                                } else {
                                                    i45 = i99;
                                                    int i101 = h23 + i100;
                                                    if ((i61 & 536870912) != 0 && !e5.e(bArr, h23, i101)) {
                                                        throw q2.c();
                                                    }
                                                    unsafe7.putObject(obj5, j13, new String(bArr, h23, i100, o2.f6863b));
                                                    h23 = i101;
                                                }
                                                unsafe7.putInt(obj5, j15, i20);
                                                i51 = h23;
                                                break;
                                            } else {
                                                i45 = i99;
                                                i51 = i46;
                                                break;
                                            }
                                        case 60:
                                            i20 = i80;
                                            i46 = i32;
                                            if (i60 == 2) {
                                                Object N = p3Var.N(obj5, i20, i53);
                                                i22 = i62;
                                                int i102 = i53;
                                                i51 = s0.m(N, p3Var.K(i53), bArr, i46, i11, r0Var);
                                                p3Var.p(obj5, i20, i102, N);
                                                i45 = i102;
                                                r0Var2 = r0Var2;
                                                break;
                                            }
                                            i22 = i62;
                                            i45 = i53;
                                            i51 = i46;
                                            break;
                                        case 61:
                                            i20 = i80;
                                            i46 = i32;
                                            if (i60 == 2) {
                                                a10 = s0.a(bArr, i46, r0Var2);
                                                obj4 = r0Var2.f6907c;
                                                unsafe7.putObject(obj5, j13, obj4);
                                                unsafe7.putInt(obj5, j15, i20);
                                                i22 = i62;
                                                i51 = a10;
                                                i45 = i53;
                                                break;
                                            }
                                            i22 = i62;
                                            i45 = i53;
                                            i51 = i46;
                                            break;
                                        case 63:
                                            i20 = i80;
                                            i46 = i32;
                                            if (i60 == 0) {
                                                a10 = s0.h(bArr, i46, r0Var2);
                                                int i103 = r0Var2.f6905a;
                                                k2 J3 = p3Var.J(i53);
                                                if (J3 == null || J3.a(i103)) {
                                                    obj4 = Integer.valueOf(i103);
                                                    unsafe7.putObject(obj5, j13, obj4);
                                                    unsafe7.putInt(obj5, j15, i20);
                                                    i22 = i62;
                                                    i51 = a10;
                                                    i45 = i53;
                                                    break;
                                                } else {
                                                    z(obj).j(i62, Long.valueOf(i103));
                                                    i22 = i62;
                                                    i51 = a10;
                                                    i45 = i53;
                                                }
                                            }
                                            i22 = i62;
                                            i45 = i53;
                                            i51 = i46;
                                            break;
                                        case 66:
                                            i20 = i80;
                                            i46 = i32;
                                            if (i60 == 0) {
                                                a10 = s0.h(bArr, i46, r0Var2);
                                                obj4 = Integer.valueOf(j1.a(r0Var2.f6905a));
                                                unsafe7.putObject(obj5, j13, obj4);
                                                unsafe7.putInt(obj5, j15, i20);
                                                i22 = i62;
                                                i51 = a10;
                                                i45 = i53;
                                                break;
                                            }
                                            i22 = i62;
                                            i45 = i53;
                                            i51 = i46;
                                            break;
                                        case 67:
                                            i20 = i80;
                                            i46 = i32;
                                            if (i60 == 0) {
                                                a10 = s0.k(bArr, i46, r0Var2);
                                                obj4 = Long.valueOf(j1.b(r0Var2.f6906b));
                                                unsafe7.putObject(obj5, j13, obj4);
                                                unsafe7.putInt(obj5, j15, i20);
                                                i22 = i62;
                                                i51 = a10;
                                                i45 = i53;
                                                break;
                                            }
                                            i22 = i62;
                                            i45 = i53;
                                            i51 = i46;
                                            break;
                                        case 68:
                                            if (i60 == 3) {
                                                Object N2 = p3Var.N(obj5, i80, i53);
                                                i46 = i32;
                                                int l11 = s0.l(N2, p3Var.K(i53), bArr, i46, i11, (i62 & (-8)) | 4, r0Var);
                                                p3Var.p(obj5, i80, i53, N2);
                                                i22 = i62;
                                                i45 = i53;
                                                i20 = i80;
                                                i51 = l11;
                                                break;
                                            }
                                        default:
                                            i45 = i53;
                                            i20 = i80;
                                            i46 = i32;
                                            i22 = i62;
                                            i51 = i46;
                                            break;
                                    }
                                    if (i51 != i46) {
                                        i48 = i11;
                                        i49 = i12;
                                        i52 = i20;
                                        i54 = i22;
                                        i56 = i19;
                                        i53 = i45;
                                        unsafe4 = unsafe;
                                        i50 = 0;
                                        r0Var7 = r0Var2;
                                        i55 = i18;
                                    } else {
                                        i13 = i12;
                                        i17 = i51;
                                        i21 = i45;
                                    }
                                } else if (i60 == 2) {
                                    Unsafe unsafe8 = f6874p;
                                    Object L = p3Var.L(i53);
                                    Object object = unsafe8.getObject(obj, j13);
                                    if (!((g3) object).h()) {
                                        g3 d10 = g3.c().d();
                                        h3.a(d10, object);
                                        unsafe8.putObject(obj, j13, d10);
                                    }
                                    f3 f3Var = (f3) L;
                                    throw null;
                                } else {
                                    i33 = i62;
                                    obj5 = obj;
                                }
                            }
                            i21 = i53;
                            i17 = i32;
                            i20 = i80;
                            i13 = i12;
                            i22 = i33;
                        }
                    }
                    if (i22 == i13 || i13 == 0) {
                        if (p3Var.f6880f || (s1Var = r0Var2.f6908d) == s1.f6918c) {
                            i51 = s0.g(i22, bArr, i17, i11, z(obj), r0Var);
                        } else if (s1Var.b(p3Var.f6879e, i20) != null) {
                            e2 e2Var = (e2) obj5;
                            throw null;
                        } else {
                            i51 = s0.g(i22, bArr, i17, i11, z(obj), r0Var);
                        }
                        i48 = i11;
                        i49 = i13;
                        i52 = i20;
                        i53 = i21;
                        i54 = i22;
                        i55 = i18;
                        i56 = i19;
                        unsafe4 = unsafe;
                        i50 = 0;
                        r0Var7 = r0Var;
                    } else {
                        i51 = i17;
                        i54 = i22;
                        i55 = i18;
                        i56 = i19;
                    }
                } else {
                    F = p3Var.F(i59, i50);
                }
                i53 = F;
                i16 = -1;
                if (i53 != i16) {
                }
                if (i22 == i13) {
                }
                if (p3Var.f6880f) {
                }
                i51 = s0.g(i22, bArr, i17, i11, z(obj), r0Var);
                i48 = i11;
                i49 = i13;
                i52 = i20;
                i53 = i21;
                i54 = i22;
                i55 = i18;
                i56 = i19;
                unsafe4 = unsafe;
                i50 = 0;
                r0Var7 = r0Var;
            } else {
                unsafe = unsafe4;
                i13 = i49;
            }
        }
    }
}
