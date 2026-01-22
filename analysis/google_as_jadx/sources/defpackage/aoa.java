package defpackage;

import android.content.Intent;
import android.os.IBinder;
import com.google.android.libraries.barhopper.Barcode;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aoa  reason: default package */
/* loaded from: classes.dex */
public final class aoa extends ogp implements ofi {
    private final /* synthetic */ int r;
    public static final aoa q = new aoa(16);
    public static final aoa p = new aoa(15);
    public static final aoa o = new aoa(14);
    public static final aoa n = new aoa(13);
    public static final aoa m = new aoa(12);
    public static final aoa l = new aoa(11);
    public static final aoa k = new aoa(10);
    public static final aoa j = new aoa(9);
    public static final aoa i = new aoa(8);
    public static final aoa h = new aoa(7);
    public static final aoa g = new aoa(6);
    public static final aoa f = new aoa(5);
    public static final aoa e = new aoa(4);
    public static final aoa d = new aoa(3);
    public static final aoa c = new aoa(2);
    public static final aoa b = new aoa(1);
    public static final aoa a = new aoa(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoa(int i2) {
        super(0);
        this.r = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x023a, code lost:
        if (defpackage.xf.i(r4, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$10()) != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02cb, code lost:
        if (defpackage.xf.j(r1) != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0354, code lost:
        if (defpackage.xf.i(r1, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$1()) != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03a4, code lost:
        if (defpackage.xf.i(r8, java.lang.Integer.TYPE) != false) goto L160;
     */
    @Override // defpackage.ofi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        boolean z = true;
        switch (this.r) {
            case 0:
                Class m$26 = ame$$ExternalSyntheticApiModelOutline0.m$26();
                Method method = m$26.getMethod("getPlaceholderIntent", null);
                Method method2 = m$26.getMethod("isSticky", null);
                Method method3 = m$26.getMethod("getFinishPrimaryWithSecondary", null);
                ogo.b(method);
                if (xf.l(method) && xf.i(method, Intent.class)) {
                    ogo.b(method2);
                    if (xf.l(method2) && xf.i(method2, Boolean.TYPE)) {
                        ogo.b(method3);
                        if (xf.l(method3)) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 1:
                Class<?>[] clsArr = {Intent.class, ame$$ExternalSyntheticApiModelOutline0.m$21(), ame$$ExternalSyntheticApiModelOutline0.m$21(), ame$$ExternalSyntheticApiModelOutline0.m$21()};
                Class m$1 = ame$$ExternalSyntheticApiModelOutline0.m$1();
                Constructor declaredConstructor = m$1.getDeclaredConstructor(clsArr);
                Method method4 = m$1.getMethod("setDefaultSplitAttributes", ame$$ExternalSyntheticApiModelOutline0.m$3());
                Method method5 = m$1.getMethod("setFinishPrimaryWithPlaceholder", Integer.TYPE);
                Method method6 = m$1.getMethod("setTag", String.class);
                ogo.b(declaredConstructor);
                if (xf.j(declaredConstructor)) {
                    ogo.b(method4);
                    if (xf.l(method4) && xf.i(method4, ame$$ExternalSyntheticApiModelOutline0.m$1())) {
                        ogo.b(method5);
                        if (xf.l(method5) && xf.i(method5, ame$$ExternalSyntheticApiModelOutline0.m$1())) {
                            ogo.b(method6);
                            if (xf.l(method6)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                Class m$22 = ame$$ExternalSyntheticApiModelOutline0.m$22();
                Constructor declaredConstructor2 = m$22.getDeclaredConstructor(Float.TYPE);
                Method method7 = m$22.getMethod("getRatio", null);
                Method method8 = m$22.getMethod("splitEqually", null);
                Class m$23 = ame$$ExternalSyntheticApiModelOutline0.m$23();
                Constructor declaredConstructor3 = m$23.getDeclaredConstructor(ame$$ExternalSyntheticApiModelOutline0.m$9());
                Method method9 = m$23.getMethod("getFallbackSplitType", null);
                Constructor declaredConstructor4 = ame$$ExternalSyntheticApiModelOutline0.m$24().getDeclaredConstructor(null);
                ogo.b(declaredConstructor2);
                if (xf.j(declaredConstructor2)) {
                    ogo.b(method7);
                    if (xf.l(method7) && xf.i(method7, Float.TYPE)) {
                        ogo.b(declaredConstructor3);
                        if (xf.j(declaredConstructor3)) {
                            ogo.b(method8);
                            if (xf.l(method8) && xf.i(method8, ame$$ExternalSyntheticApiModelOutline0.m$22())) {
                                ogo.b(method9);
                                if (xf.l(method9) && xf.i(method9, ame$$ExternalSyntheticApiModelOutline0.m$9())) {
                                    ogo.b(declaredConstructor4);
                                    break;
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 3:
                Class m$27 = ame$$ExternalSyntheticApiModelOutline0.m$27();
                Method method10 = m$27.getMethod("getDimAreaBehavior", null);
                Method method11 = ame$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getWindowAttributes", null);
                Method method12 = ame$$ExternalSyntheticApiModelOutline0.m$10().getMethod("setWindowAttributes", ame$$ExternalSyntheticApiModelOutline0.m$27());
                ogo.b(method10);
                if (xf.l(method10) && xf.i(method10, Integer.TYPE)) {
                    ogo.b(method11);
                    if (xf.l(method11) && xf.i(method11, m$27)) {
                        ogo.b(method12);
                        if (xf.l(method12)) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 4:
                Method method13 = ame$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getAnimationParams", null);
                ogo.b(method13);
                if (!xf.l(method13) || !xf.i(method13, ame$$ExternalSyntheticApiModelOutline0.m$15())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.PRODUCT /* 5 */:
                Method method14 = ame$$ExternalSyntheticApiModelOutline0.m$25().getMethod("getDefaultSplitAttributes", null);
                ogo.b(method14);
                if (!xf.l(method14) || !xf.i(method14, ame$$ExternalSyntheticApiModelOutline0.m$3())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.SMS /* 6 */:
                Method method15 = ame$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getDividerAttributes", null);
                ogo.b(method15);
                if (!xf.l(method15) || !xf.i(method15, ame$$ExternalSyntheticApiModelOutline0.m$12())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.TEXT /* 7 */:
                Method method16 = ame$$ExternalSyntheticApiModelOutline0.m$26().getMethod("getFinishPrimaryWithPlaceholder", null);
                ogo.b(method16);
                if (!xf.l(method16) || !xf.i(method16, Integer.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 8:
                Method method17 = ame$$ExternalSyntheticApiModelOutline0.m$25().getMethod("getLayoutDirection", null);
                ogo.b(method17);
                if (!xf.l(method17) || !xf.i(method17, Integer.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.WIFI /* 9 */:
                Method method18 = ame$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getSplitAttributes", null);
                ogo.b(method18);
                if (!xf.l(method18) || !xf.i(method18, ame$$ExternalSyntheticApiModelOutline0.m$3())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.GEO /* 10 */:
                Method method19 = ame$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getSplitInfoToken", null);
                ogo.b(method19);
                if (!xf.l(method19) || !xf.i(method19, ame$$ExternalSyntheticApiModelOutline0.m$8())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.CALENDAR_EVENT /* 11 */:
                Method method20 = ame$$ExternalSyntheticApiModelOutline0.m$25().getMethod("getSplitRatio", null);
                ogo.b(method20);
                if (!xf.l(method20) || !xf.i(method20, Float.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.DRIVER_LICENSE /* 12 */:
                Method method21 = ame$$ExternalSyntheticApiModelOutline0.m$12().getMethod("isDraggingToFullscreenAllowed", null);
                ogo.b(method21);
                if (!xf.l(method21) || !xf.i(method21, Boolean.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.BOARDING_PASS /* 13 */:
                Method method22 = ame$$ExternalSyntheticApiModelOutline0.m$10().getMethod("setAnimationParams", ame$$ExternalSyntheticApiModelOutline0.m$15());
                ogo.b(method22);
                if (!xf.l(method22) || !xf.i(method22, ame$$ExternalSyntheticApiModelOutline0.m$10())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 14:
                Method method23 = ame$$ExternalSyntheticApiModelOutline0.m$10().getMethod("setDividerAttributes", ame$$ExternalSyntheticApiModelOutline0.m$12());
                ogo.b(method23);
                if (!xf.l(method23) || !xf.i(method23, ame$$ExternalSyntheticApiModelOutline0.m$10())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 15:
                Method method24 = ame$$ExternalSyntheticApiModelOutline0.m$14().getMethod("setDraggingToFullscreenAllowed", Boolean.TYPE);
                ogo.b(method24);
                if (!xf.l(method24) || !xf.i(method24, ame$$ExternalSyntheticApiModelOutline0.m$14())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Method method25 = ame$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getToken", null);
                ogo.b(method25);
                if (!xf.l(method25) || !xf.i(method25, IBinder.class)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
