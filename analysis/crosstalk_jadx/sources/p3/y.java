package p3;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y extends q {

    /* renamed from: k  reason: collision with root package name */
    static final q f12590k = new y(null, new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    private final transient Object f12591h;

    /* renamed from: i  reason: collision with root package name */
    final transient Object[] f12592i;

    /* renamed from: j  reason: collision with root package name */
    private final transient int f12593j;

    private y(Object obj, Object[] objArr, int i10) {
        this.f12591h = obj;
        this.f12592i = objArr;
        this.f12593j = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static y g(int i10, Object[] objArr, p pVar) {
        short[] sArr;
        char c10;
        char c11;
        Object obj;
        Object[] objArr2;
        boolean z9;
        int i11 = i10;
        Object[] objArr3 = objArr;
        if (i11 == 0) {
            return (y) f12590k;
        }
        Object obj2 = null;
        int i12 = 1;
        if (i11 == 1) {
            Object obj3 = objArr3[0];
            obj3.getClass();
            Object obj4 = objArr3[1];
            obj4.getClass();
            g.a(obj3, obj4);
            return new y(null, objArr3, 1);
        }
        d.b(i11, objArr3.length >> 1, "index");
        int max = Math.max(i11, 2);
        int i13 = 1073741824;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            i13 = highestOneBit + highestOneBit;
            while (i13 * 0.7d < max) {
                i13 += i13;
            }
        } else if (max >= 1073741824) {
            throw new IllegalArgumentException("collection too large");
        }
        if (i11 == 1) {
            Object obj5 = objArr3[0];
            obj5.getClass();
            Object obj6 = objArr3[1];
            obj6.getClass();
            g.a(obj5, obj6);
        } else {
            int i14 = i13 - 1;
            char c12 = 65535;
            if (i13 <= 128) {
                byte[] bArr = new byte[i13];
                Arrays.fill(bArr, (byte) -1);
                int i15 = 0;
                int i16 = 0;
                while (i15 < i11) {
                    int i17 = i16 + i16;
                    int i18 = i15 + i15;
                    Object obj7 = objArr3[i18];
                    obj7.getClass();
                    Object obj8 = objArr3[i18 ^ i12];
                    obj8.getClass();
                    g.a(obj7, obj8);
                    int a10 = i.a(obj7.hashCode());
                    while (true) {
                        int i19 = a10 & i14;
                        int i20 = bArr[i19] & 255;
                        if (i20 == 255) {
                            bArr[i19] = (byte) i17;
                            if (i16 < i15) {
                                objArr3[i17] = obj7;
                                objArr3[i17 ^ 1] = obj8;
                            }
                            i16++;
                        } else if (obj7.equals(objArr3[i20])) {
                            int i21 = i20 ^ 1;
                            Object obj9 = objArr3[i21];
                            obj9.getClass();
                            o oVar = new o(obj7, obj8, obj9);
                            objArr3[i21] = obj8;
                            obj2 = oVar;
                            break;
                        } else {
                            a10 = i19 + 1;
                        }
                    }
                    i15++;
                    i12 = 1;
                }
                if (i16 == i11) {
                    obj2 = bArr;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i16), obj2};
                }
            } else if (i13 <= 32768) {
                sArr = new short[i13];
                Arrays.fill(sArr, (short) -1);
                int i22 = 0;
                for (int i23 = 0; i23 < i11; i23++) {
                    int i24 = i22 + i22;
                    int i25 = i23 + i23;
                    Object obj10 = objArr3[i25];
                    obj10.getClass();
                    Object obj11 = objArr3[i25 ^ 1];
                    obj11.getClass();
                    g.a(obj10, obj11);
                    int a11 = i.a(obj10.hashCode());
                    while (true) {
                        int i26 = a11 & i14;
                        char c13 = (char) sArr[i26];
                        if (c13 == 65535) {
                            sArr[i26] = (short) i24;
                            if (i22 < i23) {
                                objArr3[i24] = obj10;
                                objArr3[i24 ^ 1] = obj11;
                            }
                            i22++;
                        } else if (obj10.equals(objArr3[c13])) {
                            int i27 = c13 ^ 1;
                            Object obj12 = objArr3[i27];
                            obj12.getClass();
                            o oVar2 = new o(obj10, obj11, obj12);
                            objArr3[i27] = obj11;
                            obj2 = oVar2;
                            break;
                        } else {
                            a11 = i26 + 1;
                        }
                    }
                }
                if (i22 != i11) {
                    c11 = 2;
                    objArr2 = new Object[]{sArr, Integer.valueOf(i22), obj2};
                    c10 = 1;
                    obj = objArr2;
                    z9 = obj instanceof Object[];
                    Object obj13 = obj;
                    if (z9) {
                        Object[] objArr4 = (Object[]) obj;
                        o oVar3 = (o) objArr4[c11];
                        if (pVar == null) {
                            throw oVar3.a();
                        }
                        pVar.f12564c = oVar3;
                        Object obj14 = objArr4[0];
                        int intValue = ((Integer) objArr4[c10]).intValue();
                        objArr3 = Arrays.copyOf(objArr3, intValue + intValue);
                        obj13 = obj14;
                        i11 = intValue;
                    }
                    return new y(obj13, objArr3, i11);
                }
            } else {
                int i28 = 1;
                sArr = new int[i13];
                Arrays.fill((int[]) sArr, -1);
                int i29 = 0;
                int i30 = 0;
                while (i29 < i11) {
                    int i31 = i30 + i30;
                    int i32 = i29 + i29;
                    Object obj15 = objArr3[i32];
                    obj15.getClass();
                    Object obj16 = objArr3[i32 ^ i28];
                    obj16.getClass();
                    g.a(obj15, obj16);
                    int a12 = i.a(obj15.hashCode());
                    while (true) {
                        int i33 = a12 & i14;
                        ?? r15 = sArr[i33];
                        if (r15 == c12) {
                            sArr[i33] = i31;
                            if (i30 < i29) {
                                objArr3[i31] = obj15;
                                objArr3[i31 ^ 1] = obj16;
                            }
                            i30++;
                        } else if (obj15.equals(objArr3[r15])) {
                            int i34 = r15 ^ 1;
                            Object obj17 = objArr3[i34];
                            obj17.getClass();
                            o oVar4 = new o(obj15, obj16, obj17);
                            objArr3[i34] = obj16;
                            obj2 = oVar4;
                            break;
                        } else {
                            a12 = i33 + 1;
                            c12 = 65535;
                        }
                    }
                    i29++;
                    i28 = 1;
                    c12 = 65535;
                }
                if (i30 != i11) {
                    c10 = 1;
                    c11 = 2;
                    obj = new Object[]{sArr, Integer.valueOf(i30), obj2};
                    z9 = obj instanceof Object[];
                    Object obj132 = obj;
                    if (z9) {
                    }
                    return new y(obj132, objArr3, i11);
                }
            }
            obj2 = sArr;
        }
        c11 = 2;
        objArr2 = obj2;
        c10 = 1;
        obj = objArr2;
        z9 = obj instanceof Object[];
        Object obj1322 = obj;
        if (z9) {
        }
        return new y(obj1322, objArr3, i11);
    }

    @Override // p3.q
    final k a() {
        return new x(this.f12592i, 1, this.f12593j);
    }

    @Override // p3.q
    final r d() {
        return new v(this, this.f12592i, 0, this.f12593j);
    }

    @Override // p3.q
    final r e() {
        return new w(this, new x(this.f12592i, 0, this.f12593j));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f A[RETURN] */
    @Override // p3.q, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object obj3 = this.f12591h;
        Object[] objArr = this.f12592i;
        int i10 = this.f12593j;
        if (obj != null) {
            if (i10 == 1) {
                Object obj4 = objArr[0];
                obj4.getClass();
                if (obj4.equals(obj)) {
                    obj2 = objArr[1];
                    obj2.getClass();
                }
            } else if (obj3 != null) {
                if (obj3 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj3;
                    int length = bArr.length - 1;
                    int a10 = i.a(obj.hashCode());
                    while (true) {
                        int i11 = a10 & length;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            break;
                        } else if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                            break;
                        } else {
                            a10 = i11 + 1;
                        }
                    }
                } else if (obj3 instanceof short[]) {
                    short[] sArr = (short[]) obj3;
                    int length2 = sArr.length - 1;
                    int a11 = i.a(obj.hashCode());
                    while (true) {
                        int i13 = a11 & length2;
                        char c10 = (char) sArr[i13];
                        if (c10 == 65535) {
                            break;
                        } else if (obj.equals(objArr[c10])) {
                            obj2 = objArr[c10 ^ 1];
                            break;
                        } else {
                            a11 = i13 + 1;
                        }
                    }
                } else {
                    int[] iArr = (int[]) obj3;
                    int length3 = iArr.length - 1;
                    int a12 = i.a(obj.hashCode());
                    while (true) {
                        int i14 = a12 & length3;
                        int i15 = iArr[i14];
                        if (i15 == -1) {
                            break;
                        } else if (obj.equals(objArr[i15])) {
                            obj2 = objArr[i15 ^ 1];
                            break;
                        } else {
                            a12 = i14 + 1;
                        }
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f12593j;
    }
}
