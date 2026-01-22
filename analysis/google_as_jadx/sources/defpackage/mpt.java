package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentMap;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: mpt  reason: default package */
/* loaded from: classes.dex */
public final class mpt {
    public static final mpt a = new mpt();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final mpd c = new mpd();

    private mpt() {
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mpz a(Class cls) {
        mic micVar;
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        char charAt2;
        int i11;
        char charAt3;
        int i12;
        char charAt4;
        int i13;
        char charAt5;
        int i14;
        char charAt6;
        int i15;
        char charAt7;
        int i16;
        char charAt8;
        int i17;
        char charAt9;
        int i18;
        mic micVar2;
        int i19;
        int i20;
        int i21;
        mpv mpvVar;
        String str;
        int objectFieldOffset;
        int i22;
        int i23;
        Class<?> cls2;
        String str2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Field f;
        int i29;
        char charAt10;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        Object obj;
        Field f2;
        Object obj2;
        Field f3;
        int i37;
        char charAt11;
        int i38;
        char charAt12;
        int i39;
        char charAt13;
        int i40;
        char charAt14;
        mop.c(cls);
        mpn mpnVar = (mpz) this.b.get(cls);
        if (mpnVar == null) {
            mpd mpdVar = this.c;
            mqi mqiVar = mqa.a;
            mnz.class.isAssignableFrom(cls);
            mph a2 = mpdVar.a.a(cls);
            if (a2.b()) {
                mqi mqiVar2 = mqa.a;
                mic micVar3 = mnm.a;
                mpnVar = new mpo(mqiVar2, a2.a());
            } else {
                int i41 = mpq.a;
                int i42 = moz.a;
                mqi mqiVar3 = mqa.a;
                if (a2.c() - 1 != 1) {
                    micVar = mnm.a;
                } else {
                    micVar = null;
                }
                boolean z = a2 instanceof mpv;
                int i43 = mpg.a;
                int[] iArr2 = mpn.a;
                if (z) {
                    mpv mpvVar2 = (mpv) a2;
                    String str3 = mpvVar2.b;
                    int length = str3.length();
                    int i44 = 0;
                    if (str3.charAt(0) >= 55296) {
                        int i45 = 1;
                        while (true) {
                            i = i45 + 1;
                            if (str3.charAt(i45) < 55296) {
                                break;
                            }
                            i45 = i;
                        }
                    } else {
                        i = 1;
                    }
                    int i46 = i + 1;
                    int charAt15 = str3.charAt(i);
                    if (charAt15 >= 55296) {
                        int i47 = charAt15 & 8191;
                        int i48 = 13;
                        while (true) {
                            i40 = i46 + 1;
                            charAt14 = str3.charAt(i46);
                            if (charAt14 < 55296) {
                                break;
                            }
                            i47 |= (charAt14 & 8191) << i48;
                            i48 += 13;
                            i46 = i40;
                        }
                        charAt15 = i47 | (charAt14 << i48);
                        i46 = i40;
                    }
                    if (charAt15 == 0) {
                        i7 = 0;
                        i9 = 0;
                        i6 = 0;
                        charAt = 0;
                        i5 = 0;
                        iArr = mpn.a;
                        i8 = 0;
                    } else {
                        int i49 = i46 + 1;
                        int charAt16 = str3.charAt(i46);
                        if (charAt16 >= 55296) {
                            int i50 = charAt16 & 8191;
                            int i51 = 13;
                            while (true) {
                                i17 = i49 + 1;
                                charAt9 = str3.charAt(i49);
                                if (charAt9 < 55296) {
                                    break;
                                }
                                i50 |= (charAt9 & 8191) << i51;
                                i51 += 13;
                                i49 = i17;
                            }
                            charAt16 = i50 | (charAt9 << i51);
                            i49 = i17;
                        }
                        int i52 = i49 + 1;
                        int charAt17 = str3.charAt(i49);
                        if (charAt17 >= 55296) {
                            int i53 = charAt17 & 8191;
                            int i54 = 13;
                            while (true) {
                                i16 = i52 + 1;
                                charAt8 = str3.charAt(i52);
                                if (charAt8 < 55296) {
                                    break;
                                }
                                i53 |= (charAt8 & 8191) << i54;
                                i54 += 13;
                                i52 = i16;
                            }
                            charAt17 = i53 | (charAt8 << i54);
                            i52 = i16;
                        }
                        int i55 = i52 + 1;
                        int charAt18 = str3.charAt(i52);
                        if (charAt18 >= 55296) {
                            int i56 = charAt18 & 8191;
                            int i57 = 13;
                            while (true) {
                                i15 = i55 + 1;
                                charAt7 = str3.charAt(i55);
                                if (charAt7 < 55296) {
                                    break;
                                }
                                i56 |= (charAt7 & 8191) << i57;
                                i57 += 13;
                                i55 = i15;
                            }
                            charAt18 = i56 | (charAt7 << i57);
                            i55 = i15;
                        }
                        int i58 = i55 + 1;
                        int charAt19 = str3.charAt(i55);
                        if (charAt19 >= 55296) {
                            int i59 = charAt19 & 8191;
                            int i60 = 13;
                            while (true) {
                                i14 = i58 + 1;
                                charAt6 = str3.charAt(i58);
                                if (charAt6 < 55296) {
                                    break;
                                }
                                i59 |= (charAt6 & 8191) << i60;
                                i60 += 13;
                                i58 = i14;
                            }
                            charAt19 = i59 | (charAt6 << i60);
                            i58 = i14;
                        }
                        int i61 = i58 + 1;
                        charAt = str3.charAt(i58);
                        if (charAt >= 55296) {
                            int i62 = charAt & 8191;
                            int i63 = i61;
                            int i64 = 13;
                            while (true) {
                                i13 = i63 + 1;
                                charAt5 = str3.charAt(i63);
                                if (charAt5 < 55296) {
                                    break;
                                }
                                i62 |= (charAt5 & 8191) << i64;
                                i64 += 13;
                                i63 = i13;
                            }
                            charAt = i62 | (charAt5 << i64);
                            i2 = i13;
                        } else {
                            i2 = i61;
                        }
                        int i65 = i2 + 1;
                        i44 = str3.charAt(i2);
                        if (i44 >= 55296) {
                            int i66 = i44 & 8191;
                            int i67 = i65;
                            int i68 = 13;
                            while (true) {
                                i12 = i67 + 1;
                                charAt4 = str3.charAt(i67);
                                if (charAt4 < 55296) {
                                    break;
                                }
                                i66 |= (charAt4 & 8191) << i68;
                                i68 += 13;
                                i67 = i12;
                            }
                            i44 = i66 | (charAt4 << i68);
                            i3 = i12;
                        } else {
                            i3 = i65;
                        }
                        int i69 = i3 + 1;
                        int charAt20 = str3.charAt(i3);
                        if (charAt20 >= 55296) {
                            int i70 = charAt20 & 8191;
                            int i71 = i69;
                            int i72 = 13;
                            while (true) {
                                i11 = i71 + 1;
                                charAt3 = str3.charAt(i71);
                                if (charAt3 < 55296) {
                                    break;
                                }
                                i70 |= (charAt3 & 8191) << i72;
                                i72 += 13;
                                i71 = i11;
                            }
                            charAt20 = i70 | (charAt3 << i72);
                            i4 = i11;
                        } else {
                            i4 = i69;
                        }
                        int i73 = i4 + 1;
                        int charAt21 = str3.charAt(i4);
                        if (charAt21 >= 55296) {
                            int i74 = charAt21 & 8191;
                            int i75 = i73;
                            int i76 = 13;
                            while (true) {
                                i10 = i75 + 1;
                                charAt2 = str3.charAt(i75);
                                i5 = charAt18;
                                if (charAt2 < 55296) {
                                    break;
                                }
                                i74 |= (charAt2 & 8191) << i76;
                                i76 += 13;
                                i75 = i10;
                                charAt18 = i5;
                            }
                            charAt21 = i74 | (charAt2 << i76);
                            i73 = i10;
                        } else {
                            i5 = charAt18;
                        }
                        int i77 = charAt21 + i44 + charAt20;
                        i6 = charAt21;
                        i7 = charAt16;
                        i8 = charAt16 + charAt16 + charAt17;
                        i46 = i73;
                        iArr = new int[i77];
                        i9 = charAt19;
                    }
                    Object[] objArr = mpvVar2.c;
                    int i78 = i46;
                    mpk mpkVar = mpvVar2.a;
                    int i79 = i8;
                    Unsafe unsafe = mpn.b;
                    Class<?> cls3 = mpkVar.getClass();
                    int i80 = i6 + i44;
                    int i81 = charAt + charAt;
                    int[] iArr3 = new int[charAt * 3];
                    Object[] objArr2 = new Object[i81];
                    int i82 = i6;
                    int i83 = i78;
                    int i84 = i80;
                    int i85 = 0;
                    int i86 = 0;
                    while (i83 < length) {
                        int i87 = i83 + 1;
                        int charAt22 = str3.charAt(i83);
                        int i88 = length;
                        if (charAt22 >= 55296) {
                            int i89 = charAt22 & 8191;
                            int i90 = i87;
                            int i91 = 13;
                            while (true) {
                                i39 = i90 + 1;
                                charAt13 = str3.charAt(i90);
                                if (charAt13 < 55296) {
                                    break;
                                }
                                i89 |= (charAt13 & 8191) << i91;
                                i91 += 13;
                                i90 = i39;
                            }
                            charAt22 = i89 | (charAt13 << i91);
                            i18 = i39;
                        } else {
                            i18 = i87;
                        }
                        int i92 = i18 + 1;
                        int charAt23 = str3.charAt(i18);
                        if (charAt23 >= 55296) {
                            int i93 = charAt23 & 8191;
                            int i94 = i92;
                            int i95 = 13;
                            while (true) {
                                i38 = i94 + 1;
                                charAt12 = str3.charAt(i94);
                                micVar2 = micVar;
                                if (charAt12 < 55296) {
                                    break;
                                }
                                i93 |= (charAt12 & 8191) << i95;
                                i95 += 13;
                                i94 = i38;
                                micVar = micVar2;
                            }
                            charAt23 = i93 | (charAt12 << i95);
                            i19 = i38;
                        } else {
                            micVar2 = micVar;
                            i19 = i92;
                        }
                        if ((charAt23 & 1024) != 0) {
                            iArr[i85] = i86;
                            i85++;
                        }
                        int i96 = charAt23 & 255;
                        mqi mqiVar4 = mqiVar3;
                        int i97 = charAt23 & 2048;
                        int i98 = i6;
                        if (i96 >= 51) {
                            int i99 = i19 + 1;
                            int charAt24 = str3.charAt(i19);
                            if (charAt24 >= 55296) {
                                int i100 = charAt24 & 8191;
                                int i101 = i99;
                                int i102 = 13;
                                while (true) {
                                    i37 = i101 + 1;
                                    charAt11 = str3.charAt(i101);
                                    i21 = i9;
                                    if (charAt11 < 55296) {
                                        break;
                                    }
                                    i100 |= (charAt11 & 8191) << i102;
                                    i102 += 13;
                                    i101 = i37;
                                    i9 = i21;
                                }
                                charAt24 = i100 | (charAt11 << i102);
                                i35 = i37;
                            } else {
                                i21 = i9;
                                i35 = i99;
                            }
                            int i103 = i96 - 51;
                            int i104 = i35;
                            if (i103 != 9 && i103 != 17) {
                                if (i103 == 12) {
                                    if (mpvVar2.c() != 1 && i97 == 0) {
                                        i97 = 0;
                                    } else {
                                        i36 = i79 + 1;
                                        int i105 = i86 / 3;
                                        objArr2[i105 + i105 + 1] = objArr[i79];
                                    }
                                }
                                int i106 = charAt24 + charAt24;
                                obj = objArr[i106];
                                if (!(obj instanceof Field)) {
                                    f2 = (Field) obj;
                                } else {
                                    f2 = mpn.f(cls3, (String) obj);
                                    objArr[i106] = f2;
                                }
                                int i107 = charAt23;
                                i20 = charAt22;
                                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(f2);
                                int i108 = i106 + 1;
                                obj2 = objArr[i108];
                                if (!(obj2 instanceof Field)) {
                                    f3 = (Field) obj2;
                                } else {
                                    f3 = mpn.f(cls3, (String) obj2);
                                    objArr[i108] = f3;
                                }
                                i27 = (int) unsafe.objectFieldOffset(f3);
                                mpvVar = mpvVar2;
                                str2 = str3;
                                i28 = objectFieldOffset2;
                                cls2 = cls3;
                                i23 = i79;
                                i25 = i104;
                                i22 = i107;
                                i26 = 0;
                            } else {
                                i36 = i79 + 1;
                                int i109 = i86 / 3;
                                objArr2[i109 + i109 + 1] = objArr[i79];
                            }
                            i79 = i36;
                            int i1062 = charAt24 + charAt24;
                            obj = objArr[i1062];
                            if (!(obj instanceof Field)) {
                            }
                            int i1072 = charAt23;
                            i20 = charAt22;
                            int objectFieldOffset22 = (int) unsafe.objectFieldOffset(f2);
                            int i1082 = i1062 + 1;
                            obj2 = objArr[i1082];
                            if (!(obj2 instanceof Field)) {
                            }
                            i27 = (int) unsafe.objectFieldOffset(f3);
                            mpvVar = mpvVar2;
                            str2 = str3;
                            i28 = objectFieldOffset22;
                            cls2 = cls3;
                            i23 = i79;
                            i25 = i104;
                            i22 = i1072;
                            i26 = 0;
                        } else {
                            int i110 = charAt23;
                            i20 = charAt22;
                            i21 = i9;
                            int i111 = i79 + 1;
                            Field f4 = mpn.f(cls3, (String) objArr[i79]);
                            if (i96 != 9 && i96 != 17) {
                                if (i96 != 27) {
                                    if (i96 == 49) {
                                        i31 = i79 + 2;
                                        mpvVar = mpvVar2;
                                        i30 = 1;
                                    } else {
                                        if (i96 != 12 && i96 != 30 && i96 != 44) {
                                            if (i96 == 50) {
                                                int i112 = i79 + 2;
                                                int i113 = i82 + 1;
                                                iArr[i82] = i86;
                                                int i114 = i86 / 3;
                                                int i115 = i114 + i114;
                                                objArr2[i115] = objArr[i111];
                                                if (i97 != 0) {
                                                    i111 = i79 + 3;
                                                    objArr2[i115 + 1] = objArr[i112];
                                                    str = str3;
                                                    i82 = i113;
                                                    mpvVar = mpvVar2;
                                                } else {
                                                    i111 = i112;
                                                    i82 = i113;
                                                    i97 = 0;
                                                    mpvVar = mpvVar2;
                                                }
                                            } else {
                                                mpvVar = mpvVar2;
                                            }
                                        } else {
                                            mpvVar = mpvVar2;
                                            if (mpvVar2.c() != 1 && i97 == 0) {
                                                str = str3;
                                                i97 = 0;
                                            } else {
                                                i31 = i79 + 2;
                                                int i116 = i86 / 3;
                                                objArr2[i116 + i116 + 1] = objArr[i111];
                                                str = str3;
                                                i111 = i31;
                                            }
                                        }
                                        objectFieldOffset = (int) unsafe.objectFieldOffset(f4);
                                        i22 = i110;
                                        if ((i22 & 4096) == 0 && i96 <= 17) {
                                            int i117 = i19 + 1;
                                            int charAt25 = str.charAt(i19);
                                            i23 = i111;
                                            if (charAt25 >= 55296) {
                                                int i118 = charAt25 & 8191;
                                                int i119 = 13;
                                                while (true) {
                                                    i29 = i117 + 1;
                                                    charAt10 = str.charAt(i117);
                                                    if (charAt10 < 55296) {
                                                        break;
                                                    }
                                                    i118 |= (charAt10 & 8191) << i119;
                                                    i119 += 13;
                                                    i117 = i29;
                                                }
                                                charAt25 = i118 | (charAt10 << i119);
                                                i117 = i29;
                                            }
                                            int i120 = i7 + i7 + (charAt25 / 32);
                                            Object obj3 = objArr[i120];
                                            i25 = i117;
                                            if (obj3 instanceof Field) {
                                                f = (Field) obj3;
                                            } else {
                                                f = mpn.f(cls3, (String) obj3);
                                                objArr[i120] = f;
                                            }
                                            cls2 = cls3;
                                            str2 = str;
                                            i24 = (int) unsafe.objectFieldOffset(f);
                                            i26 = charAt25 % 32;
                                        } else {
                                            i23 = i111;
                                            cls2 = cls3;
                                            str2 = str;
                                            i24 = 1048575;
                                            i25 = i19;
                                            i26 = 0;
                                        }
                                        if (i96 >= 18 && i96 <= 49) {
                                            iArr[i84] = objectFieldOffset;
                                            i84++;
                                        }
                                        i27 = i24;
                                        i28 = objectFieldOffset;
                                    }
                                } else {
                                    mpvVar = mpvVar2;
                                    i30 = 1;
                                    i31 = i79 + 2;
                                }
                                int i121 = i86 / 3;
                                objArr2[i121 + i121 + i30] = objArr[i111];
                                str = str3;
                                i111 = i31;
                                objectFieldOffset = (int) unsafe.objectFieldOffset(f4);
                                i22 = i110;
                                if ((i22 & 4096) == 0) {
                                }
                                i23 = i111;
                                cls2 = cls3;
                                str2 = str;
                                i24 = 1048575;
                                i25 = i19;
                                i26 = 0;
                                if (i96 >= 18) {
                                    iArr[i84] = objectFieldOffset;
                                    i84++;
                                }
                                i27 = i24;
                                i28 = objectFieldOffset;
                            } else {
                                mpvVar = mpvVar2;
                                int i122 = i86 / 3;
                                objArr2[i122 + i122 + 1] = f4.getType();
                            }
                            str = str3;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(f4);
                            i22 = i110;
                            if ((i22 & 4096) == 0) {
                            }
                            i23 = i111;
                            cls2 = cls3;
                            str2 = str;
                            i24 = 1048575;
                            i25 = i19;
                            i26 = 0;
                            if (i96 >= 18) {
                            }
                            i27 = i24;
                            i28 = objectFieldOffset;
                        }
                        int i123 = i86 + 1;
                        iArr3[i86] = i20;
                        int i124 = i86 + 2;
                        if ((i22 & 512) != 0) {
                            i32 = 536870912;
                        } else {
                            i32 = 0;
                        }
                        if ((i22 & 256) != 0) {
                            i33 = 268435456;
                        } else {
                            i33 = 0;
                        }
                        if (i97 != 0) {
                            i34 = Integer.MIN_VALUE;
                        } else {
                            i34 = 0;
                        }
                        iArr3[i123] = i28 | i33 | i32 | i34 | (i96 << 20);
                        i86 += 3;
                        iArr3[i124] = (i26 << 20) | i27;
                        cls3 = cls2;
                        str3 = str2;
                        i83 = i25;
                        mqiVar3 = mqiVar4;
                        length = i88;
                        i6 = i98;
                        micVar = micVar2;
                        mpvVar2 = mpvVar;
                        i79 = i23;
                        i9 = i21;
                    }
                    mpnVar = new mpn(iArr3, objArr2, i5, i9, mpvVar2.a, iArr, i6, i80, mqiVar3, micVar);
                } else {
                    mqf mqfVar = (mqf) a2;
                    throw null;
                }
            }
            mop.c(cls);
            mpz mpzVar = (mpz) this.b.putIfAbsent(cls, mpnVar);
            if (mpzVar != null) {
                return mpzVar;
            }
        }
        return mpnVar;
    }

    public final mpz b(Object obj) {
        return a(obj.getClass());
    }
}
