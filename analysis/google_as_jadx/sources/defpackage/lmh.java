package defpackage;

import j$.util.Objects;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: lmh  reason: default package */
/* loaded from: classes.dex */
public final class lmh extends lgy {
    public static final lgy a = new lmh(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    final transient Object[] b;
    public final transient int c;
    private final transient Object d;

    private lmh(Object obj, Object[] objArr, int i) {
        this.d = obj;
        this.b = objArr;
        this.c = i;
    }

    public static lmh a(int i, Object[] objArr) {
        return r(i, objArr, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lmh r(int i, Object[] objArr, lgu lguVar) {
        if (i == 0) {
            return (lmh) a;
        }
        if (i == 1) {
            hgz.Q(Objects.requireNonNull(objArr[0]), Objects.requireNonNull(objArr[1]));
            return new lmh(null, objArr, 1);
        }
        hgz.av(i, objArr.length >> 1);
        Object u = u(objArr, i, lhz.C(i), 0);
        if (u instanceof Object[]) {
            Object[] objArr2 = (Object[]) u;
            nzn nznVar = (nzn) objArr2[2];
            if (lguVar != null) {
                lguVar.c = nznVar;
                Object obj = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue + intValue);
                u = obj;
                i = intValue;
            } else {
                throw nznVar.f();
            }
        }
        return new lmh(u, objArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object s(Object[] objArr, int i, int i2, int i3) {
        Object u = u(objArr, i, i2, i3);
        if (!(u instanceof Object[])) {
            return u;
        }
        throw ((nzn) ((Object[]) u)[2]).f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object t(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 != null) {
            if (i == 1) {
                if (Objects.requireNonNull(objArr[i2]).equals(obj2)) {
                    return Objects.requireNonNull(objArr[i2 ^ 1]);
                }
                return null;
            } else if (obj != null) {
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length - 1;
                    int E = hgz.E(obj2.hashCode());
                    while (true) {
                        int i3 = E & length;
                        int i4 = bArr[i3] & 255;
                        if (i4 != 255) {
                            if (obj2.equals(objArr[i4])) {
                                return objArr[i4 ^ 1];
                            }
                            E = i3 + 1;
                        } else {
                            return null;
                        }
                    }
                } else if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    int length2 = sArr.length - 1;
                    int E2 = hgz.E(obj2.hashCode());
                    while (true) {
                        int i5 = E2 & length2;
                        char c = (char) sArr[i5];
                        if (c != 65535) {
                            if (obj2.equals(objArr[c])) {
                                return objArr[c ^ 1];
                            }
                            E2 = i5 + 1;
                        } else {
                            return null;
                        }
                    }
                } else {
                    int[] iArr = (int[]) obj;
                    int length3 = iArr.length - 1;
                    int E3 = hgz.E(obj2.hashCode());
                    while (true) {
                        int i6 = E3 & length3;
                        int i7 = iArr[i6];
                        if (i7 != -1) {
                            if (obj2.equals(objArr[i7])) {
                                return objArr[i7 ^ 1];
                            }
                            E3 = i6 + 1;
                        } else {
                            return null;
                        }
                    }
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static Object u(Object[] objArr, int i, int i2, int i3) {
        if (i == 1) {
            hgz.Q(Objects.requireNonNull(objArr[i3]), Objects.requireNonNull(objArr[i3 ^ 1]));
            return null;
        }
        int i4 = i2 - 1;
        int i5 = 0;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            nzn nznVar = null;
            int i6 = 0;
            while (i5 < i) {
                int i7 = i5 + i5 + i3;
                int i8 = i6 + i6 + i3;
                Object requireNonNull = Objects.requireNonNull(objArr[i7]);
                Object requireNonNull2 = Objects.requireNonNull(objArr[i7 ^ 1]);
                hgz.Q(requireNonNull, requireNonNull2);
                int E = hgz.E(requireNonNull.hashCode());
                while (true) {
                    int i9 = E & i4;
                    int i10 = bArr[i9] & 255;
                    if (i10 == 255) {
                        bArr[i9] = (byte) i8;
                        if (i6 < i5) {
                            objArr[i8] = requireNonNull;
                            objArr[i8 ^ 1] = requireNonNull2;
                        }
                        i6++;
                    } else if (requireNonNull.equals(objArr[i10])) {
                        int i11 = i10 ^ 1;
                        nzn nznVar2 = new nzn(requireNonNull, requireNonNull2, Objects.requireNonNull(objArr[i11]), (char[]) null);
                        objArr[i11] = requireNonNull2;
                        nznVar = nznVar2;
                        break;
                    } else {
                        E = i9 + 1;
                    }
                }
                i5++;
            }
            if (i6 == i) {
                return bArr;
            }
            return new Object[]{bArr, Integer.valueOf(i6), nznVar};
        } else if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            nzn nznVar3 = null;
            int i12 = 0;
            while (i5 < i) {
                int i13 = i5 + i5 + i3;
                int i14 = i12 + i12 + i3;
                Object requireNonNull3 = Objects.requireNonNull(objArr[i13]);
                Object requireNonNull4 = Objects.requireNonNull(objArr[i13 ^ 1]);
                hgz.Q(requireNonNull3, requireNonNull4);
                int E2 = hgz.E(requireNonNull3.hashCode());
                while (true) {
                    int i15 = E2 & i4;
                    char c = (char) sArr[i15];
                    if (c == 65535) {
                        sArr[i15] = (short) i14;
                        if (i12 < i5) {
                            objArr[i14] = requireNonNull3;
                            objArr[i14 ^ 1] = requireNonNull4;
                        }
                        i12++;
                    } else if (requireNonNull3.equals(objArr[c])) {
                        int i16 = c ^ 1;
                        nzn nznVar4 = new nzn(requireNonNull3, requireNonNull4, Objects.requireNonNull(objArr[i16]), (char[]) null);
                        objArr[i16] = requireNonNull4;
                        nznVar3 = nznVar4;
                        break;
                    } else {
                        E2 = i15 + 1;
                    }
                }
                i5++;
            }
            if (i12 == i) {
                return sArr;
            }
            return new Object[]{sArr, Integer.valueOf(i12), nznVar3};
        } else {
            int[] iArr = new int[i2];
            Arrays.fill(iArr, -1);
            nzn nznVar5 = null;
            int i17 = 0;
            while (i5 < i) {
                int i18 = i5 + i5 + i3;
                int i19 = i17 + i17 + i3;
                Object requireNonNull5 = Objects.requireNonNull(objArr[i18]);
                Object requireNonNull6 = Objects.requireNonNull(objArr[i18 ^ 1]);
                hgz.Q(requireNonNull5, requireNonNull6);
                int E3 = hgz.E(requireNonNull5.hashCode());
                while (true) {
                    int i20 = E3 & i4;
                    int i21 = iArr[i20];
                    if (i21 == -1) {
                        iArr[i20] = i19;
                        if (i17 < i5) {
                            objArr[i19] = requireNonNull5;
                            objArr[i19 ^ 1] = requireNonNull6;
                        }
                        i17++;
                    } else if (requireNonNull5.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        nzn nznVar6 = new nzn(requireNonNull5, requireNonNull6, Objects.requireNonNull(objArr[i22]), (char[]) null);
                        objArr[i22] = requireNonNull6;
                        nznVar5 = nznVar6;
                        break;
                    } else {
                        E3 = i20 + 1;
                    }
                }
                i5++;
            }
            if (i17 == i) {
                return iArr;
            }
            return new Object[]{iArr, Integer.valueOf(i17), nznVar5};
        }
    }

    @Override // defpackage.lgy
    public final lgh bt() {
        return new lmg(this.b, 1, this.c);
    }

    @Override // defpackage.lgy
    public final lhz bw() {
        return new lme(this, this.b, 0, this.c);
    }

    @Override // defpackage.lgy
    public final boolean c() {
        return false;
    }

    @Override // defpackage.lgy
    public final lhz d() {
        return new lmf(this, new lmg(this.b, 0, this.c));
    }

    @Override // defpackage.lgy, java.util.Map
    public final Object get(Object obj) {
        Object t = t(this.d, this.b, this.c, 0, obj);
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // java.util.Map
    public final int size() {
        return this.c;
    }

    @Override // defpackage.lgy
    public Object writeReplace() {
        return super.writeReplace();
    }
}
