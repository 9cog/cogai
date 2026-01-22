package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbt  reason: default package */
/* loaded from: classes.dex */
public final class bbt extends bbh {
    public List e;
    private final bde f;
    private final Path g;

    public bbt(List list) {
        super(list);
        this.f = new bde();
        this.g = new Path();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    @Override // defpackage.bbh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        boolean z;
        List list;
        int i;
        int i2;
        PointF pointF;
        boolean z2;
        PointF pointF2;
        boolean z3;
        bde bdeVar;
        bde bdeVar2;
        List list2;
        PointF pointF3;
        PointF pointF4;
        boolean z4;
        bbt bbtVar = this;
        bde bdeVar3 = (bde) bfyVar.b;
        bde bdeVar4 = (bde) bfyVar.c;
        bde bdeVar5 = bbtVar.f;
        if (bdeVar5.b == null) {
            bdeVar5.b = new PointF();
        }
        if (!bdeVar3.c && !bdeVar4.c) {
            z = false;
        } else {
            z = true;
        }
        bdeVar5.c = z;
        if (bdeVar3.a.size() != bdeVar4.a.size()) {
            bfq.a("Curves must have the same number of control points. Shape 1: " + bdeVar3.a.size() + "\tShape 2: " + bdeVar4.a.size());
        }
        int min = Math.min(bdeVar3.a.size(), bdeVar4.a.size());
        if (bdeVar5.a.size() < min) {
            for (int size = bdeVar5.a.size(); size < min; size++) {
                bdeVar5.a.add(new bca());
            }
        } else if (bdeVar5.a.size() > min) {
            int size2 = bdeVar5.a.size();
            while (true) {
                size2--;
                if (size2 < min) {
                    break;
                }
                bdeVar5.a.remove(list.size() - 1);
            }
        }
        PointF pointF5 = bdeVar3.b;
        PointF pointF6 = bdeVar4.b;
        float f2 = pointF5.x;
        float f3 = pointF6.x;
        PointF pointF7 = bfs.a;
        float f4 = pointF5.y;
        bdeVar5.a(f2 + ((f3 - f2) * f), f4 + ((pointF6.y - f4) * f));
        int size3 = bdeVar5.a.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            bca bcaVar = (bca) bdeVar3.a.get(size3);
            bca bcaVar2 = (bca) bdeVar4.a.get(size3);
            PointF pointF8 = bcaVar.a;
            PointF pointF9 = bcaVar.b;
            PointF pointF10 = bcaVar.c;
            PointF pointF11 = bcaVar2.a;
            PointF pointF12 = bcaVar2.b;
            PointF pointF13 = bcaVar2.c;
            float f5 = pointF8.x;
            float f6 = pointF8.y;
            ((bca) bdeVar5.a.get(size3)).a(f5 + ((pointF11.x - f5) * f), f6 + ((pointF11.y - f6) * f));
            float f7 = pointF9.x;
            float f8 = pointF9.y;
            ((bca) bdeVar5.a.get(size3)).b(f7 + ((pointF12.x - f7) * f), f8 + ((pointF12.y - f8) * f));
            float f9 = pointF10.x;
            float f10 = pointF10.y;
            ((bca) bdeVar5.a.get(size3)).c(f9 + ((pointF13.x - f9) * f), f10 + ((pointF13.y - f10) * f));
        }
        bde bdeVar6 = bbtVar.f;
        List list3 = bbtVar.e;
        if (list3 != null) {
            int size4 = list3.size() - 1;
            while (size4 >= 0) {
                bay bayVar = (bay) bbtVar.e.get(size4);
                List list4 = bdeVar6.a;
                if (list4.size() > 2) {
                    float floatValue = ((Float) bayVar.a.e()).floatValue();
                    if (floatValue != 0.0f) {
                        List list5 = bdeVar6.a;
                        boolean z5 = bdeVar6.c;
                        int size5 = list5.size() - 1;
                        int i3 = 0;
                        while (size5 >= 0) {
                            bca bcaVar3 = (bca) list5.get(size5);
                            int i4 = size5 - 1;
                            bca bcaVar4 = (bca) list5.get(bay.a(i4, list5.size()));
                            if (size5 == 0 && !z5) {
                                pointF3 = bdeVar6.b;
                            } else {
                                pointF3 = bcaVar4.c;
                            }
                            if (size5 == 0 && !z5) {
                                pointF4 = pointF3;
                            } else {
                                pointF4 = bcaVar4.b;
                            }
                            PointF pointF14 = bcaVar3.a;
                            if (!bdeVar6.c && size5 == 0 && list5.size() - 1 == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (pointF4.equals(pointF3) && pointF14.equals(pointF3) && !z4) {
                                i3 += 2;
                            } else {
                                i3++;
                            }
                            size5 = i4;
                        }
                        bde bdeVar7 = bayVar.b;
                        if (bdeVar7 != null && bdeVar7.a.size() == i3) {
                            i2 = 0;
                        } else {
                            ArrayList arrayList = new ArrayList(i3);
                            for (int i5 = 0; i5 < i3; i5++) {
                                arrayList.add(new bca());
                            }
                            i2 = 0;
                            bayVar.b = new bde(new PointF(0.0f, 0.0f), false, arrayList);
                        }
                        bde bdeVar8 = bayVar.b;
                        bdeVar8.c = z5;
                        bdeVar8.a(bdeVar6.b.x, bdeVar6.b.y);
                        List list6 = bdeVar8.a;
                        boolean z6 = bdeVar6.c;
                        int i6 = i2;
                        int i7 = i6;
                        while (i6 < list4.size()) {
                            int i8 = i7 + 1;
                            int i9 = i7 - 1;
                            bca bcaVar5 = (bca) list4.get(i6);
                            bca bcaVar6 = (bca) list4.get(bay.a(i6 - 1, list4.size()));
                            bca bcaVar7 = (bca) list4.get(bay.a(i6 - 2, list4.size()));
                            if (i6 == 0) {
                                if (!z6) {
                                    pointF = bdeVar6.b;
                                    i6 = 0;
                                    if (i6 != 0) {
                                        if (!z6) {
                                            z2 = z6;
                                            pointF2 = pointF;
                                            i6 = 0;
                                            PointF pointF15 = bcaVar5.a;
                                            PointF pointF16 = bcaVar7.c;
                                            int i10 = size4;
                                            PointF pointF17 = bcaVar5.c;
                                            if (bdeVar6.c && i6 == 0 && list4.size() - 1 == 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (!pointF2.equals(pointF) && pointF15.equals(pointF) && !z3) {
                                                float f11 = pointF.x - pointF16.x;
                                                float f12 = pointF.y - pointF16.y;
                                                float f13 = pointF17.x - pointF.x;
                                                bdeVar = bdeVar6;
                                                bde bdeVar9 = bdeVar8;
                                                list2 = list4;
                                                float min2 = Math.min(floatValue / ((float) Math.hypot(f11, f12)), 0.5f);
                                                float min3 = Math.min(floatValue / ((float) Math.hypot(f13, pointF17.y - pointF.y)), 0.5f);
                                                float f14 = pointF.x + ((pointF16.x - pointF.x) * min2);
                                                float f15 = pointF.y + ((pointF16.y - pointF.y) * min2);
                                                float f16 = pointF.x + ((pointF17.x - pointF.x) * min3);
                                                float f17 = pointF.y + ((pointF17.y - pointF.y) * min3);
                                                float f18 = f14 - pointF.x;
                                                float f19 = f15 - pointF.y;
                                                float f20 = f16 - pointF.x;
                                                float f21 = f17 - pointF.y;
                                                bca bcaVar8 = (bca) list6.get(bay.a(i9, list6.size()));
                                                bca bcaVar9 = (bca) list6.get(i7);
                                                bcaVar8.b(f14, f15);
                                                bcaVar8.c(f14, f15);
                                                bdeVar2 = bdeVar9;
                                                if (i6 == 0) {
                                                    bdeVar2.a(f14, f15);
                                                }
                                                bcaVar9.a(f14 - (f18 * 0.5519f), f15 - (f19 * 0.5519f));
                                                bcaVar9.b(f16 - (f20 * 0.5519f), f17 - (f21 * 0.5519f));
                                                bcaVar9.c(f16, f17);
                                                ((bca) list6.get(i8)).a(f16, f17);
                                                i7 += 2;
                                            } else {
                                                bdeVar = bdeVar6;
                                                bdeVar2 = bdeVar8;
                                                list2 = list4;
                                                bca bcaVar10 = (bca) list6.get(bay.a(i9, list6.size()));
                                                bcaVar10.b(bcaVar6.b.x, bcaVar6.b.y);
                                                bcaVar10.c(bcaVar6.c.x, bcaVar6.c.y);
                                                ((bca) list6.get(i7)).a(bcaVar5.a.x, bcaVar5.a.y);
                                                i7 = i8;
                                            }
                                            i6++;
                                            z6 = z2;
                                            bdeVar8 = bdeVar2;
                                            size4 = i10;
                                            bdeVar6 = bdeVar;
                                            list4 = list2;
                                        } else {
                                            z2 = z6;
                                            i6 = 0;
                                        }
                                    } else {
                                        z2 = z6;
                                    }
                                    pointF2 = bcaVar6.b;
                                    PointF pointF152 = bcaVar5.a;
                                    PointF pointF162 = bcaVar7.c;
                                    int i102 = size4;
                                    PointF pointF172 = bcaVar5.c;
                                    if (bdeVar6.c) {
                                    }
                                    z3 = false;
                                    if (!pointF2.equals(pointF)) {
                                    }
                                    bdeVar = bdeVar6;
                                    bdeVar2 = bdeVar8;
                                    list2 = list4;
                                    bca bcaVar102 = (bca) list6.get(bay.a(i9, list6.size()));
                                    bcaVar102.b(bcaVar6.b.x, bcaVar6.b.y);
                                    bcaVar102.c(bcaVar6.c.x, bcaVar6.c.y);
                                    ((bca) list6.get(i7)).a(bcaVar5.a.x, bcaVar5.a.y);
                                    i7 = i8;
                                    i6++;
                                    z6 = z2;
                                    bdeVar8 = bdeVar2;
                                    size4 = i102;
                                    bdeVar6 = bdeVar;
                                    list4 = list2;
                                } else {
                                    i6 = 0;
                                }
                            }
                            pointF = bcaVar6.c;
                            if (i6 != 0) {
                            }
                            pointF2 = bcaVar6.b;
                            PointF pointF1522 = bcaVar5.a;
                            PointF pointF1622 = bcaVar7.c;
                            int i1022 = size4;
                            PointF pointF1722 = bcaVar5.c;
                            if (bdeVar6.c) {
                            }
                            z3 = false;
                            if (!pointF2.equals(pointF)) {
                            }
                            bdeVar = bdeVar6;
                            bdeVar2 = bdeVar8;
                            list2 = list4;
                            bca bcaVar1022 = (bca) list6.get(bay.a(i9, list6.size()));
                            bcaVar1022.b(bcaVar6.b.x, bcaVar6.b.y);
                            bcaVar1022.c(bcaVar6.c.x, bcaVar6.c.y);
                            ((bca) list6.get(i7)).a(bcaVar5.a.x, bcaVar5.a.y);
                            i7 = i8;
                            i6++;
                            z6 = z2;
                            bdeVar8 = bdeVar2;
                            size4 = i1022;
                            bdeVar6 = bdeVar;
                            list4 = list2;
                        }
                        i = size4;
                        bdeVar6 = bdeVar8;
                        size4 = i - 1;
                        bbtVar = this;
                    }
                }
                i = size4;
                bdeVar6 = bdeVar6;
                size4 = i - 1;
                bbtVar = this;
            }
        }
        Path path = this.g;
        path.reset();
        PointF pointF18 = bdeVar6.b;
        path.moveTo(pointF18.x, pointF18.y);
        bfs.a.set(pointF18.x, pointF18.y);
        for (int i11 = 0; i11 < bdeVar6.a.size(); i11++) {
            bca bcaVar11 = (bca) bdeVar6.a.get(i11);
            PointF pointF19 = bcaVar11.a;
            PointF pointF20 = bcaVar11.b;
            PointF pointF21 = bcaVar11.c;
            if (pointF19.equals(bfs.a) && pointF20.equals(pointF21)) {
                path.lineTo(pointF21.x, pointF21.y);
            } else {
                path.cubicTo(pointF19.x, pointF19.y, pointF20.x, pointF20.y, pointF21.x, pointF21.y);
            }
            bfs.a.set(pointF21.x, pointF21.y);
        }
        if (bdeVar6.c) {
            path.close();
        }
        return this.g;
    }
}
