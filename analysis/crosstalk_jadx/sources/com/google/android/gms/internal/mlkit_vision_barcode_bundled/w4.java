package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
public final class w4<T> implements n5<T> {

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f6720p = new int[0];

    /* renamed from: q  reason: collision with root package name */
    private static final Unsafe f6721q = p6.l();

    /* renamed from: a  reason: collision with root package name */
    private final int[] f6722a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f6723b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6724c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6725d;

    /* renamed from: e  reason: collision with root package name */
    private final t4 f6726e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f6727f;

    /* renamed from: g  reason: collision with root package name */
    private final int[] f6728g;

    /* renamed from: h  reason: collision with root package name */
    private final int f6729h;

    /* renamed from: i  reason: collision with root package name */
    private final int f6730i;

    /* renamed from: j  reason: collision with root package name */
    private final h4 f6731j;

    /* renamed from: k  reason: collision with root package name */
    private final e6 f6732k;

    /* renamed from: l  reason: collision with root package name */
    private final t2 f6733l;

    /* renamed from: m  reason: collision with root package name */
    private final int f6734m;

    /* renamed from: n  reason: collision with root package name */
    private final z4 f6735n;

    /* renamed from: o  reason: collision with root package name */
    private final o4 f6736o;

    private w4(int[] iArr, Object[] objArr, int i10, int i11, t4 t4Var, int i12, boolean z9, int[] iArr2, int i13, int i14, z4 z4Var, h4 h4Var, e6 e6Var, t2 t2Var, o4 o4Var) {
        this.f6722a = iArr;
        this.f6723b = objArr;
        this.f6724c = i10;
        this.f6725d = i11;
        this.f6734m = i12;
        boolean z10 = false;
        if (t2Var != null && t2Var.g(t4Var)) {
            z10 = true;
        }
        this.f6727f = z10;
        this.f6728g = iArr2;
        this.f6729h = i13;
        this.f6730i = i14;
        this.f6735n = z4Var;
        this.f6731j = h4Var;
        this.f6732k = e6Var;
        this.f6733l = t2Var;
        this.f6726e = t4Var;
        this.f6736o = o4Var;
    }

    private static boolean A(Object obj, int i10, n5 n5Var) {
        return n5Var.c(p6.k(obj, i10 & 1048575));
    }

    private static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof h3) {
            return ((h3) obj).E();
        }
        return true;
    }

    private final boolean C(Object obj, int i10, int i11) {
        return p6.h(obj, (long) (R(i11) & 1048575)) == i10;
    }

    private static boolean D(Object obj, long j10) {
        return ((Boolean) p6.k(obj, j10)).booleanValue();
    }

    private static final void E(int i10, Object obj, x6 x6Var) {
        if (obj instanceof String) {
            x6Var.v(i10, (String) obj);
        } else {
            x6Var.w(i10, (f2) obj);
        }
    }

    static f6 G(Object obj) {
        h3 h3Var = (h3) obj;
        f6 f6Var = h3Var.zzc;
        if (f6Var == f6.c()) {
            f6 f10 = f6.f();
            h3Var.zzc = f10;
            return f10;
        }
        return f6Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w4 H(Class cls, q4 q4Var, z4 z4Var, h4 h4Var, e6 e6Var, t2 t2Var, o4 o4Var) {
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
        int i28;
        int i29;
        String str;
        int i30;
        int i31;
        int i32;
        int i33;
        Field o10;
        char charAt11;
        int i34;
        int i35;
        Object obj;
        Field o11;
        Object obj2;
        Field o12;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        int i39;
        char charAt15;
        if (!(q4Var instanceof e5)) {
            b6 b6Var = (b6) q4Var;
            throw null;
        }
        e5 e5Var = (e5) q4Var;
        String b10 = e5Var.b();
        int length = b10.length();
        char c10 = 55296;
        if (b10.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (b10.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int charAt16 = b10.charAt(i10);
        if (charAt16 >= 55296) {
            int i42 = charAt16 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                charAt15 = b10.charAt(i41);
                if (charAt15 < 55296) {
                    break;
                }
                i42 |= (charAt15 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            charAt16 = i42 | (charAt15 << i43);
            i41 = i39;
        }
        if (charAt16 == 0) {
            iArr = f6720p;
            i14 = 0;
            charAt = 0;
            charAt2 = 0;
            i12 = 0;
            i15 = 0;
            i11 = 0;
            i13 = 0;
        } else {
            int i44 = i41 + 1;
            int charAt17 = b10.charAt(i41);
            if (charAt17 >= 55296) {
                int i45 = charAt17 & 8191;
                int i46 = 13;
                while (true) {
                    i23 = i44 + 1;
                    charAt10 = b10.charAt(i44);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i45 |= (charAt10 & 8191) << i46;
                    i46 += 13;
                    i44 = i23;
                }
                charAt17 = i45 | (charAt10 << i46);
                i44 = i23;
            }
            int i47 = i44 + 1;
            int charAt18 = b10.charAt(i44);
            if (charAt18 >= 55296) {
                int i48 = charAt18 & 8191;
                int i49 = 13;
                while (true) {
                    i22 = i47 + 1;
                    charAt9 = b10.charAt(i47);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i48 |= (charAt9 & 8191) << i49;
                    i49 += 13;
                    i47 = i22;
                }
                charAt18 = i48 | (charAt9 << i49);
                i47 = i22;
            }
            int i50 = i47 + 1;
            int charAt19 = b10.charAt(i47);
            if (charAt19 >= 55296) {
                int i51 = charAt19 & 8191;
                int i52 = 13;
                while (true) {
                    i21 = i50 + 1;
                    charAt8 = b10.charAt(i50);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i51 |= (charAt8 & 8191) << i52;
                    i52 += 13;
                    i50 = i21;
                }
                charAt19 = i51 | (charAt8 << i52);
                i50 = i21;
            }
            int i53 = i50 + 1;
            int charAt20 = b10.charAt(i50);
            if (charAt20 >= 55296) {
                int i54 = charAt20 & 8191;
                int i55 = 13;
                while (true) {
                    i20 = i53 + 1;
                    charAt7 = b10.charAt(i53);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i54 |= (charAt7 & 8191) << i55;
                    i55 += 13;
                    i53 = i20;
                }
                charAt20 = i54 | (charAt7 << i55);
                i53 = i20;
            }
            int i56 = i53 + 1;
            charAt = b10.charAt(i53);
            if (charAt >= 55296) {
                int i57 = charAt & 8191;
                int i58 = 13;
                while (true) {
                    i19 = i56 + 1;
                    charAt6 = b10.charAt(i56);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i57 |= (charAt6 & 8191) << i58;
                    i58 += 13;
                    i56 = i19;
                }
                charAt = i57 | (charAt6 << i58);
                i56 = i19;
            }
            int i59 = i56 + 1;
            charAt2 = b10.charAt(i56);
            if (charAt2 >= 55296) {
                int i60 = charAt2 & 8191;
                int i61 = 13;
                while (true) {
                    i18 = i59 + 1;
                    charAt5 = b10.charAt(i59);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i60 |= (charAt5 & 8191) << i61;
                    i61 += 13;
                    i59 = i18;
                }
                charAt2 = i60 | (charAt5 << i61);
                i59 = i18;
            }
            int i62 = i59 + 1;
            int charAt21 = b10.charAt(i59);
            if (charAt21 >= 55296) {
                int i63 = charAt21 & 8191;
                int i64 = 13;
                while (true) {
                    i17 = i62 + 1;
                    charAt4 = b10.charAt(i62);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i63 |= (charAt4 & 8191) << i64;
                    i64 += 13;
                    i62 = i17;
                }
                charAt21 = i63 | (charAt4 << i64);
                i62 = i17;
            }
            int i65 = i62 + 1;
            int charAt22 = b10.charAt(i62);
            if (charAt22 >= 55296) {
                int i66 = charAt22 & 8191;
                int i67 = 13;
                while (true) {
                    i16 = i65 + 1;
                    charAt3 = b10.charAt(i65);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i66 |= (charAt3 & 8191) << i67;
                    i67 += 13;
                    i65 = i16;
                }
                charAt22 = i66 | (charAt3 << i67);
                i65 = i16;
            }
            i11 = charAt17 + charAt17 + charAt18;
            iArr = new int[charAt22 + charAt2 + charAt21];
            i12 = charAt19;
            i13 = charAt22;
            i14 = charAt17;
            i15 = charAt20;
            i41 = i65;
        }
        Unsafe unsafe = f6721q;
        Object[] c11 = e5Var.c();
        Class<?> cls2 = e5Var.zza().getClass();
        int i68 = i13 + charAt2;
        int i69 = charAt + charAt;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr = new Object[i69];
        int i70 = i13;
        int i71 = i68;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int charAt23 = b10.charAt(i41);
            if (charAt23 >= c10) {
                int i75 = charAt23 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    charAt14 = b10.charAt(i76);
                    if (charAt14 < c10) {
                        break;
                    }
                    i75 |= (charAt14 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                charAt23 = i75 | (charAt14 << i77);
                i24 = i38;
            } else {
                i24 = i74;
            }
            int i78 = i24 + 1;
            int charAt24 = b10.charAt(i24);
            if (charAt24 >= c10) {
                int i79 = charAt24 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    charAt13 = b10.charAt(i80);
                    if (charAt13 < c10) {
                        break;
                    }
                    i79 |= (charAt13 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                charAt24 = i79 | (charAt13 << i81);
                i25 = i37;
            } else {
                i25 = i78;
            }
            if ((charAt24 & RecognitionOptions.UPC_E) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int i82 = charAt24 & 255;
            if (i82 >= 51) {
                int i83 = i25 + 1;
                int charAt25 = b10.charAt(i25);
                i26 = length;
                char c12 = 55296;
                if (charAt25 >= 55296) {
                    int i84 = charAt25 & 8191;
                    int i85 = 13;
                    while (true) {
                        i36 = i83 + 1;
                        charAt12 = b10.charAt(i83);
                        if (charAt12 < c12) {
                            break;
                        }
                        i84 |= (charAt12 & 8191) << i85;
                        i85 += 13;
                        i83 = i36;
                        c12 = 55296;
                    }
                    charAt25 = i84 | (charAt12 << i85);
                    i83 = i36;
                }
                int i86 = i82 - 51;
                int i87 = i83;
                if (i86 == 9 || i86 == 17) {
                    int i88 = i73 / 3;
                    i35 = i11 + 1;
                    objArr[i88 + i88 + 1] = c11[i11];
                } else {
                    if (i86 == 12 && (e5Var.a() == 1 || (charAt24 & RecognitionOptions.PDF417) != 0)) {
                        int i89 = i73 / 3;
                        i35 = i11 + 1;
                        objArr[i89 + i89 + 1] = c11[i11];
                    }
                    int i90 = charAt25 + charAt25;
                    obj = c11[i90];
                    if (obj instanceof Field) {
                        o11 = o(cls2, (String) obj);
                        c11[i90] = o11;
                    } else {
                        o11 = (Field) obj;
                    }
                    int i91 = i12;
                    i27 = i15;
                    i33 = (int) unsafe.objectFieldOffset(o11);
                    int i92 = i90 + 1;
                    obj2 = c11[i92];
                    if (obj2 instanceof Field) {
                        o12 = o(cls2, (String) obj2);
                        c11[i92] = o12;
                    } else {
                        o12 = (Field) obj2;
                    }
                    i28 = i91;
                    i29 = (int) unsafe.objectFieldOffset(o12);
                    i31 = i87;
                    i32 = 0;
                    str = b10;
                }
                i11 = i35;
                int i902 = charAt25 + charAt25;
                obj = c11[i902];
                if (obj instanceof Field) {
                }
                int i912 = i12;
                i27 = i15;
                i33 = (int) unsafe.objectFieldOffset(o11);
                int i922 = i902 + 1;
                obj2 = c11[i922];
                if (obj2 instanceof Field) {
                }
                i28 = i912;
                i29 = (int) unsafe.objectFieldOffset(o12);
                i31 = i87;
                i32 = 0;
                str = b10;
            } else {
                i26 = length;
                int i93 = i12;
                i27 = i15;
                int i94 = i11 + 1;
                Field o13 = o(cls2, (String) c11[i11]);
                if (i82 == 9 || i82 == 17) {
                    i28 = i93;
                    int i95 = i73 / 3;
                    objArr[i95 + i95 + 1] = o13.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i28 = i93;
                        int i96 = i73 / 3;
                        i34 = i94 + 1;
                        objArr[i96 + i96 + 1] = c11[i94];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i28 = i93;
                        if (e5Var.a() == 1 || (charAt24 & RecognitionOptions.PDF417) != 0) {
                            int i97 = i73 / 3;
                            i34 = i94 + 1;
                            objArr[i97 + i97 + 1] = c11[i94];
                        }
                    } else {
                        if (i82 == 50) {
                            int i98 = i70 + 1;
                            iArr[i70] = i73;
                            int i99 = i73 / 3;
                            int i100 = i94 + 1;
                            int i101 = i99 + i99;
                            objArr[i101] = c11[i94];
                            if ((charAt24 & RecognitionOptions.PDF417) != 0) {
                                i94 = i100 + 1;
                                objArr[i101 + 1] = c11[i100];
                                i28 = i93;
                                i70 = i98;
                            } else {
                                i70 = i98;
                                i94 = i100;
                            }
                        }
                        i28 = i93;
                    }
                    i94 = i34;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(o13);
                i29 = 1048575;
                if ((charAt24 & RecognitionOptions.AZTEC) == 0 || i82 > 17) {
                    str = b10;
                    i30 = i94;
                    i31 = i25;
                    i32 = 0;
                } else {
                    int i102 = i25 + 1;
                    int charAt26 = b10.charAt(i25);
                    if (charAt26 >= 55296) {
                        int i103 = charAt26 & 8191;
                        int i104 = 13;
                        while (true) {
                            i31 = i102 + 1;
                            charAt11 = b10.charAt(i102);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i103 |= (charAt11 & 8191) << i104;
                            i104 += 13;
                            i102 = i31;
                        }
                        charAt26 = i103 | (charAt11 << i104);
                    } else {
                        i31 = i102;
                    }
                    int i105 = i14 + i14 + (charAt26 / 32);
                    Object obj3 = c11[i105];
                    str = b10;
                    if (obj3 instanceof Field) {
                        o10 = (Field) obj3;
                    } else {
                        o10 = o(cls2, (String) obj3);
                        c11[i105] = o10;
                    }
                    i30 = i94;
                    i32 = charAt26 % 32;
                    i29 = (int) unsafe.objectFieldOffset(o10);
                }
                if (i82 >= 18 && i82 <= 49) {
                    iArr[i71] = objectFieldOffset;
                    i71++;
                }
                i11 = i30;
                i33 = objectFieldOffset;
            }
            int i106 = i73 + 1;
            iArr2[i73] = charAt23;
            int i107 = i106 + 1;
            iArr2[i106] = i33 | ((charAt24 & RecognitionOptions.QR_CODE) != 0 ? 268435456 : 0) | ((charAt24 & RecognitionOptions.UPC_A) != 0 ? 536870912 : 0) | (i82 << 20);
            i73 = i107 + 1;
            iArr2[i107] = (i32 << 20) | i29;
            i41 = i31;
            length = i26;
            i12 = i28;
            b10 = str;
            i15 = i27;
            c10 = 55296;
        }
        return new w4(iArr2, objArr, i12, i15, e5Var.zza(), e5Var.a(), false, iArr, i13, i68, z4Var, h4Var, e6Var, t2Var, o4Var);
    }

    private static double I(Object obj, long j10) {
        return ((Double) p6.k(obj, j10)).doubleValue();
    }

    private static float J(Object obj, long j10) {
        return ((Float) p6.k(obj, j10)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x020c, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0219, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0226, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0233, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0240, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x024d, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024f, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.A(r11 << 3) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.A(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0093, code lost:
        if (C(r17, r11, r5) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
        if (C(r17, r11, r5) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
        if (C(r17, r11, r5) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0118, code lost:
        if (C(r17, r11, r5) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011f, code lost:
        if (C(r17, r11, r5) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0126, code lost:
        if (C(r17, r11, r5) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0128, code lost:
        r4 = r11 << 3;
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.w(L(r17, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013c, code lost:
        if (C(r17, r11, r5) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0143, code lost:
        if (C(r17, r11, r5) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0145, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.B(V(r17, r3));
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.A(r11 << 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0159, code lost:
        if (C(r17, r11, r5) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015b, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.A(r11 << 3) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0169, code lost:
        if (C(r17, r11, r5) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
        r3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.A(r11 << 3) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019c, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01aa, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b8, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c6, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d4, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e2, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f2, code lost:
        if (r3 > 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ff, code lost:
        if (r3 > 0) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int K(Object obj) {
        int i10;
        int B;
        int A;
        int A2;
        Object object;
        int i11;
        int Q;
        int E;
        int A3;
        Object object2;
        int i12;
        Unsafe unsafe = f6721q;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        int i17 = 0;
        while (i14 < this.f6722a.length) {
            int U = U(i14);
            int[] iArr = this.f6722a;
            int i18 = iArr[i14];
            int T = T(U);
            if (T <= 17) {
                int i19 = iArr[i14 + 2];
                int i20 = i19 & i13;
                int i21 = i19 >>> 20;
                if (i20 != i16) {
                    i17 = unsafe.getInt(obj, i20);
                    i16 = i20;
                }
                i10 = 1 << i21;
            } else {
                i10 = 0;
            }
            long j10 = U & i13;
            switch (T) {
                case 0:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 8;
                    i15 += A2;
                    break;
                case 1:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 4;
                    i15 += A2;
                    break;
                case 2:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    B = n2.B(unsafe.getLong(obj, j10));
                    A = n2.A(i18 << 3);
                    i15 += A + B;
                    break;
                case 3:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    B = n2.B(unsafe.getLong(obj, j10));
                    A = n2.A(i18 << 3);
                    i15 += A + B;
                    break;
                case 4:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    i11 = i18 << 3;
                    B = n2.w(unsafe.getInt(obj, j10));
                    A = n2.A(i11);
                    i15 += A + B;
                    break;
                case 5:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 8;
                    i15 += A2;
                    break;
                case 6:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 4;
                    i15 += A2;
                    break;
                case 7:
                    if ((i17 & i10) != 0) {
                        A2 = n2.A(i18 << 3) + 1;
                        i15 += A2;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i17 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        if (!(object instanceof f2)) {
                            i11 = i18 << 3;
                            B = n2.z((String) object);
                            A = n2.A(i11);
                            i15 += A + B;
                            break;
                        }
                        int i22 = n2.f6602d;
                        int s9 = ((f2) object).s();
                        A2 = n2.A(i18 << 3) + n2.A(s9) + s9;
                        i15 += A2;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if ((i17 & i10) != 0) {
                        A2 = p5.K(i18, unsafe.getObject(obj, j10), k(i14));
                        i15 += A2;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i17 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        int i222 = n2.f6602d;
                        int s92 = ((f2) object).s();
                        A2 = n2.A(i18 << 3) + n2.A(s92) + s92;
                        i15 += A2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i17 & i10) != 0) {
                        i11 = i18 << 3;
                        B = n2.A(unsafe.getInt(obj, j10));
                        A = n2.A(i11);
                        i15 += A + B;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    i11 = i18 << 3;
                    B = n2.w(unsafe.getInt(obj, j10));
                    A = n2.A(i11);
                    i15 += A + B;
                    break;
                case 13:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 4;
                    i15 += A2;
                    break;
                case 14:
                    if ((i17 & i10) == 0) {
                        break;
                    }
                    A2 = n2.A(i18 << 3) + 8;
                    i15 += A2;
                    break;
                case 15:
                    if ((i17 & i10) != 0) {
                        int i23 = unsafe.getInt(obj, j10);
                        A = n2.A(i18 << 3);
                        B = n2.A((i23 >> 31) ^ (i23 + i23));
                        i15 += A + B;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i10 & i17) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        i15 += n2.A(i18 << 3) + n2.B((j11 >> 63) ^ (j11 + j11));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i17 & i10) != 0) {
                        A2 = n2.v(i18, (t4) unsafe.getObject(obj, j10), k(i14));
                        i15 += A2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                case 23:
                    A2 = p5.D(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 19:
                case 24:
                    A2 = p5.B(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 20:
                    A2 = p5.I(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 21:
                    A2 = p5.T(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 22:
                    A2 = p5.G(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 25:
                    A2 = p5.x(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += A2;
                    break;
                case 26:
                    Q = p5.Q(i18, (List) unsafe.getObject(obj, j10));
                    i15 += Q;
                    break;
                case 27:
                    Q = p5.L(i18, (List) unsafe.getObject(obj, j10), k(i14));
                    i15 += Q;
                    break;
                case 28:
                    Q = p5.y(i18, (List) unsafe.getObject(obj, j10));
                    i15 += Q;
                    break;
                case 29:
                    Q = p5.R(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 30:
                    Q = p5.z(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 31:
                    Q = p5.B(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 32:
                    Q = p5.D(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 33:
                    Q = p5.M(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 34:
                    Q = p5.O(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += Q;
                    break;
                case 35:
                    E = p5.E((List) unsafe.getObject(obj, j10));
                    break;
                case 36:
                    E = p5.C((List) unsafe.getObject(obj, j10));
                    break;
                case 37:
                    E = p5.J((List) unsafe.getObject(obj, j10));
                    break;
                case 38:
                    E = p5.U((List) unsafe.getObject(obj, j10));
                    break;
                case 39:
                    E = p5.H((List) unsafe.getObject(obj, j10));
                    break;
                case 40:
                    E = p5.E((List) unsafe.getObject(obj, j10));
                    break;
                case 41:
                    E = p5.C((List) unsafe.getObject(obj, j10));
                    break;
                case 42:
                    int i24 = p5.f6620d;
                    E = ((List) unsafe.getObject(obj, j10)).size();
                    break;
                case 43:
                    E = p5.S((List) unsafe.getObject(obj, j10));
                    break;
                case 44:
                    E = p5.A((List) unsafe.getObject(obj, j10));
                    break;
                case 45:
                    E = p5.C((List) unsafe.getObject(obj, j10));
                    break;
                case 46:
                    E = p5.E((List) unsafe.getObject(obj, j10));
                    break;
                case 47:
                    E = p5.N((List) unsafe.getObject(obj, j10));
                    break;
                case 48:
                    E = p5.P((List) unsafe.getObject(obj, j10));
                    break;
                case 49:
                    Q = p5.F(i18, (List) unsafe.getObject(obj, j10), k(i14));
                    i15 += Q;
                    break;
                case 50:
                    o4.a(i18, unsafe.getObject(obj, j10), l(i14));
                    break;
                case 58:
                    if (C(obj, i18, i14)) {
                        Q = n2.A(i18 << 3) + 1;
                        i15 += Q;
                    }
                    break;
                case 59:
                    if (C(obj, i18, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        if (!(object2 instanceof f2)) {
                            i12 = i18 << 3;
                            E = n2.z((String) object2);
                            A3 = n2.A(i12);
                            i15 += A3 + E;
                        }
                        int i25 = n2.f6602d;
                        int s10 = ((f2) object2).s();
                        Q = n2.A(i18 << 3) + n2.A(s10) + s10;
                        i15 += Q;
                    }
                    break;
                case 60:
                    if (C(obj, i18, i14)) {
                        Q = p5.K(i18, unsafe.getObject(obj, j10), k(i14));
                        i15 += Q;
                    }
                    break;
                case 61:
                    if (C(obj, i18, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        int i252 = n2.f6602d;
                        int s102 = ((f2) object2).s();
                        Q = n2.A(i18 << 3) + n2.A(s102) + s102;
                        i15 += Q;
                    }
                    break;
                case 62:
                    if (C(obj, i18, i14)) {
                        i12 = i18 << 3;
                        E = n2.A(L(obj, j10));
                        A3 = n2.A(i12);
                        i15 += A3 + E;
                    }
                    break;
                case 66:
                    if (C(obj, i18, i14)) {
                        int L = L(obj, j10);
                        A3 = n2.A(i18 << 3);
                        E = n2.A((L >> 31) ^ (L + L));
                        i15 += A3 + E;
                    }
                    break;
                case 67:
                    if (C(obj, i18, i14)) {
                        long V = V(obj, j10);
                        i15 += n2.A(i18 << 3) + n2.B((V >> 63) ^ (V + V));
                    }
                    break;
                case 68:
                    if (C(obj, i18, i14)) {
                        Q = n2.v(i18, (t4) unsafe.getObject(obj, j10), k(i14));
                        i15 += Q;
                    }
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        int i26 = 0;
        e6 e6Var = this.f6732k;
        int a10 = i15 + e6Var.a(e6Var.d(obj));
        if (this.f6727f) {
            x2 b10 = this.f6733l.b(obj);
            for (int i27 = 0; i27 < b10.f6745a.b(); i27++) {
                Map.Entry g10 = b10.f6745a.g(i27);
                i26 += x2.a((w2) g10.getKey(), g10.getValue());
            }
            for (Map.Entry entry : b10.f6745a.c()) {
                i26 += x2.a((w2) entry.getKey(), entry.getValue());
            }
            return a10 + i26;
        }
        return a10;
    }

    private static int L(Object obj, long j10) {
        return ((Integer) p6.k(obj, j10)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, r1 r1Var) {
        Unsafe unsafe = f6721q;
        Object l10 = l(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((n4) object).h()) {
            n4 d10 = n4.c().d();
            o4.b(d10, object);
            unsafe.putObject(obj, j10, d10);
        }
        m4 m4Var = (m4) l10;
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, r1 r1Var) {
        Unsafe unsafe = f6721q;
        long j11 = this.f6722a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(s1.q(bArr, i10))));
                    int i18 = i10 + 8;
                    unsafe.putInt(obj, j11, i13);
                    return i18;
                }
                break;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(s1.b(bArr, i10))));
                    int i19 = i10 + 4;
                    unsafe.putInt(obj, j11, i13);
                    return i19;
                }
                break;
            case 53:
            case 54:
                if (i14 == 0) {
                    int m10 = s1.m(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, Long.valueOf(r1Var.f6653b));
                    unsafe.putInt(obj, j11, i13);
                    return m10;
                }
                break;
            case 55:
            case 62:
                if (i14 == 0) {
                    int j12 = s1.j(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, Integer.valueOf(r1Var.f6652a));
                    unsafe.putInt(obj, j11, i13);
                    return j12;
                }
                break;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(obj, j10, Long.valueOf(s1.q(bArr, i10)));
                    int i20 = i10 + 8;
                    unsafe.putInt(obj, j11, i13);
                    return i20;
                }
                break;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(obj, j10, Integer.valueOf(s1.b(bArr, i10)));
                    int i21 = i10 + 4;
                    unsafe.putInt(obj, j11, i13);
                    return i21;
                }
                break;
            case 58:
                if (i14 == 0) {
                    int m11 = s1.m(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, Boolean.valueOf(r1Var.f6653b != 0));
                    unsafe.putInt(obj, j11, i13);
                    return m11;
                }
                break;
            case 59:
                if (i14 == 2) {
                    int j13 = s1.j(bArr, i10, r1Var);
                    int i22 = r1Var.f6652a;
                    if (i22 == 0) {
                        unsafe.putObject(obj, j10, "");
                    } else if ((i15 & 536870912) != 0 && !u6.h(bArr, j13, j13 + i22)) {
                        throw s3.c();
                    } else {
                        unsafe.putObject(obj, j10, new String(bArr, j13, i22, q3.f6639b));
                        j13 += i22;
                    }
                    unsafe.putInt(obj, j11, i13);
                    return j13;
                }
                break;
            case 60:
                if (i14 == 2) {
                    Object n10 = n(obj, i13, i17);
                    int o10 = s1.o(n10, k(i17), bArr, i10, i11, r1Var);
                    v(obj, i13, i17, n10);
                    return o10;
                }
                break;
            case 61:
                if (i14 == 2) {
                    int a10 = s1.a(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, r1Var.f6654c);
                    unsafe.putInt(obj, j11, i13);
                    return a10;
                }
                break;
            case 63:
                if (i14 == 0) {
                    int j14 = s1.j(bArr, i10, r1Var);
                    int i23 = r1Var.f6652a;
                    l3 j15 = j(i17);
                    if (j15 == null || j15.a(i23)) {
                        unsafe.putObject(obj, j10, Integer.valueOf(i23));
                        unsafe.putInt(obj, j11, i13);
                    } else {
                        G(obj).j(i12, Long.valueOf(i23));
                    }
                    return j14;
                }
                break;
            case 66:
                if (i14 == 0) {
                    int j16 = s1.j(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, Integer.valueOf(j2.a(r1Var.f6652a)));
                    unsafe.putInt(obj, j11, i13);
                    return j16;
                }
                break;
            case 67:
                if (i14 == 0) {
                    int m12 = s1.m(bArr, i10, r1Var);
                    unsafe.putObject(obj, j10, Long.valueOf(j2.b(r1Var.f6653b)));
                    unsafe.putInt(obj, j11, i13);
                    return m12;
                }
                break;
            case 68:
                if (i14 == 3) {
                    Object n11 = n(obj, i13, i17);
                    int n12 = s1.n(n11, k(i17), bArr, i10, i11, (i12 & (-8)) | 4, r1Var);
                    v(obj, i13, i17, n11);
                    return n12;
                }
                break;
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x029c, code lost:
        if (r30.f6653b != 0) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x029e, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02a0, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02a1, code lost:
        r13.m(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02a4, code lost:
        if (r1 >= r20) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02a6, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1.j(r18, r1, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02ac, code lost:
        if (r21 == r30.f6652a) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02af, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1.m(r18, r4, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02b7, code lost:
        if (r30.f6653b == 0) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02ba, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016e, code lost:
        if (r4 == 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0170, code lost:
        r13.add(com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2.f6535f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0176, code lost:
        r13.add(com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2.G(r18, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017e, code lost:
        if (r1 >= r20) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0180, code lost:
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1.j(r18, r1, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0186, code lost:
        if (r21 == r30.f6652a) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0189, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.s1.j(r18, r4, r30);
        r4 = r30.f6652a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018f, code lost:
        if (r4 < 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0193, code lost:
        if (r4 > (r18.length - r1)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0195, code lost:
        if (r4 != 0) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019c, code lost:
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a1, code lost:
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a2, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0232  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x01e8 -> B:111:0x01ec). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x01fe -> B:108:0x01dd). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x022c -> B:131:0x0230). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0242 -> B:126:0x0219). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x02a0 -> B:166:0x02a1). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x02b7 -> B:164:0x029e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0176 -> B:80:0x017e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0195 -> B:78:0x0170). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int O(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, r1 r1Var) {
        int i17;
        int i18;
        int i19;
        int i20;
        int l10;
        int i21 = i10;
        Unsafe unsafe = f6721q;
        p3 p3Var = (p3) unsafe.getObject(obj, j11);
        if (!p3Var.a()) {
            int size = p3Var.size();
            p3Var = p3Var.e(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j11, p3Var);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    p2 p2Var = (p2) p3Var;
                    int j12 = s1.j(bArr, i21, r1Var);
                    int i22 = r1Var.f6652a + j12;
                    while (j12 < i22) {
                        p2Var.m(Double.longBitsToDouble(s1.q(bArr, j12)));
                        j12 += 8;
                    }
                    if (j12 == i22) {
                        return j12;
                    }
                    throw s3.g();
                } else if (i14 == 1) {
                    p2 p2Var2 = (p2) p3Var;
                    long q10 = s1.q(bArr, i10);
                    while (true) {
                        p2Var2.m(Double.longBitsToDouble(q10));
                        i17 = i21 + 8;
                        if (i17 < i11) {
                            i21 = s1.j(bArr, i17, r1Var);
                            if (i12 == r1Var.f6652a) {
                                q10 = s1.q(bArr, i21);
                            }
                        }
                    }
                    return i17;
                }
                break;
            case 19:
            case 36:
                if (i14 == 2) {
                    z2 z2Var = (z2) p3Var;
                    int j13 = s1.j(bArr, i21, r1Var);
                    int i23 = r1Var.f6652a + j13;
                    while (j13 < i23) {
                        z2Var.p(Float.intBitsToFloat(s1.b(bArr, j13)));
                        j13 += 4;
                    }
                    if (j13 == i23) {
                        return j13;
                    }
                    throw s3.g();
                } else if (i14 == 5) {
                    z2 z2Var2 = (z2) p3Var;
                    int b10 = s1.b(bArr, i10);
                    while (true) {
                        z2Var2.p(Float.intBitsToFloat(b10));
                        i18 = i21 + 4;
                        if (i18 < i11) {
                            i21 = s1.j(bArr, i18, r1Var);
                            if (i12 == r1Var.f6652a) {
                                b10 = s1.b(bArr, i21);
                            }
                        }
                    }
                    return i18;
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    i4 i4Var = (i4) p3Var;
                    int j14 = s1.j(bArr, i21, r1Var);
                    int i24 = r1Var.f6652a + j14;
                    while (j14 < i24) {
                        j14 = s1.m(bArr, j14, r1Var);
                        i4Var.o(r1Var.f6653b);
                    }
                    if (j14 == i24) {
                        return j14;
                    }
                    throw s3.g();
                } else if (i14 == 0) {
                    i4 i4Var2 = (i4) p3Var;
                    do {
                        int m10 = s1.m(bArr, i21, r1Var);
                        i4Var2.o(r1Var.f6653b);
                        if (m10 < i11) {
                            i21 = s1.j(bArr, m10, r1Var);
                        }
                        return m10;
                    } while (i12 == r1Var.f6652a);
                    return m10;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return s1.f(bArr, i21, p3Var, r1Var);
                }
                if (i14 == 0) {
                    return s1.l(i12, bArr, i10, i11, p3Var, r1Var);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    i4 i4Var3 = (i4) p3Var;
                    int j15 = s1.j(bArr, i21, r1Var);
                    int i25 = r1Var.f6652a + j15;
                    while (j15 < i25) {
                        i4Var3.o(s1.q(bArr, j15));
                        j15 += 8;
                    }
                    if (j15 == i25) {
                        return j15;
                    }
                    throw s3.g();
                } else if (i14 == 1) {
                    i4 i4Var4 = (i4) p3Var;
                    long q11 = s1.q(bArr, i10);
                    while (true) {
                        i4Var4.o(q11);
                        i19 = i21 + 8;
                        if (i19 < i11) {
                            i21 = s1.j(bArr, i19, r1Var);
                            if (i12 == r1Var.f6652a) {
                                q11 = s1.q(bArr, i21);
                            }
                        }
                    }
                    return i19;
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    i3 i3Var = (i3) p3Var;
                    int j16 = s1.j(bArr, i21, r1Var);
                    int i26 = r1Var.f6652a + j16;
                    while (j16 < i26) {
                        i3Var.s(s1.b(bArr, j16));
                        j16 += 4;
                    }
                    if (j16 == i26) {
                        return j16;
                    }
                    throw s3.g();
                } else if (i14 == 5) {
                    i3 i3Var2 = (i3) p3Var;
                    int b11 = s1.b(bArr, i10);
                    while (true) {
                        i3Var2.s(b11);
                        i20 = i21 + 4;
                        if (i20 < i11) {
                            i21 = s1.j(bArr, i20, r1Var);
                            if (i12 == r1Var.f6652a) {
                                b11 = s1.b(bArr, i21);
                            }
                        }
                    }
                    return i20;
                }
                break;
            case 25:
            case 42:
                if (i14 == 2) {
                    t1 t1Var = (t1) p3Var;
                    int j17 = s1.j(bArr, i21, r1Var);
                    int i27 = r1Var.f6652a + j17;
                    while (j17 < i27) {
                        j17 = s1.m(bArr, j17, r1Var);
                        t1Var.m(r1Var.f6653b != 0);
                    }
                    if (j17 == i27) {
                        return j17;
                    }
                    throw s3.g();
                } else if (i14 == 0) {
                    t1 t1Var2 = (t1) p3Var;
                    int m11 = s1.m(bArr, i21, r1Var);
                    break;
                }
                break;
            case 26:
                if (i14 == 2) {
                    int i28 = ((j10 & 536870912) > 0L ? 1 : ((j10 & 536870912) == 0L ? 0 : -1));
                    i21 = s1.j(bArr, i21, r1Var);
                    if (i28 == 0) {
                        int i29 = r1Var.f6652a;
                        if (i29 < 0) {
                            throw s3.d();
                        }
                        if (i29 != 0) {
                            String str = new String(bArr, i21, i29, q3.f6639b);
                            p3Var.add(str);
                            i21 += i29;
                            if (i21 < i11) {
                                int j18 = s1.j(bArr, i21, r1Var);
                                if (i12 == r1Var.f6652a) {
                                    i21 = s1.j(bArr, j18, r1Var);
                                    i29 = r1Var.f6652a;
                                    if (i29 < 0) {
                                        throw s3.d();
                                    }
                                    if (i29 != 0) {
                                        str = new String(bArr, i21, i29, q3.f6639b);
                                        p3Var.add(str);
                                        i21 += i29;
                                        if (i21 < i11) {
                                        }
                                    }
                                }
                            }
                        }
                        p3Var.add("");
                        if (i21 < i11) {
                        }
                    } else {
                        int i30 = r1Var.f6652a;
                        if (i30 < 0) {
                            throw s3.d();
                        }
                        if (i30 != 0) {
                            int i31 = i21 + i30;
                            if (!u6.h(bArr, i21, i31)) {
                                throw s3.c();
                            }
                            String str2 = new String(bArr, i21, i30, q3.f6639b);
                            p3Var.add(str2);
                            i21 = i31;
                            if (i21 < i11) {
                                int j19 = s1.j(bArr, i21, r1Var);
                                if (i12 == r1Var.f6652a) {
                                    i21 = s1.j(bArr, j19, r1Var);
                                    int i32 = r1Var.f6652a;
                                    if (i32 < 0) {
                                        throw s3.d();
                                    }
                                    if (i32 != 0) {
                                        i31 = i21 + i32;
                                        if (!u6.h(bArr, i21, i31)) {
                                            throw s3.c();
                                        }
                                        str2 = new String(bArr, i21, i32, q3.f6639b);
                                        p3Var.add(str2);
                                        i21 = i31;
                                        if (i21 < i11) {
                                        }
                                    }
                                }
                            }
                        }
                        p3Var.add("");
                        if (i21 < i11) {
                        }
                    }
                }
                break;
            case 27:
                if (i14 == 2) {
                    return s1.e(k(i15), i12, bArr, i10, i11, p3Var, r1Var);
                }
                break;
            case 28:
                if (i14 == 2) {
                    int j20 = s1.j(bArr, i21, r1Var);
                    int i33 = r1Var.f6652a;
                    if (i33 < 0) {
                        throw s3.d();
                    }
                    if (i33 > bArr.length - j20) {
                        throw s3.g();
                    }
                }
                break;
            case 30:
            case 44:
                if (i14 == 2) {
                    l10 = s1.f(bArr, i21, p3Var, r1Var);
                } else if (i14 == 0) {
                    l10 = s1.l(i12, bArr, i10, i11, p3Var, r1Var);
                }
                l3 j21 = j(i15);
                e6 e6Var = this.f6732k;
                int i34 = p5.f6620d;
                if (j21 != null) {
                    Object obj2 = null;
                    if (p3Var instanceof RandomAccess) {
                        int size2 = p3Var.size();
                        int i35 = 0;
                        for (int i36 = 0; i36 < size2; i36++) {
                            int intValue = ((Integer) p3Var.get(i36)).intValue();
                            if (j21.a(intValue)) {
                                if (i36 != i35) {
                                    p3Var.set(i35, Integer.valueOf(intValue));
                                }
                                i35++;
                            } else {
                                obj2 = p5.a(obj, i13, intValue, obj2, e6Var);
                            }
                        }
                        if (i35 != size2) {
                            p3Var.subList(i35, size2).clear();
                            return l10;
                        }
                    } else {
                        Iterator it = p3Var.iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Integer) it.next()).intValue();
                            if (!j21.a(intValue2)) {
                                obj2 = p5.a(obj, i13, intValue2, obj2, e6Var);
                                it.remove();
                            }
                        }
                    }
                }
                return l10;
            case 33:
            case 47:
                if (i14 == 2) {
                    i3 i3Var3 = (i3) p3Var;
                    int j22 = s1.j(bArr, i21, r1Var);
                    int i37 = r1Var.f6652a + j22;
                    while (j22 < i37) {
                        j22 = s1.j(bArr, j22, r1Var);
                        i3Var3.s(j2.a(r1Var.f6652a));
                    }
                    if (j22 == i37) {
                        return j22;
                    }
                    throw s3.g();
                } else if (i14 == 0) {
                    i3 i3Var4 = (i3) p3Var;
                    do {
                        int j23 = s1.j(bArr, i21, r1Var);
                        i3Var4.s(j2.a(r1Var.f6652a));
                        if (j23 < i11) {
                            i21 = s1.j(bArr, j23, r1Var);
                        }
                        return j23;
                    } while (i12 == r1Var.f6652a);
                    return j23;
                }
                break;
            case 34:
            case 48:
                if (i14 == 2) {
                    i4 i4Var5 = (i4) p3Var;
                    int j24 = s1.j(bArr, i21, r1Var);
                    int i38 = r1Var.f6652a + j24;
                    while (j24 < i38) {
                        j24 = s1.m(bArr, j24, r1Var);
                        i4Var5.o(j2.b(r1Var.f6653b));
                    }
                    if (j24 == i38) {
                        return j24;
                    }
                    throw s3.g();
                } else if (i14 == 0) {
                    i4 i4Var6 = (i4) p3Var;
                    do {
                        int m12 = s1.m(bArr, i21, r1Var);
                        i4Var6.o(j2.b(r1Var.f6653b));
                        if (m12 < i11) {
                            i21 = s1.j(bArr, m12, r1Var);
                        }
                        return m12;
                    } while (i12 == r1Var.f6652a);
                    return m12;
                }
                break;
            default:
                if (i14 == 3) {
                    n5 k10 = k(i15);
                    int i39 = (i12 & (-8)) | 4;
                    int c10 = s1.c(k10, bArr, i10, i11, i39, r1Var);
                    while (true) {
                        p3Var.add(r1Var.f6654c);
                        if (c10 < i11) {
                            int j25 = s1.j(bArr, c10, r1Var);
                            if (i12 == r1Var.f6652a) {
                                c10 = s1.c(k10, bArr, j25, i11, i39, r1Var);
                            }
                        }
                    }
                    return c10;
                }
                break;
        }
        return i21;
    }

    private final int P(int i10) {
        if (i10 < this.f6724c || i10 > this.f6725d) {
            return -1;
        }
        return S(i10, 0);
    }

    private final int Q(int i10, int i11) {
        if (i10 < this.f6724c || i10 > this.f6725d) {
            return -1;
        }
        return S(i10, i11);
    }

    private final int R(int i10) {
        return this.f6722a[i10 + 2];
    }

    private final int S(int i10, int i11) {
        int length = (this.f6722a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f6722a[i13];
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

    private static int T(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int U(int i10) {
        return this.f6722a[i10 + 1];
    }

    private static long V(Object obj, long j10) {
        return ((Long) p6.k(obj, j10)).longValue();
    }

    private final l3 j(int i10) {
        int i11 = i10 / 3;
        return (l3) this.f6723b[i11 + i11 + 1];
    }

    private final n5 k(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        n5 n5Var = (n5) this.f6723b[i12];
        if (n5Var != null) {
            return n5Var;
        }
        n5 b10 = c5.a().b((Class) this.f6723b[i12 + 1]);
        this.f6723b[i12] = b10;
        return b10;
    }

    private final Object l(int i10) {
        int i11 = i10 / 3;
        return this.f6723b[i11 + i11];
    }

    private final Object m(Object obj, int i10) {
        n5 k10 = k(i10);
        int U = U(i10) & 1048575;
        if (y(obj, i10)) {
            Object object = f6721q.getObject(obj, U);
            if (B(object)) {
                return object;
            }
            Object b10 = k10.b();
            if (object != null) {
                k10.f(b10, object);
            }
            return b10;
        }
        return k10.b();
    }

    private final Object n(Object obj, int i10, int i11) {
        n5 k10 = k(i11);
        if (C(obj, i10, i11)) {
            Object object = f6721q.getObject(obj, U(i11) & 1048575);
            if (B(object)) {
                return object;
            }
            Object b10 = k10.b();
            if (object != null) {
                k10.f(b10, object);
            }
            return b10;
        }
        return k10.b();
    }

    private static Field o(Class cls, String str) {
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

    private static void p(Object obj) {
        if (!B(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void q(Object obj, Object obj2, int i10) {
        if (y(obj2, i10)) {
            Unsafe unsafe = f6721q;
            long U = U(i10) & 1048575;
            Object object = unsafe.getObject(obj2, U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6722a[i10] + " is present but null: " + obj2.toString());
            }
            n5 k10 = k(i10);
            if (!y(obj, i10)) {
                if (B(object)) {
                    Object b10 = k10.b();
                    k10.f(b10, object);
                    unsafe.putObject(obj, U, b10);
                } else {
                    unsafe.putObject(obj, U, object);
                }
                s(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, U);
            if (!B(object2)) {
                Object b11 = k10.b();
                k10.f(b11, object2);
                unsafe.putObject(obj, U, b11);
                object2 = b11;
            }
            k10.f(object2, object);
        }
    }

    private final void r(Object obj, Object obj2, int i10) {
        int i11 = this.f6722a[i10];
        if (C(obj2, i11, i10)) {
            Unsafe unsafe = f6721q;
            long U = U(i10) & 1048575;
            Object object = unsafe.getObject(obj2, U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6722a[i10] + " is present but null: " + obj2.toString());
            }
            n5 k10 = k(i10);
            if (!C(obj, i11, i10)) {
                if (B(object)) {
                    Object b10 = k10.b();
                    k10.f(b10, object);
                    unsafe.putObject(obj, U, b10);
                } else {
                    unsafe.putObject(obj, U, object);
                }
                t(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, U);
            if (!B(object2)) {
                Object b11 = k10.b();
                k10.f(b11, object2);
                unsafe.putObject(obj, U, b11);
                object2 = b11;
            }
            k10.f(object2, object);
        }
    }

    private final void s(Object obj, int i10) {
        int R = R(i10);
        long j10 = 1048575 & R;
        if (j10 == 1048575) {
            return;
        }
        p6.v(obj, j10, (1 << (R >>> 20)) | p6.h(obj, j10));
    }

    private final void t(Object obj, int i10, int i11) {
        p6.v(obj, R(i11) & 1048575, i10);
    }

    private final void u(Object obj, int i10, Object obj2) {
        f6721q.putObject(obj, U(i10) & 1048575, obj2);
        s(obj, i10);
    }

    private final void v(Object obj, int i10, int i11, Object obj2) {
        f6721q.putObject(obj, U(i11) & 1048575, obj2);
        t(obj, i10, i11);
    }

    private final void w(x6 x6Var, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        m4 m4Var = (m4) l(i11);
        throw null;
    }

    private final boolean x(Object obj, Object obj2, int i10) {
        return y(obj, i10) == y(obj2, i10);
    }

    private final boolean y(Object obj, int i10) {
        int R = R(i10);
        long j10 = R & 1048575;
        if (j10 != 1048575) {
            return (p6.h(obj, j10) & (1 << (R >>> 20))) != 0;
        }
        int U = U(i10);
        long j11 = U & 1048575;
        switch (T(U)) {
            case 0:
                return Double.doubleToRawLongBits(p6.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(p6.g(obj, j11)) != 0;
            case 2:
                return p6.i(obj, j11) != 0;
            case 3:
                return p6.i(obj, j11) != 0;
            case 4:
                return p6.h(obj, j11) != 0;
            case 5:
                return p6.i(obj, j11) != 0;
            case 6:
                return p6.h(obj, j11) != 0;
            case 7:
                return p6.B(obj, j11);
            case 8:
                Object k10 = p6.k(obj, j11);
                if (k10 instanceof String) {
                    return !((String) k10).isEmpty();
                } else if (k10 instanceof f2) {
                    return !f2.f6535f.equals(k10);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return p6.k(obj, j11) != null;
            case 10:
                return !f2.f6535f.equals(p6.k(obj, j11));
            case 11:
                return p6.h(obj, j11) != 0;
            case 12:
                return p6.h(obj, j11) != 0;
            case 13:
                return p6.h(obj, j11) != 0;
            case 14:
                return p6.i(obj, j11) != 0;
            case 15:
                return p6.h(obj, j11) != 0;
            case 16:
                return p6.i(obj, j11) != 0;
            case 17:
                return p6.k(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean z(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? y(obj, i10) : (i12 & i13) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x053c, code lost:
        if (r6 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x053e, code lost:
        r32.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0544, code lost:
        r2 = r9.f6729h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0548, code lost:
        if (r2 >= r9.f6730i) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x054a, code lost:
        r4 = r9.f6728g[r2];
        r5 = r9.f6722a[r4];
        r5 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.p6.k(r12, r9.U(r4) & r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x055c, code lost:
        if (r5 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0563, code lost:
        if (r9.j(r4) != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0565, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0568, code lost:
        r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.n4) r5;
        r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.m4) r9.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0570, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0573, code lost:
        if (r7 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0575, code lost:
        if (r0 != r38) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x057c, code lost:
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x057d, code lost:
        if (r0 > r38) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x057f, code lost:
        if (r3 != r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0581, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0586, code lost:
        throw com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F(Object obj, byte[] bArr, int i10, int i11, int i12, r1 r1Var) {
        Unsafe unsafe;
        int i13;
        Object obj2;
        w4<T> w4Var;
        int i14;
        byte b10;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z9;
        int i19;
        Object obj3;
        byte[] bArr2;
        r1 r1Var2;
        int i20;
        long j10;
        int i21;
        Object obj4;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int a10;
        Object obj5;
        int i29;
        w4<T> w4Var2 = this;
        Object obj6 = obj;
        byte[] bArr3 = bArr;
        int i30 = i11;
        int i31 = i12;
        r1 r1Var3 = r1Var;
        p(obj);
        Unsafe unsafe2 = f6721q;
        int i32 = -1;
        int i33 = i10;
        int i34 = -1;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 1048575;
        while (true) {
            Object obj7 = null;
            if (i33 < i30) {
                int i39 = i33 + 1;
                byte b11 = bArr3[i33];
                if (b11 < 0) {
                    int k10 = s1.k(b11, bArr3, i39, r1Var3);
                    b10 = r1Var3.f6652a;
                    i39 = k10;
                } else {
                    b10 = b11;
                }
                int i40 = b10 >>> 3;
                int Q = i40 > i34 ? w4Var2.Q(i40, i35 / 3) : w4Var2.P(i40);
                if (Q == i32) {
                    i15 = i40;
                    i16 = b10;
                    i17 = i37;
                    i18 = i38;
                    unsafe = unsafe2;
                    i13 = i31;
                    z9 = true;
                    i19 = 0;
                } else {
                    int i41 = b10 & 7;
                    int[] iArr = w4Var2.f6722a;
                    int i42 = iArr[Q + 1];
                    int T = T(i42);
                    long j11 = i42 & 1048575;
                    int i43 = b10;
                    if (T <= 17) {
                        int i44 = iArr[Q + 2];
                        int i45 = 1 << (i44 >>> 20);
                        int i46 = i44 & 1048575;
                        if (i46 != i38) {
                            if (i38 != 1048575) {
                                long j12 = i38;
                                obj5 = obj;
                                unsafe2.putInt(obj5, j12, i37);
                            } else {
                                obj5 = obj;
                            }
                            i18 = i46;
                            i22 = unsafe2.getInt(obj5, i46);
                            obj6 = obj5;
                        } else {
                            obj6 = obj;
                            i22 = i37;
                            i18 = i38;
                        }
                        switch (T) {
                            case 0:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 1) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    p6.t(obj6, j11, Double.longBitsToDouble(s1.q(bArr3, i39)));
                                    i33 = i39 + 8;
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 1:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 5) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    p6.u(obj6, j11, Float.intBitsToFloat(s1.b(bArr3, i39)));
                                    i33 = i39 + 4;
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 2:
                            case 3:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 0) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    int m10 = s1.m(bArr3, i39, r1Var3);
                                    unsafe2.putLong(obj, j11, r1Var3.f6653b);
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i33 = m10;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 4:
                            case 11:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 0) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    i33 = s1.j(bArr3, i39, r1Var3);
                                    unsafe2.putInt(obj6, j11, r1Var3.f6652a);
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 5:
                            case 14:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 1) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    unsafe2.putLong(obj, j11, s1.q(bArr3, i39));
                                    i33 = i39 + 8;
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 6:
                            case 13:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 5) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    unsafe2.putInt(obj6, j11, s1.b(bArr3, i39));
                                    i33 = i39 + 4;
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 7:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 0) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    i33 = s1.m(bArr3, i39, r1Var3);
                                    p6.r(obj6, j11, r1Var3.f6653b != 0);
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 8:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 2) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    i33 = (536870912 & i42) == 0 ? s1.g(bArr3, i39, r1Var3) : s1.h(bArr3, i39, r1Var3);
                                    unsafe2.putObject(obj6, j11, r1Var3.f6654c);
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 9:
                                i24 = i40;
                                if (i41 != 2) {
                                    i43 = i43;
                                    i25 = Q;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    Object m11 = w4Var2.m(obj6, Q);
                                    i43 = i43;
                                    i23 = Q;
                                    i33 = s1.o(m11, w4Var2.k(Q), bArr, i39, i11, r1Var);
                                    w4Var2.u(obj6, i23, m11);
                                    i37 = i22 | i45;
                                    i30 = i11;
                                    i35 = i23;
                                    i34 = i24;
                                    i36 = i43;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            case 10:
                                i26 = Q;
                                i24 = i40;
                                i27 = i43;
                                if (i41 != 2) {
                                    i25 = i26;
                                    i28 = i27;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    a10 = s1.a(bArr3, i39, r1Var3);
                                    unsafe2.putObject(obj6, j11, r1Var3.f6654c);
                                    int i47 = i22 | i45;
                                    i30 = i11;
                                    i36 = i27;
                                    i34 = i24;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    int i48 = i26;
                                    i37 = i47;
                                    i33 = a10;
                                    i35 = i48;
                                    break;
                                }
                            case 12:
                                i26 = Q;
                                i24 = i40;
                                i27 = i43;
                                if (i41 != 0) {
                                    i25 = i26;
                                    i28 = i27;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    a10 = s1.j(bArr3, i39, r1Var3);
                                    int i49 = r1Var3.f6652a;
                                    l3 j13 = w4Var2.j(i26);
                                    if (j13 != null && !j13.a(i49)) {
                                        G(obj).j(i27, Long.valueOf(i49));
                                        i33 = a10;
                                        i35 = i26;
                                        i36 = i27;
                                        i34 = i24;
                                        i37 = i22;
                                        i38 = i18;
                                        i32 = -1;
                                        i30 = i11;
                                        i31 = i12;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj6, j11, i49);
                                        int i472 = i22 | i45;
                                        i30 = i11;
                                        i36 = i27;
                                        i34 = i24;
                                        i38 = i18;
                                        i32 = -1;
                                        i31 = i12;
                                        int i482 = i26;
                                        i37 = i472;
                                        i33 = a10;
                                        i35 = i482;
                                        break;
                                    }
                                }
                                break;
                            case 15:
                                i26 = Q;
                                i24 = i40;
                                i27 = i43;
                                if (i41 != 0) {
                                    i25 = i26;
                                    i28 = i27;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    i33 = s1.j(bArr3, i39, r1Var3);
                                    unsafe2.putInt(obj6, j11, j2.a(r1Var3.f6652a));
                                    int i50 = i22 | i45;
                                    i30 = i11;
                                    i35 = i26;
                                    i36 = i27;
                                    i38 = i18;
                                    i32 = -1;
                                    i37 = i50;
                                    i34 = i24;
                                    i31 = i12;
                                    break;
                                }
                            case 16:
                                if (i41 != 0) {
                                    i24 = i40;
                                    i25 = Q;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    int m12 = s1.m(bArr3, i39, r1Var3);
                                    unsafe2.putLong(obj, j11, j2.b(r1Var3.f6653b));
                                    i37 = i22 | i45;
                                    i33 = m12;
                                    i30 = i11;
                                    i36 = i43;
                                    i35 = Q;
                                    i34 = i40;
                                    i38 = i18;
                                    i32 = -1;
                                    i31 = i12;
                                    break;
                                }
                            default:
                                i23 = Q;
                                i24 = i40;
                                if (i41 != 3) {
                                    i25 = i23;
                                    i28 = i43;
                                    i16 = i28;
                                    i13 = i12;
                                    unsafe = unsafe2;
                                    i15 = i24;
                                    i19 = i25;
                                    i17 = i22;
                                    z9 = true;
                                    break;
                                } else {
                                    Object m13 = w4Var2.m(obj6, i23);
                                    i33 = s1.n(m13, w4Var2.k(i23), bArr, i39, i11, (i24 << 3) | 4, r1Var);
                                    w4Var2.u(obj6, i23, m13);
                                    i37 = i22 | i45;
                                    i36 = i43;
                                    i30 = i11;
                                    i34 = i24;
                                    i35 = i23;
                                    i38 = i18;
                                    i32 = -1;
                                    bArr3 = bArr;
                                    i31 = i12;
                                    break;
                                }
                        }
                    } else {
                        obj6 = obj;
                        if (T != 27) {
                            i17 = i37;
                            i18 = i38;
                            if (T <= 49) {
                                z9 = true;
                                int i51 = i39;
                                unsafe = unsafe2;
                                i19 = Q;
                                i15 = i40;
                                i33 = O(obj, bArr, i39, i11, i43, i40, i41, Q, i42, T, j11, r1Var);
                                if (i33 != i51) {
                                    w4Var2 = this;
                                    obj6 = obj;
                                    bArr3 = bArr;
                                    i36 = i43;
                                    i30 = i11;
                                    i31 = i12;
                                    r1Var3 = r1Var;
                                    i37 = i17;
                                    i34 = i15;
                                    i35 = i19;
                                    i38 = i18;
                                    unsafe2 = unsafe;
                                    i32 = -1;
                                } else {
                                    i16 = i43;
                                    i13 = i12;
                                    i39 = i33;
                                }
                            } else {
                                i29 = i39;
                                unsafe = unsafe2;
                                i19 = Q;
                                i15 = i40;
                                z9 = true;
                                if (T != 50) {
                                    i33 = N(obj, bArr, i29, i11, i43, i15, i41, i42, T, j11, i19, r1Var);
                                    if (i33 != i29) {
                                        w4Var2 = this;
                                        obj6 = obj;
                                        bArr3 = bArr;
                                        i36 = i43;
                                        i30 = i11;
                                        i31 = i12;
                                        r1Var3 = r1Var;
                                        i37 = i17;
                                        i34 = i15;
                                        i35 = i19;
                                        i38 = i18;
                                        unsafe2 = unsafe;
                                        i32 = -1;
                                    } else {
                                        i16 = i43;
                                        i13 = i12;
                                        i39 = i33;
                                    }
                                } else if (i41 == 2) {
                                    i33 = M(obj, bArr, i29, i11, i19, j11, r1Var);
                                    if (i33 != i29) {
                                        w4Var2 = this;
                                        obj6 = obj;
                                        bArr3 = bArr;
                                        i36 = i43;
                                        i30 = i11;
                                        i31 = i12;
                                        r1Var3 = r1Var;
                                        i37 = i17;
                                        i34 = i15;
                                        i35 = i19;
                                        i38 = i18;
                                        unsafe2 = unsafe;
                                        i32 = -1;
                                    } else {
                                        i16 = i43;
                                        i13 = i12;
                                        i39 = i33;
                                    }
                                } else {
                                    i16 = i43;
                                    i13 = i12;
                                    i39 = i29;
                                }
                            }
                        } else if (i41 == 2) {
                            p3 p3Var = (p3) unsafe2.getObject(obj6, j11);
                            if (!p3Var.a()) {
                                int size = p3Var.size();
                                p3Var = p3Var.e(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj6, j11, p3Var);
                            }
                            i33 = s1.e(w4Var2.k(Q), i43, bArr, i39, i11, p3Var, r1Var);
                            i36 = i43;
                            i31 = i12;
                            i35 = Q;
                            i34 = i40;
                            i37 = i37;
                            i38 = i38;
                            i32 = -1;
                            bArr3 = bArr;
                            i30 = i11;
                        } else {
                            i17 = i37;
                            i18 = i38;
                            i29 = i39;
                            unsafe = unsafe2;
                            i19 = Q;
                            i15 = i40;
                            z9 = true;
                            i16 = i43;
                            i13 = i12;
                            i39 = i29;
                        }
                    }
                }
                if (i16 != i13 || i13 == 0) {
                    if (this.f6727f) {
                        r1Var2 = r1Var;
                        s2 s2Var = r1Var2.f6655d;
                        if (s2Var != s2.f6665b) {
                            i20 = i15;
                            g3 b12 = s2Var.b(this.f6726e, i20);
                            if (b12 == null) {
                                i33 = s1.i(i16, bArr, i39, i11, G(obj), r1Var);
                                obj3 = obj;
                                bArr2 = bArr;
                            } else {
                                obj3 = obj;
                                d3 d3Var = (d3) obj3;
                                d3Var.I();
                                x2 x2Var = d3Var.zza;
                                v6 v6Var = b12.f6551d.f6540f;
                                if (v6Var == v6.zzn) {
                                    s1.j(bArr, i39, r1Var2);
                                    throw null;
                                }
                                switch (v6Var.ordinal()) {
                                    case 0:
                                        bArr2 = bArr;
                                        obj7 = Double.valueOf(Double.longBitsToDouble(s1.q(bArr2, i39)));
                                        i39 += 8;
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 1:
                                        bArr2 = bArr;
                                        obj7 = Float.valueOf(Float.intBitsToFloat(s1.b(bArr2, i39)));
                                        i39 += 4;
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 2:
                                    case 3:
                                        bArr2 = bArr;
                                        i39 = s1.m(bArr2, i39, r1Var2);
                                        j10 = r1Var2.f6653b;
                                        obj7 = Long.valueOf(j10);
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 4:
                                    case 12:
                                        bArr2 = bArr;
                                        i39 = s1.j(bArr2, i39, r1Var2);
                                        i21 = r1Var2.f6652a;
                                        obj7 = Integer.valueOf(i21);
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 5:
                                    case 15:
                                        bArr2 = bArr;
                                        obj7 = Long.valueOf(s1.q(bArr2, i39));
                                        i39 += 8;
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 6:
                                    case 14:
                                        bArr2 = bArr;
                                        obj7 = Integer.valueOf(s1.b(bArr2, i39));
                                        i39 += 4;
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 7:
                                        bArr2 = bArr;
                                        i39 = s1.m(bArr2, i39, r1Var2);
                                        if (r1Var2.f6653b == 0) {
                                            z9 = false;
                                        }
                                        obj7 = Boolean.valueOf(z9);
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 8:
                                        bArr2 = bArr;
                                        i39 = s1.g(bArr2, i39, r1Var2);
                                        obj4 = r1Var2.f6654c;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 9:
                                        bArr2 = bArr;
                                        int i52 = (i20 << 3) | 4;
                                        n5 b13 = c5.a().b(b12.f6550c.getClass());
                                        Object e10 = x2Var.e(b12.f6551d);
                                        if (e10 == null) {
                                            e10 = b13.b();
                                            x2Var.i(b12.f6551d, e10);
                                        }
                                        i33 = s1.n(e10, b13, bArr, i39, i11, i52, r1Var);
                                        break;
                                    case 10:
                                        bArr2 = bArr;
                                        n5 b14 = c5.a().b(b12.f6550c.getClass());
                                        Object e11 = x2Var.e(b12.f6551d);
                                        if (e11 == null) {
                                            e11 = b14.b();
                                            x2Var.i(b12.f6551d, e11);
                                        }
                                        i33 = s1.o(e11, b14, bArr, i39, i11, r1Var);
                                        break;
                                    case 11:
                                        bArr2 = bArr;
                                        i39 = s1.a(bArr2, i39, r1Var2);
                                        obj4 = r1Var2.f6654c;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 13:
                                        throw new IllegalStateException("Shouldn't reach here.");
                                    case 16:
                                        bArr2 = bArr;
                                        i39 = s1.j(bArr2, i39, r1Var2);
                                        i21 = j2.a(r1Var2.f6652a);
                                        obj7 = Integer.valueOf(i21);
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    case 17:
                                        bArr2 = bArr;
                                        i39 = s1.m(bArr2, i39, r1Var2);
                                        j10 = j2.b(r1Var2.f6653b);
                                        obj7 = Long.valueOf(j10);
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                    default:
                                        bArr2 = bArr;
                                        obj4 = obj7;
                                        x2Var.i(b12.f6551d, obj4);
                                        i33 = i39;
                                        break;
                                }
                            }
                            i36 = i16;
                            w4Var2 = this;
                            r1Var3 = r1Var2;
                            i34 = i20;
                            obj6 = obj3;
                            bArr3 = bArr2;
                            i37 = i17;
                            i35 = i19;
                            i38 = i18;
                            unsafe2 = unsafe;
                            i32 = -1;
                            i30 = i11;
                            i31 = i13;
                        } else {
                            obj3 = obj;
                            bArr2 = bArr;
                        }
                    } else {
                        obj3 = obj;
                        bArr2 = bArr;
                        r1Var2 = r1Var;
                    }
                    i20 = i15;
                    i33 = s1.i(i16, bArr, i39, i11, G(obj), r1Var);
                    i36 = i16;
                    w4Var2 = this;
                    r1Var3 = r1Var2;
                    i34 = i20;
                    obj6 = obj3;
                    bArr3 = bArr2;
                    i37 = i17;
                    i35 = i19;
                    i38 = i18;
                    unsafe2 = unsafe;
                    i32 = -1;
                    i30 = i11;
                    i31 = i13;
                } else {
                    i14 = 1048575;
                    w4Var = this;
                    obj2 = obj;
                    i33 = i39;
                    i36 = i16;
                    i37 = i17;
                    i38 = i18;
                }
            } else {
                unsafe = unsafe2;
                i13 = i31;
                obj2 = obj6;
                w4Var = w4Var2;
                i14 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final void a(Object obj) {
        int i10;
        if (B(obj)) {
            if (obj instanceof h3) {
                h3 h3Var = (h3) obj;
                h3Var.C(Integer.MAX_VALUE);
                h3Var.zzb = 0;
                h3Var.A();
            }
            int length = this.f6722a.length;
            while (i10 < length) {
                int U = U(i10);
                int i11 = 1048575 & U;
                int T = T(U);
                long j10 = i11;
                if (T != 9) {
                    if (T != 60 && T != 68) {
                        switch (T) {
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
                                this.f6731j.a(obj, j10);
                                break;
                            case 50:
                                Unsafe unsafe = f6721q;
                                Object object = unsafe.getObject(obj, j10);
                                if (object == null) {
                                    break;
                                } else {
                                    ((n4) object).e();
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                }
                        }
                    } else {
                        if (!C(obj, this.f6722a[i10], i10)) {
                        }
                        k(i10).a(f6721q.getObject(obj, j10));
                    }
                }
                i10 = y(obj, i10) ? 0 : i10 + 3;
                k(i10).a(f6721q.getObject(obj, j10));
            }
            this.f6732k.g(obj);
            if (this.f6727f) {
                this.f6733l.e(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final Object b() {
        return ((h3) this.f6726e).p();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f6729h) {
            int i15 = this.f6728g[i14];
            int i16 = this.f6722a[i15];
            int U = U(i15);
            int i17 = this.f6722a[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f6721q.getInt(obj, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & U) != 0 && !z(obj, i15, i10, i11, i19)) {
                return false;
            }
            int T = T(U);
            if (T != 9 && T != 17) {
                if (T != 27) {
                    if (T == 60 || T == 68) {
                        if (C(obj, i16, i15) && !A(obj, U, k(i15))) {
                            return false;
                        }
                    } else if (T != 49) {
                        if (T == 50 && !((n4) p6.k(obj, U & 1048575)).isEmpty()) {
                            m4 m4Var = (m4) l(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) p6.k(obj, U & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    n5 k10 = k(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!k10.c(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (z(obj, i15, i10, i11, i19) && !A(obj, U, k(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        return !this.f6727f || this.f6733l.b(obj).k();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cf, code lost:
        if (r3 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e1, code lost:
        if (r3 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e3, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e7, code lost:
        r2 = (r2 * 53) + r7;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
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
        Object k10;
        Object k11;
        int length = this.f6722a.length;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14 += 3) {
            int U = U(i14);
            int i15 = this.f6722a[i14];
            long j10 = 1048575 & U;
            int i16 = 37;
            switch (T(U)) {
                case 0:
                    i10 = i13 * 53;
                    f10 = p6.f(obj, j10);
                    i12 = Double.doubleToLongBits(f10);
                    byte[] bArr = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 1:
                    i11 = i13 * 53;
                    g10 = p6.g(obj, j10);
                    h10 = Float.floatToIntBits(g10);
                    i13 = i11 + h10;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i13 * 53;
                    i12 = p6.i(obj, j10);
                    byte[] bArr2 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i11 = i13 * 53;
                    h10 = p6.h(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 7:
                    i11 = i13 * 53;
                    B = p6.B(obj, j10);
                    h10 = q3.a(B);
                    i13 = i11 + h10;
                    break;
                case 8:
                    i11 = i13 * 53;
                    h10 = ((String) p6.k(obj, j10)).hashCode();
                    i13 = i11 + h10;
                    break;
                case 9:
                    k10 = p6.k(obj, j10);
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
                    i11 = i13 * 53;
                    k11 = p6.k(obj, j10);
                    h10 = k11.hashCode();
                    i13 = i11 + h10;
                    break;
                case 17:
                    k10 = p6.k(obj, j10);
                    break;
                case 51:
                    if (C(obj, i15, i14)) {
                        i10 = i13 * 53;
                        f10 = I(obj, j10);
                        i12 = Double.doubleToLongBits(f10);
                        byte[] bArr22 = q3.f6641d;
                        i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (C(obj, i15, i14)) {
                        i11 = i13 * 53;
                        g10 = J(obj, j10);
                        h10 = Float.floatToIntBits(g10);
                        i13 = i11 + h10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i10 = i13 * 53;
                    i12 = V(obj, j10);
                    byte[] bArr222 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 54:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i10 = i13 * 53;
                    i12 = V(obj, j10);
                    byte[] bArr2222 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 55:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 56:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i10 = i13 * 53;
                    i12 = V(obj, j10);
                    byte[] bArr22222 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 57:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 58:
                    if (C(obj, i15, i14)) {
                        i11 = i13 * 53;
                        B = D(obj, j10);
                        h10 = q3.a(B);
                        i13 = i11 + h10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = ((String) p6.k(obj, j10)).hashCode();
                    i13 = i11 + h10;
                    break;
                case 60:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    k11 = p6.k(obj, j10);
                    i11 = i13 * 53;
                    h10 = k11.hashCode();
                    i13 = i11 + h10;
                    break;
                case 61:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    k11 = p6.k(obj, j10);
                    h10 = k11.hashCode();
                    i13 = i11 + h10;
                    break;
                case 62:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 63:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 64:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 65:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i10 = i13 * 53;
                    i12 = V(obj, j10);
                    byte[] bArr222222 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 66:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i11 = i13 * 53;
                    h10 = L(obj, j10);
                    i13 = i11 + h10;
                    break;
                case 67:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    i10 = i13 * 53;
                    i12 = V(obj, j10);
                    byte[] bArr2222222 = q3.f6641d;
                    i13 = i10 + ((int) (i12 ^ (i12 >>> 32)));
                    break;
                case 68:
                    if (!C(obj, i15, i14)) {
                        break;
                    }
                    k11 = p6.k(obj, j10);
                    i11 = i13 * 53;
                    h10 = k11.hashCode();
                    i13 = i11 + h10;
                    break;
            }
        }
        int hashCode = (i13 * 53) + this.f6732k.d(obj).hashCode();
        return this.f6727f ? (hashCode * 53) + this.f6733l.b(obj).f6745a.hashCode() : hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x031f, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0322, code lost:
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.n2.z((java.lang.String) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009f, code lost:
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2) != false) goto L54;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(Object obj) {
        long i10;
        Object k10;
        int h10;
        int h11;
        int h12;
        long i11;
        int D;
        int E;
        int A;
        int i12;
        v6 v6Var = v6.zza;
        if (this.f6734m - 1 != 0) {
            Unsafe unsafe = f6721q;
            int i13 = 0;
            for (int i14 = 0; i14 < this.f6722a.length; i14 += 3) {
                int U = U(i14);
                int T = T(U);
                int i15 = this.f6722a[i14];
                int i16 = U & 1048575;
                if (T >= y2.zzJ.zza() && T <= y2.zzW.zza()) {
                    int i17 = this.f6722a[i14 + 2];
                }
                long j10 = i16;
                switch (T) {
                    case 0:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 1:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 2:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        i10 = p6.i(obj, j10);
                        E = n2.B(i10);
                        A = n2.A(i15 << 3);
                        i13 += A + E;
                    case 3:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        i10 = p6.i(obj, j10);
                        E = n2.B(i10);
                        A = n2.A(i15 << 3);
                        i13 += A + E;
                    case 4:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        h11 = p6.h(obj, j10);
                        i12 = i15 << 3;
                        E = n2.w(h11);
                        A = n2.A(i12);
                        i13 += A + E;
                    case 5:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 6:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 7:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 1;
                        break;
                    case 8:
                        if (y(obj, i14)) {
                            k10 = p6.k(obj, j10);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = p5.K(i15, p6.k(obj, j10), k(i14));
                        break;
                    case 10:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        k10 = p6.k(obj, j10);
                        int i18 = i15 << 3;
                        int i19 = n2.f6602d;
                        int s9 = ((f2) k10).s();
                        D = n2.A(i18) + n2.A(s9) + s9;
                        break;
                    case 11:
                        if (y(obj, i14)) {
                            h10 = p6.h(obj, j10);
                            i12 = i15 << 3;
                            E = n2.A(h10);
                            A = n2.A(i12);
                            i13 += A + E;
                        } else {
                            continue;
                        }
                    case 12:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        h11 = p6.h(obj, j10);
                        i12 = i15 << 3;
                        E = n2.w(h11);
                        A = n2.A(i12);
                        i13 += A + E;
                    case 13:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 14:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 15:
                        if (y(obj, i14)) {
                            h12 = p6.h(obj, j10);
                            A = n2.A(i15 << 3);
                            E = n2.A((h12 >> 31) ^ (h12 + h12));
                            i13 += A + E;
                        } else {
                            continue;
                        }
                    case 16:
                        if (y(obj, i14)) {
                            i11 = p6.i(obj, j10);
                            D = n2.A(i15 << 3) + n2.B((i11 + i11) ^ (i11 >> 63));
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        if (!y(obj, i14)) {
                            continue;
                        }
                        D = n2.v(i15, (t4) p6.k(obj, j10), k(i14));
                        break;
                    case 18:
                    case 23:
                    case 32:
                        D = p5.D(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 19:
                    case 24:
                    case 31:
                        D = p5.B(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 20:
                        D = p5.I(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 21:
                        D = p5.T(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 22:
                        D = p5.G(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 25:
                        D = p5.x(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 26:
                        D = p5.Q(i15, (List) p6.k(obj, j10));
                        break;
                    case 27:
                        D = p5.L(i15, (List) p6.k(obj, j10), k(i14));
                        break;
                    case 28:
                        D = p5.y(i15, (List) p6.k(obj, j10));
                        break;
                    case 29:
                        D = p5.R(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 30:
                        D = p5.z(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 33:
                        D = p5.M(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 34:
                        D = p5.O(i15, (List) p6.k(obj, j10), false);
                        break;
                    case 35:
                        E = p5.E((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 36:
                        E = p5.C((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 37:
                        E = p5.J((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 38:
                        E = p5.U((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 39:
                        E = p5.H((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 40:
                        E = p5.E((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 41:
                        E = p5.C((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 42:
                        int i20 = p5.f6620d;
                        E = ((List) unsafe.getObject(obj, j10)).size();
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 43:
                        E = p5.S((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 44:
                        E = p5.A((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 45:
                        E = p5.C((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 46:
                        E = p5.E((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 47:
                        E = p5.N((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 48:
                        E = p5.P((List) unsafe.getObject(obj, j10));
                        if (E <= 0) {
                            continue;
                        }
                        A = n2.A(i15 << 3) + n2.A(E);
                        i13 += A + E;
                    case 49:
                        D = p5.F(i15, (List) p6.k(obj, j10), k(i14));
                        break;
                    case 50:
                        o4.a(i15, p6.k(obj, j10), l(i14));
                        continue;
                    case 51:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 52:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 53:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        i10 = V(obj, j10);
                        E = n2.B(i10);
                        A = n2.A(i15 << 3);
                        i13 += A + E;
                    case 54:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        i10 = V(obj, j10);
                        E = n2.B(i10);
                        A = n2.A(i15 << 3);
                        i13 += A + E;
                    case 55:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        h11 = L(obj, j10);
                        i12 = i15 << 3;
                        E = n2.w(h11);
                        A = n2.A(i12);
                        i13 += A + E;
                    case 56:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 57:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 58:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 1;
                        break;
                    case 59:
                        if (C(obj, i15, i14)) {
                            k10 = p6.k(obj, j10);
                            break;
                        } else {
                            continue;
                        }
                    case 60:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = p5.K(i15, p6.k(obj, j10), k(i14));
                        break;
                    case 61:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        k10 = p6.k(obj, j10);
                        int i182 = i15 << 3;
                        int i192 = n2.f6602d;
                        int s92 = ((f2) k10).s();
                        D = n2.A(i182) + n2.A(s92) + s92;
                        break;
                    case 62:
                        if (C(obj, i15, i14)) {
                            h10 = L(obj, j10);
                            i12 = i15 << 3;
                            E = n2.A(h10);
                            A = n2.A(i12);
                            i13 += A + E;
                        } else {
                            continue;
                        }
                    case 63:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        h11 = L(obj, j10);
                        i12 = i15 << 3;
                        E = n2.w(h11);
                        A = n2.A(i12);
                        i13 += A + E;
                    case 64:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 4;
                        break;
                    case 65:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.A(i15 << 3) + 8;
                        break;
                    case 66:
                        if (C(obj, i15, i14)) {
                            h12 = L(obj, j10);
                            A = n2.A(i15 << 3);
                            E = n2.A((h12 >> 31) ^ (h12 + h12));
                            i13 += A + E;
                        } else {
                            continue;
                        }
                    case 67:
                        if (C(obj, i15, i14)) {
                            i11 = V(obj, j10);
                            D = n2.A(i15 << 3) + n2.B((i11 + i11) ^ (i11 >> 63));
                            break;
                        } else {
                            continue;
                        }
                    case 68:
                        if (!C(obj, i15, i14)) {
                            continue;
                        }
                        D = n2.v(i15, (t4) p6.k(obj, j10), k(i14));
                        break;
                    default:
                }
                i13 += D;
            }
            e6 e6Var = this.f6732k;
            return i13 + e6Var.a(e6Var.d(obj));
        }
        return K(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final void f(Object obj, Object obj2) {
        p(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f6722a.length; i10 += 3) {
            int U = U(i10);
            int i11 = this.f6722a[i10];
            long j10 = 1048575 & U;
            switch (T(U)) {
                case 0:
                    if (y(obj2, i10)) {
                        p6.t(obj, j10, p6.f(obj2, j10));
                        s(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (y(obj2, i10)) {
                        p6.u(obj, j10, p6.g(obj2, j10));
                        s(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.w(obj, j10, p6.i(obj2, j10));
                    s(obj, i10);
                    break;
                case 3:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.w(obj, j10, p6.i(obj2, j10));
                    s(obj, i10);
                    break;
                case 4:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 5:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.w(obj, j10, p6.i(obj2, j10));
                    s(obj, i10);
                    break;
                case 6:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 7:
                    if (y(obj2, i10)) {
                        p6.r(obj, j10, p6.B(obj2, j10));
                        s(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.x(obj, j10, p6.k(obj2, j10));
                    s(obj, i10);
                    break;
                case 9:
                case 17:
                    q(obj, obj2, i10);
                    break;
                case 10:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.x(obj, j10, p6.k(obj2, j10));
                    s(obj, i10);
                    break;
                case 11:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 12:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 13:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 14:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.w(obj, j10, p6.i(obj2, j10));
                    s(obj, i10);
                    break;
                case 15:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.v(obj, j10, p6.h(obj2, j10));
                    s(obj, i10);
                    break;
                case 16:
                    if (!y(obj2, i10)) {
                        break;
                    }
                    p6.w(obj, j10, p6.i(obj2, j10));
                    s(obj, i10);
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
                    this.f6731j.b(obj, obj2, j10);
                    break;
                case 50:
                    int i12 = p5.f6620d;
                    p6.x(obj, j10, o4.b(p6.k(obj, j10), p6.k(obj2, j10)));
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
                    if (!C(obj2, i11, i10)) {
                        break;
                    }
                    p6.x(obj, j10, p6.k(obj2, j10));
                    t(obj, i11, i10);
                    break;
                case 60:
                case 68:
                    r(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!C(obj2, i11, i10)) {
                        break;
                    }
                    p6.x(obj, j10, p6.k(obj2, j10));
                    t(obj, i11, i10);
                    break;
            }
        }
        p5.c(this.f6732k, obj, obj2);
        if (this.f6727f) {
            p5.b(this.f6733l, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final boolean g(Object obj, Object obj2) {
        int length = this.f6722a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int U = U(i10);
            long j10 = U & 1048575;
            switch (T(U)) {
                case 0:
                    if (x(obj, obj2, i10) && Double.doubleToLongBits(p6.f(obj, j10)) == Double.doubleToLongBits(p6.f(obj2, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (x(obj, obj2, i10) && Float.floatToIntBits(p6.g(obj, j10)) == Float.floatToIntBits(p6.g(obj2, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (x(obj, obj2, i10) && p6.i(obj, j10) == p6.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (x(obj, obj2, i10) && p6.i(obj, j10) == p6.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (x(obj, obj2, i10) && p6.i(obj, j10) == p6.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (x(obj, obj2, i10) && p6.B(obj, j10) == p6.B(obj2, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (x(obj, obj2, i10) && p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (x(obj, obj2, i10) && p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (x(obj, obj2, i10) && p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (x(obj, obj2, i10) && p6.i(obj, j10) == p6.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (x(obj, obj2, i10) && p6.h(obj, j10) == p6.h(obj2, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (x(obj, obj2, i10) && p6.i(obj, j10) == p6.i(obj2, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (x(obj, obj2, i10) && p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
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
                    if (p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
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
                    long R = R(i10) & 1048575;
                    if (p6.h(obj, R) == p6.h(obj2, R) && p5.w(p6.k(obj, j10), p6.k(obj2, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (this.f6732k.d(obj).equals(this.f6732k.d(obj2))) {
            if (this.f6727f) {
                return this.f6733l.b(obj).equals(this.f6733l.b(obj2));
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0994  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Object obj, x6 x6Var) {
        Iterator it;
        Map.Entry entry;
        int length;
        int i10;
        int i11;
        Iterator it2;
        Map.Entry entry2;
        int length2;
        int i12;
        double f10;
        float g10;
        long i13;
        long i14;
        int h10;
        long i15;
        int h11;
        boolean B;
        int h12;
        int h13;
        int h14;
        long i16;
        int h15;
        long i17;
        v6 v6Var = v6.zza;
        if (this.f6734m - 1 != 0) {
            if (this.f6727f) {
                x2 b10 = this.f6733l.b(obj);
                if (!b10.f6745a.isEmpty()) {
                    it2 = b10.f();
                    entry2 = (Map.Entry) it2.next();
                    length2 = this.f6722a.length;
                    for (i12 = 0; i12 < length2; i12 += 3) {
                        int U = U(i12);
                        int i18 = this.f6722a[i12];
                        while (entry2 != null && this.f6733l.a(entry2) <= i18) {
                            this.f6733l.f(x6Var, entry2);
                            entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                        }
                        switch (T(U)) {
                            case 0:
                                if (y(obj, i12)) {
                                    f10 = p6.f(obj, U & 1048575);
                                    x6Var.o(i18, f10);
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (y(obj, i12)) {
                                    g10 = p6.g(obj, U & 1048575);
                                    x6Var.q(i18, g10);
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (y(obj, i12)) {
                                    i13 = p6.i(obj, U & 1048575);
                                    x6Var.h(i18, i13);
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (y(obj, i12)) {
                                    i14 = p6.i(obj, U & 1048575);
                                    x6Var.M(i18, i14);
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (y(obj, i12)) {
                                    h10 = p6.h(obj, U & 1048575);
                                    x6Var.n(i18, h10);
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (y(obj, i12)) {
                                    i15 = p6.i(obj, U & 1048575);
                                    x6Var.u(i18, i15);
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (y(obj, i12)) {
                                    h11 = p6.h(obj, U & 1048575);
                                    x6Var.f(i18, h11);
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (y(obj, i12)) {
                                    B = p6.B(obj, U & 1048575);
                                    x6Var.g(i18, B);
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (!y(obj, i12)) {
                                    break;
                                }
                                E(i18, p6.k(obj, U & 1048575), x6Var);
                                break;
                            case 9:
                                if (!y(obj, i12)) {
                                    break;
                                }
                                x6Var.K(i18, p6.k(obj, U & 1048575), k(i12));
                                break;
                            case 10:
                                if (!y(obj, i12)) {
                                    break;
                                }
                                x6Var.w(i18, (f2) p6.k(obj, U & 1048575));
                                break;
                            case 11:
                                if (y(obj, i12)) {
                                    h12 = p6.h(obj, U & 1048575);
                                    x6Var.x(i18, h12);
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (y(obj, i12)) {
                                    h13 = p6.h(obj, U & 1048575);
                                    x6Var.l(i18, h13);
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (y(obj, i12)) {
                                    h14 = p6.h(obj, U & 1048575);
                                    x6Var.H(i18, h14);
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (y(obj, i12)) {
                                    i16 = p6.i(obj, U & 1048575);
                                    x6Var.B(i18, i16);
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (y(obj, i12)) {
                                    h15 = p6.h(obj, U & 1048575);
                                    x6Var.J(i18, h15);
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (y(obj, i12)) {
                                    i17 = p6.i(obj, U & 1048575);
                                    x6Var.E(i18, i17);
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (!y(obj, i12)) {
                                    break;
                                }
                                x6Var.C(i18, p6.k(obj, U & 1048575), k(i12));
                                break;
                            case 18:
                                p5.g(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 19:
                                p5.k(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 20:
                                p5.n(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 21:
                                p5.v(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 22:
                                p5.m(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 23:
                                p5.j(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 24:
                                p5.i(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 25:
                                p5.e(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 26:
                                p5.t(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var);
                                break;
                            case 27:
                                p5.o(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, k(i12));
                                break;
                            case 28:
                                p5.f(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var);
                                break;
                            case 29:
                                p5.u(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 30:
                                p5.h(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 31:
                                p5.p(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 32:
                                p5.q(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 33:
                                p5.r(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 34:
                                p5.s(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, false);
                                break;
                            case 35:
                                p5.g(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 36:
                                p5.k(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 37:
                                p5.n(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 38:
                                p5.v(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 39:
                                p5.m(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 40:
                                p5.j(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 41:
                                p5.i(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 42:
                                p5.e(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 43:
                                p5.u(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 44:
                                p5.h(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 45:
                                p5.p(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 46:
                                p5.q(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 47:
                                p5.r(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 48:
                                p5.s(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, true);
                                break;
                            case 49:
                                p5.l(this.f6722a[i12], (List) p6.k(obj, U & 1048575), x6Var, k(i12));
                                break;
                            case 50:
                                w(x6Var, i18, p6.k(obj, U & 1048575), i12);
                                break;
                            case 51:
                                if (C(obj, i18, i12)) {
                                    f10 = I(obj, U & 1048575);
                                    x6Var.o(i18, f10);
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (C(obj, i18, i12)) {
                                    g10 = J(obj, U & 1048575);
                                    x6Var.q(i18, g10);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (C(obj, i18, i12)) {
                                    i13 = V(obj, U & 1048575);
                                    x6Var.h(i18, i13);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (C(obj, i18, i12)) {
                                    i14 = V(obj, U & 1048575);
                                    x6Var.M(i18, i14);
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (C(obj, i18, i12)) {
                                    h10 = L(obj, U & 1048575);
                                    x6Var.n(i18, h10);
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (C(obj, i18, i12)) {
                                    i15 = V(obj, U & 1048575);
                                    x6Var.u(i18, i15);
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (C(obj, i18, i12)) {
                                    h11 = L(obj, U & 1048575);
                                    x6Var.f(i18, h11);
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (C(obj, i18, i12)) {
                                    B = D(obj, U & 1048575);
                                    x6Var.g(i18, B);
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (!C(obj, i18, i12)) {
                                    break;
                                }
                                E(i18, p6.k(obj, U & 1048575), x6Var);
                                break;
                            case 60:
                                if (!C(obj, i18, i12)) {
                                    break;
                                }
                                x6Var.K(i18, p6.k(obj, U & 1048575), k(i12));
                                break;
                            case 61:
                                if (!C(obj, i18, i12)) {
                                    break;
                                }
                                x6Var.w(i18, (f2) p6.k(obj, U & 1048575));
                                break;
                            case 62:
                                if (C(obj, i18, i12)) {
                                    h12 = L(obj, U & 1048575);
                                    x6Var.x(i18, h12);
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (C(obj, i18, i12)) {
                                    h13 = L(obj, U & 1048575);
                                    x6Var.l(i18, h13);
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (C(obj, i18, i12)) {
                                    h14 = L(obj, U & 1048575);
                                    x6Var.H(i18, h14);
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (C(obj, i18, i12)) {
                                    i16 = V(obj, U & 1048575);
                                    x6Var.B(i18, i16);
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (C(obj, i18, i12)) {
                                    h15 = L(obj, U & 1048575);
                                    x6Var.J(i18, h15);
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (C(obj, i18, i12)) {
                                    i17 = V(obj, U & 1048575);
                                    x6Var.E(i18, i17);
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (!C(obj, i18, i12)) {
                                    break;
                                }
                                x6Var.C(i18, p6.k(obj, U & 1048575), k(i12));
                                break;
                        }
                    }
                    while (entry2 != null) {
                        this.f6733l.f(x6Var, entry2);
                        entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                    }
                }
            }
            it2 = null;
            entry2 = null;
            length2 = this.f6722a.length;
            while (i12 < length2) {
            }
            while (entry2 != null) {
            }
        } else {
            if (this.f6727f) {
                x2 b11 = this.f6733l.b(obj);
                if (!b11.f6745a.isEmpty()) {
                    it = b11.f();
                    entry = (Map.Entry) it.next();
                    length = this.f6722a.length;
                    Unsafe unsafe = f6721q;
                    int i19 = 1048575;
                    int i20 = 0;
                    for (i10 = 0; i10 < length; i10 += 3) {
                        int U2 = U(i10);
                        int[] iArr = this.f6722a;
                        int i21 = iArr[i10];
                        int T = T(U2);
                        if (T <= 17) {
                            int i22 = iArr[i10 + 2];
                            int i23 = i22 & 1048575;
                            if (i23 != i19) {
                                i20 = unsafe.getInt(obj, i23);
                                i19 = i23;
                            }
                            i11 = 1 << (i22 >>> 20);
                        } else {
                            i11 = 0;
                        }
                        while (entry != null && this.f6733l.a(entry) <= i21) {
                            this.f6733l.f(x6Var, entry);
                            entry = it.hasNext() ? (Map.Entry) it.next() : null;
                        }
                        long j10 = U2 & 1048575;
                        switch (T) {
                            case 0:
                                if ((i11 & i20) != 0) {
                                    x6Var.o(i21, p6.f(obj, j10));
                                    continue;
                                }
                            case 1:
                                if ((i11 & i20) != 0) {
                                    x6Var.q(i21, p6.g(obj, j10));
                                } else {
                                    continue;
                                }
                            case 2:
                                if ((i11 & i20) != 0) {
                                    x6Var.h(i21, unsafe.getLong(obj, j10));
                                } else {
                                    continue;
                                }
                            case 3:
                                if ((i11 & i20) != 0) {
                                    x6Var.M(i21, unsafe.getLong(obj, j10));
                                } else {
                                    continue;
                                }
                            case 4:
                                if ((i11 & i20) != 0) {
                                    x6Var.n(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 5:
                                if ((i11 & i20) != 0) {
                                    x6Var.u(i21, unsafe.getLong(obj, j10));
                                } else {
                                    continue;
                                }
                            case 6:
                                if ((i11 & i20) != 0) {
                                    x6Var.f(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 7:
                                if ((i11 & i20) != 0) {
                                    x6Var.g(i21, p6.B(obj, j10));
                                } else {
                                    continue;
                                }
                            case 8:
                                if ((i11 & i20) != 0) {
                                    E(i21, unsafe.getObject(obj, j10), x6Var);
                                } else {
                                    continue;
                                }
                            case 9:
                                if ((i11 & i20) != 0) {
                                    x6Var.K(i21, unsafe.getObject(obj, j10), k(i10));
                                } else {
                                    continue;
                                }
                            case 10:
                                if ((i11 & i20) != 0) {
                                    x6Var.w(i21, (f2) unsafe.getObject(obj, j10));
                                } else {
                                    continue;
                                }
                            case 11:
                                if ((i11 & i20) != 0) {
                                    x6Var.x(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 12:
                                if ((i11 & i20) != 0) {
                                    x6Var.l(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 13:
                                if ((i11 & i20) != 0) {
                                    x6Var.H(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 14:
                                if ((i11 & i20) != 0) {
                                    x6Var.B(i21, unsafe.getLong(obj, j10));
                                } else {
                                    continue;
                                }
                            case 15:
                                if ((i11 & i20) != 0) {
                                    x6Var.J(i21, unsafe.getInt(obj, j10));
                                } else {
                                    continue;
                                }
                            case 16:
                                if ((i11 & i20) != 0) {
                                    x6Var.E(i21, unsafe.getLong(obj, j10));
                                } else {
                                    continue;
                                }
                            case 17:
                                if ((i11 & i20) != 0) {
                                    x6Var.C(i21, unsafe.getObject(obj, j10), k(i10));
                                } else {
                                    continue;
                                }
                            case 18:
                                p5.g(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 19:
                                p5.k(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 20:
                                p5.n(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 21:
                                p5.v(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 22:
                                p5.m(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 23:
                                p5.j(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 24:
                                p5.i(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 25:
                                p5.e(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 26:
                                p5.t(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var);
                                break;
                            case 27:
                                p5.o(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, k(i10));
                                break;
                            case 28:
                                p5.f(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var);
                                break;
                            case 29:
                                p5.u(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 30:
                                p5.h(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 31:
                                p5.p(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 32:
                                p5.q(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 33:
                                p5.r(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 34:
                                p5.s(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, false);
                                break;
                            case 35:
                                p5.g(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 36:
                                p5.k(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 37:
                                p5.n(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 38:
                                p5.v(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 39:
                                p5.m(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 40:
                                p5.j(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 41:
                                p5.i(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 42:
                                p5.e(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 43:
                                p5.u(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 44:
                                p5.h(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 45:
                                p5.p(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 46:
                                p5.q(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 47:
                                p5.r(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 48:
                                p5.s(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, true);
                                break;
                            case 49:
                                p5.l(this.f6722a[i10], (List) unsafe.getObject(obj, j10), x6Var, k(i10));
                                break;
                            case 50:
                                w(x6Var, i21, unsafe.getObject(obj, j10), i10);
                                break;
                            case 51:
                                if (C(obj, i21, i10)) {
                                    x6Var.o(i21, I(obj, j10));
                                }
                                break;
                            case 52:
                                if (C(obj, i21, i10)) {
                                    x6Var.q(i21, J(obj, j10));
                                }
                                break;
                            case 53:
                                if (C(obj, i21, i10)) {
                                    x6Var.h(i21, V(obj, j10));
                                }
                                break;
                            case 54:
                                if (C(obj, i21, i10)) {
                                    x6Var.M(i21, V(obj, j10));
                                }
                                break;
                            case 55:
                                if (C(obj, i21, i10)) {
                                    x6Var.n(i21, L(obj, j10));
                                }
                                break;
                            case 56:
                                if (C(obj, i21, i10)) {
                                    x6Var.u(i21, V(obj, j10));
                                }
                                break;
                            case 57:
                                if (C(obj, i21, i10)) {
                                    x6Var.f(i21, L(obj, j10));
                                }
                                break;
                            case 58:
                                if (C(obj, i21, i10)) {
                                    x6Var.g(i21, D(obj, j10));
                                }
                                break;
                            case 59:
                                if (C(obj, i21, i10)) {
                                    E(i21, unsafe.getObject(obj, j10), x6Var);
                                }
                                break;
                            case 60:
                                if (C(obj, i21, i10)) {
                                    x6Var.K(i21, unsafe.getObject(obj, j10), k(i10));
                                }
                                break;
                            case 61:
                                if (C(obj, i21, i10)) {
                                    x6Var.w(i21, (f2) unsafe.getObject(obj, j10));
                                }
                                break;
                            case 62:
                                if (C(obj, i21, i10)) {
                                    x6Var.x(i21, L(obj, j10));
                                }
                                break;
                            case 63:
                                if (C(obj, i21, i10)) {
                                    x6Var.l(i21, L(obj, j10));
                                }
                                break;
                            case 64:
                                if (C(obj, i21, i10)) {
                                    x6Var.H(i21, L(obj, j10));
                                }
                                break;
                            case 65:
                                if (C(obj, i21, i10)) {
                                    x6Var.B(i21, V(obj, j10));
                                }
                                break;
                            case 66:
                                if (C(obj, i21, i10)) {
                                    x6Var.J(i21, L(obj, j10));
                                }
                                break;
                            case 67:
                                if (C(obj, i21, i10)) {
                                    x6Var.E(i21, V(obj, j10));
                                }
                                break;
                            case 68:
                                if (C(obj, i21, i10)) {
                                    x6Var.C(i21, unsafe.getObject(obj, j10), k(i10));
                                }
                                break;
                        }
                    }
                    while (entry != null) {
                        this.f6733l.f(x6Var, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                }
            }
            it = null;
            entry = null;
            length = this.f6722a.length;
            Unsafe unsafe2 = f6721q;
            int i192 = 1048575;
            int i202 = 0;
            while (i10 < length) {
            }
            while (entry != null) {
            }
        }
        e6 e6Var = this.f6732k;
        e6Var.j(e6Var.d(obj), x6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02ab, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02d8, code lost:
        if (r0 != r15) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02fa, code lost:
        if (r0 != r15) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0295, code lost:
        if (r0 != r5) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0297, code lost:
        r15 = r28;
        r14 = r29;
        r12 = r30;
        r13 = r32;
        r11 = r33;
        r1 = r19;
        r2 = r22;
        r6 = r25;
        r7 = r26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, byte[] bArr, int i10, int i11, r1 r1Var) {
        byte b10;
        int i12;
        int i13;
        int i14;
        Unsafe unsafe;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        w4<T> w4Var = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i22 = i11;
        r1 r1Var2 = r1Var;
        v6 v6Var = v6.zza;
        int i23 = -1;
        if (w4Var.f6734m - 1 == 0) {
            F(obj, bArr, i10, i11, 0, r1Var);
            return;
        }
        p(obj);
        Unsafe unsafe2 = f6721q;
        int i24 = 1048575;
        int i25 = i10;
        int i26 = -1;
        int i27 = 0;
        int i28 = 0;
        int i29 = 1048575;
        while (i25 < i22) {
            int i30 = i25 + 1;
            byte b11 = bArr2[i25];
            if (b11 < 0) {
                i12 = s1.k(b11, bArr2, i30, r1Var2);
                b10 = r1Var2.f6652a;
            } else {
                b10 = b11;
                i12 = i30;
            }
            int i31 = b10 >>> 3;
            int Q = i31 > i26 ? w4Var.Q(i31, i27 / 3) : w4Var.P(i31);
            if (Q == i23) {
                i13 = i12;
                i14 = i31;
                unsafe = unsafe2;
                i15 = 0;
            } else {
                int i32 = b10 & 7;
                int[] iArr = w4Var.f6722a;
                int i33 = iArr[Q + 1];
                int T = T(i33);
                long j10 = i33 & i24;
                if (T <= 17) {
                    int i34 = iArr[Q + 2];
                    int i35 = 1 << (i34 >>> 20);
                    int i36 = i34 & 1048575;
                    if (i36 != i29) {
                        if (i29 != 1048575) {
                            unsafe2.putInt(obj2, i29, i28);
                        }
                        if (i36 != 1048575) {
                            i28 = unsafe2.getInt(obj2, i36);
                        }
                        i29 = i36;
                    }
                    switch (T) {
                        case 0:
                            i19 = i12;
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 1) {
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                p6.t(obj2, j10, Double.longBitsToDouble(s1.q(bArr2, i19)));
                                i25 = i19 + 8;
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 1:
                            i19 = i12;
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 5) {
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                p6.u(obj2, j10, Float.intBitsToFloat(s1.b(bArr2, i19)));
                                i25 = i19 + 4;
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 2:
                        case 3:
                            i19 = i12;
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 0) {
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                int m10 = s1.m(bArr2, i19, r1Var2);
                                unsafe2.putLong(obj, j10, r1Var2.f6653b);
                                i28 |= i35;
                                i27 = i20;
                                i25 = m10;
                                break;
                            }
                        case 4:
                        case 11:
                            i19 = i12;
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 0) {
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = s1.j(bArr2, i19, r1Var2);
                                i21 = r1Var2.f6652a;
                                unsafe2.putInt(obj2, j10, i21);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 5:
                        case 14:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 1) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                unsafe2.putLong(obj, j10, s1.q(bArr2, i12));
                                i25 = i12 + 8;
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 6:
                        case 13:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 5) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                unsafe2.putInt(obj2, j10, s1.b(bArr2, i12));
                                i25 = i12 + 4;
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 7:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 0) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = s1.m(bArr2, i12, r1Var2);
                                p6.r(obj2, j10, r1Var2.f6653b != 0);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 8:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 2) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = (i33 & 536870912) == 0 ? s1.g(bArr2, i12, r1Var2) : s1.h(bArr2, i12, r1Var2);
                                unsafe2.putObject(obj2, j10, r1Var2.f6654c);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 9:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 2) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                Object m11 = w4Var.m(obj2, i20);
                                i25 = s1.o(m11, w4Var.k(i20), bArr, i12, i11, r1Var);
                                w4Var.u(obj2, i20, m11);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 10:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 2) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = s1.a(bArr2, i12, r1Var2);
                                unsafe2.putObject(obj2, j10, r1Var2.f6654c);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 12:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 0) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = s1.j(bArr2, i12, r1Var2);
                                i21 = r1Var2.f6652a;
                                unsafe2.putInt(obj2, j10, i21);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 15:
                            i20 = Q;
                            i14 = i31;
                            if (i32 != 0) {
                                i19 = i12;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                i25 = s1.j(bArr2, i12, r1Var2);
                                i21 = j2.a(r1Var2.f6652a);
                                unsafe2.putInt(obj2, j10, i21);
                                i28 |= i35;
                                i27 = i20;
                                break;
                            }
                        case 16:
                            if (i32 != 0) {
                                i14 = i31;
                                i19 = i12;
                                i20 = Q;
                                i13 = i19;
                                unsafe = unsafe2;
                                i15 = i20;
                                break;
                            } else {
                                int m12 = s1.m(bArr2, i12, r1Var2);
                                i14 = i31;
                                unsafe2.putLong(obj, j10, j2.b(r1Var2.f6653b));
                                i28 |= i35;
                                i27 = Q;
                                i25 = m12;
                                break;
                            }
                        default:
                            i19 = i12;
                            i20 = Q;
                            i14 = i31;
                            i13 = i19;
                            unsafe = unsafe2;
                            i15 = i20;
                            break;
                    }
                    i26 = i14;
                    i24 = 1048575;
                    i23 = -1;
                    i22 = i11;
                } else {
                    i14 = i31;
                    int i37 = i12;
                    if (T != 27) {
                        i15 = Q;
                        if (T <= 49) {
                            i17 = i28;
                            i18 = i29;
                            unsafe = unsafe2;
                            i25 = O(obj, bArr, i37, i11, b10, i14, i32, i15, i33, T, j10, r1Var);
                        } else {
                            i16 = i37;
                            i17 = i28;
                            i18 = i29;
                            unsafe = unsafe2;
                            if (T != 50) {
                                i25 = N(obj, bArr, i16, i11, b10, i14, i32, i33, T, j10, i15, r1Var);
                            } else if (i32 == 2) {
                                i25 = M(obj, bArr, i16, i11, i15, j10, r1Var);
                            }
                        }
                        i24 = 1048575;
                        i23 = -1;
                    } else if (i32 == 2) {
                        p3 p3Var = (p3) unsafe2.getObject(obj2, j10);
                        if (!p3Var.a()) {
                            int size = p3Var.size();
                            p3Var = p3Var.e(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj2, j10, p3Var);
                        }
                        i25 = s1.e(w4Var.k(Q), b10, bArr, i37, i11, p3Var, r1Var);
                        i22 = i11;
                        i28 = i28;
                        i26 = i14;
                        i27 = Q;
                        i24 = 1048575;
                        i23 = -1;
                    } else {
                        i15 = Q;
                        i16 = i37;
                        i17 = i28;
                        i18 = i29;
                        unsafe = unsafe2;
                    }
                    i13 = i16;
                    i28 = i17;
                    i29 = i18;
                }
            }
            i25 = s1.i(b10, bArr, i13, i11, G(obj), r1Var);
            w4Var = this;
            obj2 = obj;
            bArr2 = bArr;
            i22 = i11;
            r1Var2 = r1Var;
            i26 = i14;
            i27 = i15;
            unsafe2 = unsafe;
            i24 = 1048575;
            i23 = -1;
        }
        int i38 = i28;
        Unsafe unsafe3 = unsafe2;
        if (i29 != 1048575) {
            unsafe3.putInt(obj, i29, i38);
        }
        if (i25 != i11) {
            throw s3.e();
        }
    }
}
