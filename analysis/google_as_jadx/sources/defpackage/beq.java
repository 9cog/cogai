package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.google.android.libraries.barhopper.Barcode;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: beq  reason: default package */
/* loaded from: classes.dex */
public final class beq {
    private static final Interpolator c = new LinearInterpolator();
    static final abs a = abs.y("t", "s", "e", "o", "i", "h", "to", "ti");
    static final abs b = abs.y("x", "y");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bfy a(bfl bflVar, azj azjVar, float f, bfi bfiVar, boolean z, boolean z2) {
        Interpolator interpolator;
        Interpolator interpolator2;
        Object obj;
        Interpolator interpolator3;
        Interpolator b2;
        Interpolator b3;
        Object obj2;
        bfy bfyVar;
        PointF pointF;
        Object obj3;
        PointF pointF2;
        float f2;
        float f3;
        if (z) {
            if (z2) {
                bflVar.h();
                PointF pointF3 = null;
                PointF pointF4 = null;
                boolean z3 = false;
                PointF pointF5 = null;
                PointF pointF6 = null;
                PointF pointF7 = null;
                Object obj4 = null;
                PointF pointF8 = null;
                PointF pointF9 = null;
                PointF pointF10 = null;
                float f4 = 0.0f;
                Object obj5 = null;
                while (bflVar.n()) {
                    switch (bflVar.q(a)) {
                        case 0:
                            pointF = pointF3;
                            f4 = (float) bflVar.a();
                            break;
                        case 1:
                            obj4 = bfiVar.a(bflVar, f);
                            continue;
                        case 2:
                            obj5 = bfiVar.a(bflVar, f);
                            continue;
                        case 3:
                            pointF = pointF3;
                            PointF pointF11 = pointF4;
                            if (bflVar.p() == 3) {
                                bflVar.h();
                                float f5 = 0.0f;
                                float f6 = 0.0f;
                                float f7 = 0.0f;
                                float f8 = 0.0f;
                                while (bflVar.n()) {
                                    int q = bflVar.q(b);
                                    if (q != 0) {
                                        if (q != 1) {
                                            bflVar.m();
                                        } else if (bflVar.p() == 7) {
                                            f8 = (float) bflVar.a();
                                            obj4 = obj4;
                                            f6 = f8;
                                        } else {
                                            obj3 = obj4;
                                            bflVar.g();
                                            f6 = (float) bflVar.a();
                                            if (bflVar.p() == 7) {
                                                f8 = (float) bflVar.a();
                                            } else {
                                                f8 = f6;
                                            }
                                            bflVar.i();
                                            obj4 = obj3;
                                        }
                                    } else {
                                        obj3 = obj4;
                                        if (bflVar.p() == 7) {
                                            f7 = (float) bflVar.a();
                                            obj4 = obj3;
                                            f5 = f7;
                                        } else {
                                            bflVar.g();
                                            f5 = (float) bflVar.a();
                                            if (bflVar.p() == 7) {
                                                f7 = (float) bflVar.a();
                                            } else {
                                                f7 = f5;
                                            }
                                            bflVar.i();
                                            obj4 = obj3;
                                        }
                                    }
                                }
                                pointF7 = new PointF(f5, f6);
                                pointF8 = new PointF(f7, f8);
                                bflVar.j();
                            } else {
                                pointF5 = bep.c(bflVar, f);
                            }
                            pointF4 = pointF11;
                            break;
                        case 4:
                            if (bflVar.p() == 3) {
                                bflVar.h();
                                float f9 = 0.0f;
                                float f10 = 0.0f;
                                float f11 = 0.0f;
                                float f12 = 0.0f;
                                while (bflVar.n()) {
                                    PointF pointF12 = pointF4;
                                    int q2 = bflVar.q(b);
                                    if (q2 != 0) {
                                        pointF2 = pointF3;
                                        if (q2 != 1) {
                                            bflVar.m();
                                        } else if (bflVar.p() == 7) {
                                            f12 = (float) bflVar.a();
                                            f10 = f12;
                                        } else {
                                            bflVar.g();
                                            float a2 = (float) bflVar.a();
                                            if (bflVar.p() == 7) {
                                                f3 = a2;
                                                f12 = (float) bflVar.a();
                                            } else {
                                                f3 = a2;
                                                f12 = f3;
                                            }
                                            bflVar.i();
                                            f10 = f3;
                                        }
                                    } else {
                                        pointF2 = pointF3;
                                        if (bflVar.p() == 7) {
                                            f11 = (float) bflVar.a();
                                            f9 = f11;
                                        } else {
                                            bflVar.g();
                                            float a3 = (float) bflVar.a();
                                            if (bflVar.p() == 7) {
                                                f2 = a3;
                                                f11 = (float) bflVar.a();
                                            } else {
                                                f2 = a3;
                                                f11 = f2;
                                            }
                                            bflVar.i();
                                            f9 = f2;
                                        }
                                    }
                                    pointF4 = pointF12;
                                    pointF3 = pointF2;
                                }
                                pointF = pointF3;
                                PointF pointF13 = new PointF(f9, f10);
                                PointF pointF14 = new PointF(f11, f12);
                                bflVar.j();
                                pointF9 = pointF13;
                                pointF10 = pointF14;
                                break;
                            } else {
                                pointF6 = bep.c(bflVar, f);
                                continue;
                            }
                        case Barcode.PRODUCT /* 5 */:
                            if (bflVar.b() == 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                                continue;
                            }
                        case Barcode.SMS /* 6 */:
                            pointF3 = bep.c(bflVar, f);
                            continue;
                        case Barcode.TEXT /* 7 */:
                            pointF4 = bep.c(bflVar, f);
                            continue;
                        default:
                            bflVar.m();
                            continue;
                    }
                    pointF3 = pointF;
                }
                PointF pointF15 = pointF3;
                PointF pointF16 = pointF4;
                Object obj6 = obj4;
                bflVar.j();
                if (z3) {
                    interpolator3 = c;
                    obj2 = obj6;
                } else {
                    if (pointF5 != null && pointF6 != null) {
                        interpolator3 = b(pointF5, pointF6);
                    } else if (pointF7 != null && pointF8 != null && pointF9 != null && pointF10 != null) {
                        b2 = b(pointF7, pointF9);
                        b3 = b(pointF8, pointF10);
                        obj2 = obj5;
                        interpolator3 = null;
                        if (b2 == null) {
                            bfyVar = new bfy(azjVar, obj6, obj2, b2, b3, f4);
                        } else {
                            bfyVar = new bfy(azjVar, obj6, obj2, interpolator3, f4, (Float) null);
                        }
                        bfyVar.m = pointF15;
                        bfyVar.n = pointF16;
                        return bfyVar;
                    } else {
                        interpolator3 = c;
                    }
                    obj2 = obj5;
                }
                b2 = null;
                b3 = null;
                if (b2 == null) {
                }
                bfyVar.m = pointF15;
                bfyVar.n = pointF16;
                return bfyVar;
            }
            bflVar.h();
            PointF pointF17 = null;
            PointF pointF18 = null;
            PointF pointF19 = null;
            boolean z4 = false;
            Object obj7 = null;
            float f13 = 0.0f;
            PointF pointF20 = null;
            Object obj8 = null;
            while (bflVar.n()) {
                switch (bflVar.q(a)) {
                    case 0:
                        f13 = (float) bflVar.a();
                        break;
                    case 1:
                        obj7 = bfiVar.a(bflVar, f);
                        break;
                    case 2:
                        obj8 = bfiVar.a(bflVar, f);
                        break;
                    case 3:
                        pointF17 = bep.c(bflVar, 1.0f);
                        break;
                    case 4:
                        pointF18 = bep.c(bflVar, 1.0f);
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        if (bflVar.b() == 1) {
                            z4 = true;
                            break;
                        } else {
                            z4 = false;
                            break;
                        }
                    case Barcode.SMS /* 6 */:
                        pointF19 = bep.c(bflVar, f);
                        break;
                    case Barcode.TEXT /* 7 */:
                        pointF20 = bep.c(bflVar, f);
                        break;
                    default:
                        bflVar.m();
                        break;
                }
            }
            bflVar.j();
            if (z4) {
                interpolator2 = c;
                obj = obj7;
            } else {
                if (pointF17 != null && pointF18 != null) {
                    interpolator = b(pointF17, pointF18);
                } else {
                    interpolator = c;
                }
                interpolator2 = interpolator;
                obj = obj8;
            }
            bfy bfyVar2 = new bfy(azjVar, obj7, obj, interpolator2, f13, (Float) null);
            bfyVar2.m = pointF19;
            bfyVar2.n = pointF20;
            return bfyVar2;
        }
        return new bfy(bfiVar.a(bflVar, f));
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        pointF.x = bfs.a(pointF.x, -1.0f, 1.0f);
        pointF.y = bfs.a(pointF.y, -100.0f, 100.0f);
        pointF2.x = bfs.a(pointF2.x, -1.0f, 1.0f);
        pointF2.y = bfs.a(pointF2.y, -100.0f, 100.0f);
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        float f4 = pointF2.y;
        ThreadLocal threadLocal = bfx.a;
        try {
            return new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                return new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
            }
            return new LinearInterpolator();
        }
    }
}
