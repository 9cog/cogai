package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: bel  reason: default package */
/* loaded from: classes.dex */
public final class bel implements bfi {
    private int a;

    public bel(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [float[]] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        int i;
        float f2;
        int i2;
        int i3;
        float f3;
        int argb;
        float f4;
        ArrayList arrayList = new ArrayList();
        int p = bflVar.p();
        if (p == 1) {
            bflVar.g();
        }
        while (bflVar.n()) {
            arrayList.add(Float.valueOf((float) bflVar.a()));
        }
        int i4 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.a = 2;
        }
        if (p == 1) {
            bflVar.i();
        }
        int i5 = this.a;
        if (i5 == -1) {
            i5 = arrayList.size() / 4;
            this.a = i5;
        }
        float[] fArr = new float[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i = this.a * 4;
            if (i6 >= i) {
                break;
            }
            int i9 = i6 / 4;
            double floatValue = ((Float) arrayList.get(i6)).floatValue();
            int i10 = i6 % 4;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            iArr[i9] = Color.argb(255, i7, i8, (int) (floatValue * 255.0d));
                        }
                    } else {
                        i8 = (int) (floatValue * 255.0d);
                    }
                } else {
                    i7 = (int) (floatValue * 255.0d);
                }
            } else {
                float f5 = (float) floatValue;
                if (i9 > 0 && fArr[i9 - 1] >= f5) {
                    fArr[i9] = f5 + 0.01f;
                } else {
                    fArr[i9] = f5;
                }
            }
            i6++;
        }
        abs absVar = new abs(fArr, iArr);
        if (arrayList.size() > i) {
            Object obj = absVar.b;
            Object obj2 = absVar.a;
            int size = (arrayList.size() - i) / 2;
            float[] fArr2 = new float[size];
            float[] fArr3 = new float[size];
            int i11 = 0;
            while (i < arrayList.size()) {
                if (i % 2 == 0) {
                    fArr2[i11] = ((Float) arrayList.get(i)).floatValue();
                } else {
                    fArr3[i11] = ((Float) arrayList.get(i)).floatValue();
                    i11++;
                }
                i++;
            }
            ?? r0 = absVar.b;
            float[] fArr4 = (float[]) r0;
            int length = fArr4.length;
            if (length == 0) {
                r0 = fArr2;
            } else if (size != 0) {
                int i12 = length + size;
                r0 = new float[i12];
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < i12; i16++) {
                    float f6 = Float.NaN;
                    if (i14 < fArr4.length) {
                        f2 = fArr4[i14];
                    } else {
                        f2 = Float.NaN;
                    }
                    if (i15 < size) {
                        f6 = fArr2[i15];
                    }
                    if (!Float.isNaN(f6) && f2 >= f6) {
                        i15++;
                        if (!Float.isNaN(f2) && f6 >= f2) {
                            i14++;
                            r0[i16] = f2;
                            i13++;
                        } else {
                            r0[i16] = f6;
                        }
                    } else {
                        r0[i16] = f2;
                        i14++;
                    }
                }
                if (i13 != 0) {
                    r0 = Arrays.copyOf((float[]) r0, i12 - i13);
                }
            }
            float[] fArr5 = (float[]) r0;
            int length2 = fArr5.length;
            int[] iArr2 = new int[length2];
            int i17 = 0;
            while (i17 < length2) {
                float f7 = fArr5[i17];
                float[] fArr6 = (float[]) obj;
                int binarySearch = Arrays.binarySearch(fArr6, f7);
                int binarySearch2 = Arrays.binarySearch(fArr2, f7);
                if (binarySearch >= 0 && binarySearch2 <= 0) {
                    int i18 = ((int[]) obj2)[binarySearch];
                    if (size >= i4 && f7 > fArr2[0]) {
                        for (int i19 = 1; i19 < size; i19++) {
                            float f8 = fArr2[i19];
                            int i20 = (f8 > f7 ? 1 : (f8 == f7 ? 0 : -1));
                            if (i20 >= 0 || i19 == size - 1) {
                                if (i20 <= 0) {
                                    f4 = fArr3[i19];
                                } else {
                                    int i21 = i19 - 1;
                                    float f9 = fArr2[i21];
                                    float f10 = f8 - f9;
                                    float f11 = f7 - f9;
                                    float f12 = fArr3[i21];
                                    float f13 = fArr3[i19];
                                    PointF pointF = bfs.a;
                                    f4 = f12 + ((f11 / f10) * (f13 - f12));
                                }
                                argb = Color.argb((int) (f4 * 255.0f), Color.red(i18), Color.green(i18), Color.blue(i18));
                            }
                        }
                        throw new IllegalArgumentException("Unreachable code.");
                    }
                    argb = Color.argb((int) (fArr3[0] * 255.0f), Color.red(i18), Color.green(i18), Color.blue(i18));
                    iArr2[i17] = argb;
                    i2 = length2;
                } else {
                    if (binarySearch2 < 0) {
                        binarySearch2 = -(binarySearch2 + 1);
                    }
                    float f14 = fArr3[binarySearch2];
                    int[] iArr3 = (int[]) obj2;
                    i2 = length2;
                    if (iArr3.length >= 2 && f7 != fArr6[0]) {
                        int i22 = 1;
                        while (true) {
                            int length3 = fArr6.length;
                            if (i22 < length3) {
                                f3 = fArr6[i22];
                                if (f3 >= f7 || i22 == length3 - 1) {
                                    break;
                                }
                                i22++;
                            } else {
                                throw new IllegalArgumentException("Unreachable code.");
                            }
                        }
                        int i23 = i22 - 1;
                        float f15 = fArr6[i23];
                        float f16 = f3 - f15;
                        float f17 = f7 - f15;
                        int i24 = iArr3[i22];
                        int i25 = iArr3[i23];
                        float f18 = f17 / f16;
                        i3 = Color.argb((int) (f14 * 255.0f), wp.n(f18, Color.red(i25), Color.red(i24)), wp.n(f18, Color.green(i25), Color.green(i24)), wp.n(f18, Color.blue(i25), Color.blue(i24)));
                    } else {
                        i3 = iArr3[0];
                    }
                    iArr2[i17] = i3;
                }
                i17++;
                length2 = i2;
                i4 = 2;
            }
            return new abs(fArr5, iArr2);
        }
        return absVar;
    }
}
