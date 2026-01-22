package defpackage;

import android.graphics.Rect;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ftr  reason: default package */
/* loaded from: classes.dex */
public final class ftr {
    public static final lph a = flr.a;

    public static int a(mlo mloVar) {
        if ((mloVar.b & 8192) != 0) {
            return mloVar.g;
        }
        return 0;
    }

    public static int b(mlk mlkVar) {
        return mlkVar.d + mlkVar.f;
    }

    public static int c(mlk mlkVar) {
        return mlkVar.c + mlkVar.e;
    }

    public static void d(boolean z, SparseArray sparseArray, int i, List list, List list2, float f) {
        mlo mloVar;
        mlo mloVar2;
        mlt mltVar;
        float length;
        int i2;
        int i3;
        mlk mlkVar;
        mlk mlkVar2;
        mlo mloVar3 = (mlo) list.get(i);
        Collections.sort(list2, new ftq(z, 1));
        if (((Rect) sparseArray.get(a(mloVar3))) == null) {
            ((lpe) ((lpe) ((lpe) a.g()).g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "adjustWordBoxes", 304, "ImageParserUtils.java")).s("Error running OCR - incorrect block id.");
        } else if (!z) {
            float f2 = 4.0f * f;
            if (i > 0) {
                mloVar = (mlo) list.get(i - 1);
            } else {
                mloVar = null;
            }
            int i4 = i + 1;
            if (i4 < list.size()) {
                mloVar2 = (mlo) list.get(i4);
            } else {
                mloVar2 = null;
            }
            int i5 = 0;
            mlt mltVar2 = null;
            while (i5 < list2.size()) {
                mlt mltVar3 = (mlt) list2.get(i5);
                int i6 = i5 + 1;
                if (i6 < list2.size()) {
                    mltVar = (mlt) list2.get(i6);
                } else {
                    mltVar = null;
                }
                mlk mlkVar3 = mltVar3.d;
                if (mlkVar3 == null) {
                    mlkVar3 = mlk.a;
                }
                mns builder = mlkVar3.toBuilder();
                if (mltVar3.e.isEmpty()) {
                    length = 1.0f;
                } else {
                    length = mltVar3.e.length();
                }
                float min = Math.min((int) (((mlk) builder.b).e / length), f2);
                int i7 = ((mlk) builder.b).c;
                int c = c((mlk) builder.m());
                int i8 = ((mlk) builder.b).d;
                int b = b((mlk) builder.m());
                mnz mnzVar = builder.b;
                int i9 = ((mlk) mnzVar).c - ((int) min);
                if (!mnzVar.isMutable()) {
                    builder.o();
                }
                mnz mnzVar2 = builder.b;
                mlk mlkVar4 = (mlk) mnzVar2;
                int i10 = i5;
                mlkVar4.b |= 1;
                mlkVar4.c = i9;
                if (mltVar == null) {
                    min *= 1.5f;
                }
                int i11 = mlkVar4.e + ((int) (min + min));
                if (!mnzVar2.isMutable()) {
                    builder.o();
                }
                mnz mnzVar3 = builder.b;
                mlk mlkVar5 = (mlk) mnzVar3;
                mlkVar5.b |= 4;
                mlkVar5.e = i11;
                int i12 = mlkVar5.d - ((int) f2);
                if (!mnzVar3.isMutable()) {
                    builder.o();
                }
                mnz mnzVar4 = builder.b;
                mlk mlkVar6 = (mlk) mnzVar4;
                mlkVar6.b |= 2;
                mlkVar6.d = i12;
                int i13 = mlkVar6.f + ((int) (f2 + f2));
                if (!mnzVar4.isMutable()) {
                    builder.o();
                }
                mlk mlkVar7 = (mlk) builder.b;
                mlkVar7.b |= 8;
                mlkVar7.f = i13;
                if (mloVar != null) {
                    int i14 = mlkVar7.d;
                    mlk mlkVar8 = mloVar.d;
                    if (mlkVar8 == null) {
                        mlkVar8 = mlk.a;
                    }
                    i(builder, Math.max(i14, b(mlkVar8) + ((int) (f2 / 2.0f))));
                }
                if (mloVar2 != null) {
                    int i15 = ((mlk) builder.b).f;
                    mlk mlkVar9 = mloVar2.d;
                    if (mlkVar9 == null) {
                        mlkVar9 = mlk.a;
                    }
                    int i16 = mlkVar9.d;
                    mlk mlkVar10 = mloVar3.d;
                    if (mlkVar10 == null) {
                        mlkVar10 = mlk.a;
                    }
                    int min2 = Math.min(i15, (i16 - mlkVar10.d) - ((int) (f2 / 2.0f)));
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    mlk mlkVar11 = (mlk) builder.b;
                    mlkVar11.b |= 8;
                    mlkVar11.f = min2;
                }
                if (mltVar2 != null) {
                    int i17 = ((mlk) builder.b).c;
                    mlk mlkVar12 = mltVar2.d;
                    if (mlkVar12 == null) {
                        mlkVar2 = mlk.a;
                    } else {
                        mlkVar2 = mlkVar12;
                    }
                    if (i17 > mlkVar2.c) {
                        if (mlkVar12 == null) {
                            mlkVar12 = mlk.a;
                        }
                        h(builder, Math.max(i17, c(mlkVar12) + ((int) (f2 / 2.0f))));
                    }
                }
                if (mltVar != null) {
                    mlk mlkVar13 = (mlk) builder.b;
                    int i18 = mlkVar13.c;
                    mlk mlkVar14 = mltVar.d;
                    if (mlkVar14 == null) {
                        mlkVar = mlk.a;
                    } else {
                        mlkVar = mlkVar14;
                    }
                    if (i18 < mlkVar.c) {
                        int i19 = mlkVar13.e;
                        if (mlkVar14 == null) {
                            mlkVar14 = mlk.a;
                        }
                        int min3 = Math.min(i19, (mlkVar14.c - i18) - ((int) (f2 / 2.0f)));
                        if (!builder.b.isMutable()) {
                            builder.o();
                        }
                        mlk mlkVar15 = (mlk) builder.b;
                        mlkVar15.b |= 4;
                        mlkVar15.e = min3;
                    }
                }
                int i20 = ((mlk) builder.b).c;
                if (mltVar2 != null) {
                    mlk mlkVar16 = mltVar2.d;
                    if (mlkVar16 == null) {
                        mlkVar16 = mlk.a;
                    }
                    i2 = c(mlkVar16) + 1;
                } else {
                    i2 = i7;
                }
                h(builder, Math.min(i20, i2));
                int c2 = c((mlk) builder.m());
                if (mltVar != null) {
                    mlk mlkVar17 = mltVar.d;
                    if (mlkVar17 == null) {
                        mlkVar17 = mlk.a;
                    }
                    i3 = mlkVar17.c - 1;
                } else {
                    i3 = c;
                }
                l(builder, Math.max(c2, i3));
                if (((mlk) builder.b).d > i8) {
                    i(builder, i8);
                }
                if (b((mlk) builder.m()) < b) {
                    k(builder, b);
                }
                mns builder2 = mltVar3.toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                mlt mltVar4 = (mlt) builder2.b;
                mlk mlkVar18 = (mlk) builder.m();
                mlkVar18.getClass();
                mltVar4.d = mlkVar18;
                mltVar4.b |= 1;
                list2.set(i10, (mlt) builder2.m());
                i5 = i6;
                mltVar2 = mltVar3;
            }
        }
    }

    public static void e(boolean z, SparseArray sparseArray, int i, List list, List list2, float f) {
        mlo mloVar;
        mlo mloVar2;
        mlt mltVar;
        float length;
        int i2;
        mlk mlkVar;
        mlo mloVar3 = (mlo) list.get(i);
        int i3 = 0;
        Collections.sort(list2, new ftq(z, 0));
        if (((Rect) sparseArray.get(a(mloVar3))) == null) {
            ((lpe) ((lpe) ((lpe) a.g()).g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "adjustWordBoxesFinetuned", 462, "ImageParserUtils.java")).s("Error running OCR - incorrect block id.");
        } else if (!z) {
            float f2 = 4.0f * f;
            if (i > 0) {
                mloVar = (mlo) list.get(i - 1);
            } else {
                mloVar = null;
            }
            int i4 = i + 1;
            if (i4 < list.size()) {
                mloVar2 = (mlo) list.get(i4);
            } else {
                mloVar2 = null;
            }
            mns createBuilder = mlk.a.createBuilder();
            mlt mltVar2 = null;
            while (i3 < list2.size()) {
                mlt mltVar3 = (mlt) list2.get(i3);
                int i5 = i3 + 1;
                if (i5 < list2.size()) {
                    mltVar = (mlt) list2.get(i5);
                } else {
                    mltVar = null;
                }
                mlk mlkVar2 = mltVar3.d;
                if (mlkVar2 == null) {
                    mlkVar2 = mlk.a;
                }
                mns builder = mlkVar2.toBuilder();
                if (mltVar3.e.isEmpty()) {
                    length = 1.0f;
                } else {
                    length = mltVar3.e.length();
                }
                float min = Math.min((int) (((mlk) builder.b).e / length), f2);
                int i6 = ((mlk) builder.b).c;
                int c = c((mlk) builder.m());
                int i7 = ((mlk) builder.b).d;
                int b = b((mlk) builder.m());
                mnz mnzVar = builder.b;
                int i8 = ((mlk) mnzVar).c - ((int) min);
                if (!mnzVar.isMutable()) {
                    builder.o();
                }
                mnz mnzVar2 = builder.b;
                mlk mlkVar3 = (mlk) mnzVar2;
                mlkVar3.b |= 1;
                mlkVar3.c = i8;
                if (mltVar == null) {
                    min *= 1.5f;
                }
                int i9 = mlkVar3.e + ((int) (min + min));
                if (!mnzVar2.isMutable()) {
                    builder.o();
                }
                mnz mnzVar3 = builder.b;
                mlk mlkVar4 = (mlk) mnzVar3;
                mlkVar4.b |= 4;
                mlkVar4.e = i9;
                int i10 = mlkVar4.d - ((int) f2);
                if (!mnzVar3.isMutable()) {
                    builder.o();
                }
                mnz mnzVar4 = builder.b;
                mlk mlkVar5 = (mlk) mnzVar4;
                mlkVar5.b |= 2;
                mlkVar5.d = i10;
                int i11 = mlkVar5.f + ((int) (f2 + f2));
                if (!mnzVar4.isMutable()) {
                    builder.o();
                }
                mlk mlkVar6 = (mlk) builder.b;
                mlkVar6.b |= 8;
                mlkVar6.f = i11;
                if (mloVar != null) {
                    int i12 = mlkVar6.d;
                    mlk mlkVar7 = mloVar.d;
                    if (mlkVar7 == null) {
                        mlkVar7 = mlk.a;
                    }
                    i(builder, Math.max(i12, b(mlkVar7) + ((int) (f2 / 2.0f))));
                }
                if (mloVar2 != null) {
                    int i13 = ((mlk) builder.b).f;
                    mlk mlkVar8 = mloVar2.d;
                    if (mlkVar8 == null) {
                        mlkVar8 = mlk.a;
                    }
                    int i14 = mlkVar8.d;
                    mlk mlkVar9 = mloVar3.d;
                    if (mlkVar9 == null) {
                        mlkVar9 = mlk.a;
                    }
                    int min2 = Math.min(i13, (i14 - mlkVar9.d) - ((int) (f2 / 2.0f)));
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    mlk mlkVar10 = (mlk) builder.b;
                    mlkVar10.b |= 8;
                    mlkVar10.f = min2;
                }
                if (mltVar2 != null && ((mlk) builder.b).c < c((mlk) createBuilder.m())) {
                    int c2 = (((mlk) builder.b).c + c((mlk) createBuilder.m())) / 2;
                    h(builder, c2);
                    l(createBuilder, c2);
                    int i15 = i3 - 1;
                    mns builder2 = mltVar2.toBuilder();
                    if (!builder2.b.isMutable()) {
                        builder2.o();
                    }
                    mlt mltVar4 = (mlt) builder2.b;
                    mlk mlkVar11 = (mlk) createBuilder.m();
                    mlkVar11.getClass();
                    mltVar4.d = mlkVar11;
                    mltVar4.b |= 1;
                    list2.set(i15, (mlt) builder2.m());
                }
                if (mltVar != null) {
                    int c3 = c((mlk) builder.m());
                    mlk mlkVar12 = mltVar.d;
                    if (mlkVar12 == null) {
                        mlkVar = mlk.a;
                    } else {
                        mlkVar = mlkVar12;
                    }
                    int i16 = (int) (f2 / 2.0f);
                    if (c3 > mlkVar.c - i16) {
                        mlk mlkVar13 = (mlk) builder.b;
                        int i17 = mlkVar13.e;
                        if (mlkVar12 == null) {
                            mlkVar12 = mlk.a;
                        }
                        int min3 = Math.min(i17, (mlkVar12.c - mlkVar13.c) - i16);
                        if (!builder.b.isMutable()) {
                            builder.o();
                        }
                        mlk mlkVar14 = (mlk) builder.b;
                        mlkVar14.b |= 4;
                        mlkVar14.e = min3;
                    }
                }
                int i18 = ((mlk) builder.b).c;
                if (mltVar2 != null) {
                    i2 = c((mlk) createBuilder.m()) + 1;
                } else {
                    i2 = i6;
                }
                h(builder, Math.min(i18, i2));
                int c4 = c((mlk) builder.m());
                if (mltVar != null) {
                    mlk mlkVar15 = mltVar.d;
                    if (mlkVar15 == null) {
                        mlkVar15 = mlk.a;
                    }
                    c = mlkVar15.c - 1;
                }
                l(builder, Math.max(c4, c));
                if (((mlk) builder.b).d > i7) {
                    i(builder, i7);
                }
                if (b((mlk) builder.m()) < b) {
                    k(builder, b);
                }
                mns builder3 = mltVar3.toBuilder();
                if (!builder3.b.isMutable()) {
                    builder3.o();
                }
                mlt mltVar5 = (mlt) builder3.b;
                mlk mlkVar16 = (mlk) builder.m();
                mlkVar16.getClass();
                mltVar5.d = mlkVar16;
                mltVar5.b |= 1;
                list2.set(i3, (mlt) builder3.m());
                i3 = i5;
                mltVar2 = (mlt) list2.get(i3);
                createBuilder = builder;
            }
        }
    }

    public static void f(mlo mloVar) {
        lph lphVar = a;
        if (lphVar.m().S()) {
            if (mloVar.c.isEmpty()) {
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "detailedLogLine", 616, "ImageParserUtils.java")).t("OCR [block %d] no words", mloVar.g);
                return;
            }
            StringBuilder sb = new StringBuilder(mloVar.c.size() * 5);
            sb.append("OCR [block ");
            sb.append(mloVar.g);
            sb.append("]");
            for (mlt mltVar : mloVar.c) {
                sb.append("[word: ");
                sb.append(mltVar.e);
                sb.append(" (");
                mlk mlkVar = mltVar.d;
                if (mlkVar == null) {
                    mlkVar = mlk.a;
                }
                sb.append(mlkVar.c);
                sb.append(",");
                mlk mlkVar2 = mltVar.d;
                if (mlkVar2 == null) {
                    mlkVar2 = mlk.a;
                }
                sb.append(mlkVar2.d);
                sb.append(")=>(");
                mlk mlkVar3 = mltVar.d;
                if (mlkVar3 == null) {
                    mlkVar3 = mlk.a;
                }
                sb.append(mlkVar3.e);
                sb.append("x");
                mlk mlkVar4 = mltVar.d;
                if (mlkVar4 == null) {
                    mlkVar4 = mlk.a;
                }
                sb.append(mlkVar4.f);
                sb.append(")] ");
            }
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "detailedLogLine", 634, "ImageParserUtils.java")).v("%s", sb);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x011e, code lost:
        if (java.lang.Math.abs(r0 - r7) > r4) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Integer[] g(boolean z, SparseArray sparseArray, SparseArray sparseArray2, Integer[] numArr) {
        mlk mlkVar;
        int length;
        SparseArray sparseArray3 = sparseArray;
        if (numArr.length <= 1 || z) {
            return numArr;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray4 = new SparseArray();
        SparseArray sparseArray5 = new SparseArray();
        int intValue = numArr[0].intValue();
        Rect rect = (Rect) sparseArray3.get(intValue);
        List list = (List) sparseArray2.get(intValue);
        int i = 1;
        while (i < numArr.length) {
            Rect rect2 = (Rect) sparseArray3.get(numArr[i].intValue());
            List<mlo> list2 = (List) sparseArray2.get(numArr[i].intValue());
            if (!list.isEmpty() && !list2.isEmpty()) {
                int height = (int) (rect.height() / list.size());
                if (rect2.top - rect.bottom <= height * 3) {
                    if (Math.abs(rect.left - rect2.left) / rect.width() >= 0.07f || Math.abs(rect2.width() - rect.width()) / rect.width() >= 0.08f) {
                        mlo mloVar = (mlo) hgz.v(list);
                        mlo mloVar2 = (mlo) list2.get(0);
                        mlk mlkVar2 = mloVar.d;
                        if (mlkVar2 == null) {
                            mlkVar2 = mlk.a;
                        }
                        int b = b(mlkVar2);
                        mlk mlkVar3 = mloVar2.d;
                        if (mlkVar3 == null) {
                            mlkVar3 = mlk.a;
                        }
                        if (Math.abs(b - mlkVar3.d) <= height * 0.7f) {
                            mlk mlkVar4 = mloVar2.d;
                            if (mlkVar4 == null) {
                                mlkVar4 = mlk.a;
                            }
                            int i2 = mlkVar4.c;
                            mlk mlkVar5 = mloVar.d;
                            if (mlkVar5 == null) {
                                mlkVar = mlk.a;
                            } else {
                                mlkVar = mlkVar5;
                            }
                            int i3 = i2 - mlkVar.c;
                            if (mlkVar5 == null) {
                                mlkVar5 = mlk.a;
                            }
                            int c = c(mlkVar5);
                            mlk mlkVar6 = mloVar2.d;
                            if (mlkVar6 == null) {
                                mlkVar6 = mlk.a;
                            }
                            int c2 = c - c(mlkVar6);
                            if (mloVar.f.isEmpty()) {
                                length = 1;
                            } else {
                                length = mloVar.f.length();
                            }
                            mlk mlkVar7 = mloVar.d;
                            if (mlkVar7 == null) {
                                mlkVar7 = mlk.a;
                            }
                            int i4 = (int) (mlkVar7.e / length);
                            if (Math.abs(i3) > i4) {
                            }
                        }
                    }
                }
                arrayList.add(Integer.valueOf(intValue));
                sparseArray4.put(intValue, rect);
                sparseArray5.put(intValue, list);
                intValue = numArr[i].intValue();
                rect = rect2;
                list = list2;
                i++;
                sparseArray3 = sparseArray;
            }
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "reassignBlockId", 246, "ImageParserUtils.java")).z("Merged blocks: %d and %d ", intValue, numArr[i]);
            for (mlo mloVar3 : list2) {
                mnu mnuVar = (mnu) mloVar3.toBuilder();
                if (!mnuVar.b.isMutable()) {
                    mnuVar.o();
                }
                mlo mloVar4 = (mlo) mnuVar.b;
                mloVar4.b |= 8192;
                mloVar4.g = intValue;
                list.add((mlo) mnuVar.m());
            }
            rect.union(rect2);
            i++;
            sparseArray3 = sparseArray;
        }
        arrayList.add(Integer.valueOf(intValue));
        sparseArray4.put(intValue, rect);
        sparseArray5.put(intValue, list);
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    public static void h(mns mnsVar, int i) {
        mnz mnzVar = mnsVar.b;
        mlk mlkVar = (mlk) mnzVar;
        int i2 = mlkVar.e + mlkVar.c;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar2 = mnsVar.b;
        mlk mlkVar2 = (mlk) mnzVar2;
        mlkVar2.b |= 4;
        mlkVar2.e = i2 - i;
        if (!mnzVar2.isMutable()) {
            mnsVar.o();
        }
        mlk mlkVar3 = (mlk) mnsVar.b;
        mlkVar3.b |= 1;
        mlkVar3.c = i;
    }

    public static void i(mns mnsVar, int i) {
        mnz mnzVar = mnsVar.b;
        mlk mlkVar = (mlk) mnzVar;
        int i2 = mlkVar.f + mlkVar.d;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar2 = mnsVar.b;
        mlk mlkVar2 = (mlk) mnzVar2;
        mlkVar2.b |= 8;
        mlkVar2.f = i2 - i;
        if (!mnzVar2.isMutable()) {
            mnsVar.o();
        }
        mlk mlkVar3 = (mlk) mnsVar.b;
        mlkVar3.b |= 2;
        mlkVar3.d = i;
    }

    public static List j(mlt[] mltVarArr) {
        ArrayList arrayList = new ArrayList();
        for (mlt mltVar : mltVarArr) {
            if (mltVar.f >= 0.6f && !mltVar.e.isEmpty()) {
                arrayList.add(mltVar);
            }
        }
        return arrayList;
    }

    private static void k(mns mnsVar, int i) {
        int max = Math.max(0, i - ((mlk) mnsVar.b).d);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mlk mlkVar = (mlk) mnsVar.b;
        mlkVar.b |= 8;
        mlkVar.f = max;
    }

    private static void l(mns mnsVar, int i) {
        int max = Math.max(0, i - ((mlk) mnsVar.b).c);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mlk mlkVar = (mlk) mnsVar.b;
        mlkVar.b |= 4;
        mlkVar.e = max;
    }
}
