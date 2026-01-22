package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.WindowMetrics;
import androidx.window.extensions.layout.WindowLayoutInfo;
import com.google.android.libraries.barhopper.Barcode;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: anz  reason: default package */
/* loaded from: classes.dex */
public final class anz extends ogp implements ofi {
    private final /* synthetic */ int v;
    public static final anz u = new anz(20);
    public static final anz t = new anz(19);
    public static final anz s = new anz(18);
    public static final anz r = new anz(17);
    public static final anz q = new anz(16);
    public static final anz p = new anz(15);
    public static final anz o = new anz(14);
    public static final anz n = new anz(13);
    public static final anz m = new anz(12);
    public static final anz l = new anz(11);
    public static final anz k = new anz(10);
    public static final anz j = new anz(9);
    public static final anz i = new anz(8);
    public static final anz h = new anz(7);
    public static final anz g = new anz(6);
    public static final anz f = new anz(5);
    public static final anz e = new anz(4);
    public static final anz d = new anz(3);
    public static final anz c = new anz(2);
    public static final anz b = new anz(1);
    public static final anz a = new anz(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anz(int i2) {
        super(0);
        this.v = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02fe, code lost:
        if (defpackage.xf.i(r10, java.lang.String.class) != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03a7, code lost:
        if (defpackage.xf.i(r10, android.graphics.Rect.class) != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0425, code lost:
        if (defpackage.xf.i(r10, java.lang.Integer.TYPE) != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
        if (defpackage.xf.i(r1, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$1()) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x04d4, code lost:
        if (defpackage.xf.i(r0, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$14()) != false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x054a, code lost:
        if (defpackage.xf.i(r10, java.lang.Integer.TYPE) != false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05d1, code lost:
        if (defpackage.xf.i(r0, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$17()) != false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x065b, code lost:
        if (defpackage.xf.i(r2, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$10()) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06c0, code lost:
        if (defpackage.xf.k(r3) != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0723, code lost:
        if (defpackage.xf.i(r0, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$2()) != false) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00db, code lost:
        if (defpackage.xf.i(r10, java.lang.Boolean.TYPE) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0141, code lost:
        if (defpackage.xf.i(r0, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$5()) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0186, code lost:
        if (defpackage.xf.i(r0, defpackage.ame$$ExternalSyntheticApiModelOutline0.m$5()) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01da, code lost:
        if (defpackage.xf.i(r10, java.lang.Float.TYPE) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0267, code lost:
        if (defpackage.xf.l(r2) != false) goto L96;
     */
    @Override // defpackage.ofi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        boolean z = true;
        switch (this.v) {
            case 0:
                Method method = ame$$ExternalSyntheticApiModelOutline0.m$2().getMethod("setShouldAlwaysExpand", Boolean.TYPE);
                ogo.b(method);
                if (!xf.l(method) || !xf.i(method, ame$$ExternalSyntheticApiModelOutline0.m$2())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                Method method2 = ame$$ExternalSyntheticApiModelOutline0.m$7().getMethod("getActivityStackToken", null);
                ogo.b(method2);
                if (!xf.l(method2) || !xf.i(method2, ame$$ExternalSyntheticApiModelOutline0.m$19())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                Class<?>[] clsArr = {ame$$ExternalSyntheticApiModelOutline0.m$21(), ame$$ExternalSyntheticApiModelOutline0.m$21()};
                Class m$2 = ame$$ExternalSyntheticApiModelOutline0.m$2();
                Constructor declaredConstructor = m$2.getDeclaredConstructor(clsArr);
                Method method3 = m$2.getMethod("setTag", String.class);
                ogo.b(declaredConstructor);
                if (xf.j(declaredConstructor)) {
                    ogo.b(method3);
                    if (xf.l(method3)) {
                        break;
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 3:
                Method method4 = ame$$ExternalSyntheticApiModelOutline0.m$20().getMethod("shouldAlwaysExpand", null);
                ogo.b(method4);
                if (!xf.l(method4) || !xf.i(method4, Boolean.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                Class m$19 = ame$$ExternalSyntheticApiModelOutline0.m$19();
                Method method5 = m$19.getMethod("toBundle", null);
                Method method6 = m$19.getMethod("readFromBundle", Bundle.class);
                Method method7 = m$19.getMethod("createFromBinder", IBinder.class);
                Field declaredField = m$19.getDeclaredField("INVALID_ACTIVITY_STACK_TOKEN");
                ogo.b(method5);
                if (xf.l(method5) && xf.i(method5, Bundle.class)) {
                    ogo.b(method6);
                    if (xf.l(method6) && xf.i(method6, m$19)) {
                        ogo.b(method7);
                        if (xf.l(method7) && xf.i(method7, m$19)) {
                            ogo.b(declaredField);
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.PRODUCT /* 5 */:
                Class m$16 = ame$$ExternalSyntheticApiModelOutline0.m$16();
                Method method8 = m$16.getMethod("createColorBackground", Integer.TYPE);
                Field declaredField2 = m$16.getDeclaredField("ANIMATION_BACKGROUND_DEFAULT");
                Class m$18 = ame$$ExternalSyntheticApiModelOutline0.m$18();
                Method method9 = m$18.getMethod("getColor", null);
                Method method10 = ame$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getAnimationBackground", null);
                Method method11 = ame$$ExternalSyntheticApiModelOutline0.m$10().getMethod("setAnimationBackground", ame$$ExternalSyntheticApiModelOutline0.m$16());
                ogo.b(method8);
                if (xf.l(method8) && xf.i(method8, m$18)) {
                    ogo.b(declaredField2);
                    if (xf.k(declaredField2)) {
                        ogo.b(method9);
                        if (xf.l(method9) && xf.i(method9, Integer.TYPE)) {
                            ogo.b(method10);
                            if (xf.l(method10) && xf.i(method10, m$16)) {
                                ogo.b(method11);
                                if (xf.l(method11)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.SMS /* 6 */:
                Class m$17 = ame$$ExternalSyntheticApiModelOutline0.m$17();
                Method method12 = m$17.getMethod("setAnimationBackground", ame$$ExternalSyntheticApiModelOutline0.m$16());
                Method method13 = m$17.getMethod("setOpenAnimationResId", Integer.TYPE);
                Method method14 = m$17.getMethod("setCloseAnimationResId", Integer.TYPE);
                Method method15 = m$17.getMethod("setChangeAnimationResId", Integer.TYPE);
                ogo.b(method12);
                if (xf.l(method12) && xf.i(method12, ame$$ExternalSyntheticApiModelOutline0.m$17())) {
                    ogo.b(method13);
                    if (xf.l(method13) && xf.i(method13, ame$$ExternalSyntheticApiModelOutline0.m$17())) {
                        ogo.b(method14);
                        if (xf.l(method14) && xf.i(method14, ame$$ExternalSyntheticApiModelOutline0.m$17())) {
                            ogo.b(method15);
                            if (xf.l(method15)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.TEXT /* 7 */:
                Class m$15 = ame$$ExternalSyntheticApiModelOutline0.m$15();
                Field declaredField3 = m$15.getDeclaredField("DEFAULT_ANIMATION_RESOURCES_ID");
                Method method16 = m$15.getMethod("getAnimationBackground", null);
                Method method17 = m$15.getMethod("getOpenAnimationResId", null);
                Method method18 = m$15.getMethod("getCloseAnimationResId", null);
                Method method19 = m$15.getMethod("getChangeAnimationResId", null);
                ogo.b(declaredField3);
                if (xf.k(declaredField3)) {
                    ogo.b(method16);
                    if (xf.l(method16) && xf.i(method16, ame$$ExternalSyntheticApiModelOutline0.m$16())) {
                        ogo.b(method17);
                        if (xf.l(method17) && xf.i(method17, Integer.TYPE)) {
                            ogo.b(method18);
                            if (xf.l(method18) && xf.i(method18, Integer.TYPE)) {
                                ogo.b(method19);
                                if (xf.l(method19)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 8:
                Class m$14 = ame$$ExternalSyntheticApiModelOutline0.m$14();
                Constructor declaredConstructor2 = m$14.getDeclaredConstructor(Integer.TYPE);
                Constructor declaredConstructor3 = m$14.getDeclaredConstructor(ame$$ExternalSyntheticApiModelOutline0.m$12());
                Method method20 = m$14.getMethod("setWidthDp", Integer.TYPE);
                Method method21 = m$14.getMethod("setPrimaryMinRatio", Float.TYPE);
                Method method22 = m$14.getMethod("setPrimaryMaxRatio", Float.TYPE);
                Method method23 = m$14.getMethod("setDividerColor", Integer.TYPE);
                ogo.b(declaredConstructor2);
                if (xf.j(declaredConstructor2)) {
                    ogo.b(declaredConstructor3);
                    if (xf.j(declaredConstructor3)) {
                        ogo.b(method20);
                        if (xf.l(method20) && xf.i(method20, ame$$ExternalSyntheticApiModelOutline0.m$14())) {
                            ogo.b(method21);
                            if (xf.l(method21) && xf.i(method21, ame$$ExternalSyntheticApiModelOutline0.m$14())) {
                                ogo.b(method22);
                                if (xf.l(method22) && xf.i(method22, ame$$ExternalSyntheticApiModelOutline0.m$14())) {
                                    ogo.b(method23);
                                    if (xf.l(method23)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.WIFI /* 9 */:
                Class m$12 = ame$$ExternalSyntheticApiModelOutline0.m$12();
                Method method24 = m$12.getMethod("getDividerType", null);
                Method method25 = m$12.getMethod("getWidthDp", null);
                Method method26 = m$12.getMethod("getPrimaryMinRatio", null);
                Method method27 = m$12.getMethod("getPrimaryMaxRatio", null);
                Method method28 = m$12.getMethod("getDividerColor", null);
                ogo.b(method24);
                if (xf.l(method24) && xf.i(method24, Integer.TYPE)) {
                    ogo.b(method25);
                    if (xf.l(method25) && xf.i(method25, Integer.TYPE)) {
                        ogo.b(method26);
                        if (xf.l(method26) && xf.i(method26, Float.TYPE)) {
                            ogo.b(method27);
                            if (xf.l(method27) && xf.i(method27, Float.TYPE)) {
                                ogo.b(method28);
                                if (xf.l(method28)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.GEO /* 10 */:
                Class m$13 = ame$$ExternalSyntheticApiModelOutline0.m$13();
                Method method29 = m$13.getMethod("getActivity", null);
                Method method30 = m$13.getMethod("isEmbedded", null);
                Method method31 = m$13.getMethod("getTaskBounds", null);
                Method method32 = m$13.getMethod("getActivityStackBounds", null);
                ogo.b(method29);
                if (xf.l(method29) && xf.i(method29, Activity.class)) {
                    ogo.b(method30);
                    if (xf.l(method30) && xf.i(method30, Boolean.TYPE)) {
                        ogo.b(method31);
                        if (xf.l(method31) && xf.i(method31, Rect.class)) {
                            ogo.b(method32);
                            if (xf.l(method32)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.CALENDAR_EVENT /* 11 */:
                Method method33 = ann.class.getMethod("a", ano.class);
                ogo.b(method33);
                if (!xf.l(method33) || !xf.i(method33, ann.class)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.DRIVER_LICENSE /* 12 */:
                Method method34 = anq.class.getMethod("a", null);
                ogo.b(method34);
                if (!xf.l(method34) || !xf.i(method34, String.class)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.BOARDING_PASS /* 13 */:
                Class m$11 = ame$$ExternalSyntheticApiModelOutline0.m$11();
                Method method35 = m$11.getMethod("getParentWindowMetrics", null);
                Method method36 = m$11.getMethod("getParentConfiguration", null);
                Method method37 = m$11.getMethod("getDefaultSplitAttributes", null);
                Method method38 = m$11.getMethod("areDefaultConstraintsSatisfied", null);
                Method method39 = m$11.getMethod("getParentWindowLayoutInfo", null);
                Method method40 = m$11.getMethod("getSplitRuleTag", null);
                ogo.b(method35);
                if (xf.l(method35) && xf.i(method35, WindowMetrics.class)) {
                    ogo.b(method36);
                    if (xf.l(method36) && xf.i(method36, Configuration.class)) {
                        ogo.b(method37);
                        if (xf.l(method37) && xf.i(method37, ame$$ExternalSyntheticApiModelOutline0.m$3())) {
                            ogo.b(method38);
                            if (xf.l(method38) && xf.i(method38, Boolean.TYPE)) {
                                ogo.b(method39);
                                if (xf.l(method39) && xf.i(method39, WindowLayoutInfo.class)) {
                                    ogo.b(method40);
                                    if (xf.l(method40)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 14:
                Class m$3 = ame$$ExternalSyntheticApiModelOutline0.m$3();
                Method method41 = m$3.getMethod("getLayoutDirection", null);
                Method method42 = m$3.getMethod("getSplitType", null);
                Class m$10 = ame$$ExternalSyntheticApiModelOutline0.m$10();
                Method method43 = m$10.getMethod("setSplitType", ame$$ExternalSyntheticApiModelOutline0.m$9());
                Method method44 = m$10.getMethod("setLayoutDirection", Integer.TYPE);
                ogo.b(method41);
                if (xf.l(method41) && xf.i(method41, Integer.TYPE)) {
                    ogo.b(method42);
                    if (xf.l(method42) && xf.i(method42, ame$$ExternalSyntheticApiModelOutline0.m$9())) {
                        ogo.b(method43);
                        if (xf.l(method43)) {
                            ogo.b(method44);
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 15:
                Class m$8 = ame$$ExternalSyntheticApiModelOutline0.m$8();
                Method method45 = m$8.getMethod("createFromBinder", IBinder.class);
                ogo.b(method45);
                if (!xf.l(method45) || !xf.i(method45, m$8)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                Class m$6 = ame$$ExternalSyntheticApiModelOutline0.m$6();
                Method method46 = m$6.getMethod("getPrimaryActivityStack", null);
                Method method47 = m$6.getMethod("getSecondaryActivityStack", null);
                Method method48 = m$6.getMethod("getSplitRatio", null);
                ogo.b(method46);
                if (xf.l(method46) && xf.i(method46, ame$$ExternalSyntheticApiModelOutline0.m$7())) {
                    ogo.b(method47);
                    if (xf.l(method47) && xf.i(method47, ame$$ExternalSyntheticApiModelOutline0.m$7())) {
                        ogo.b(method48);
                        if (xf.l(method48)) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 17:
                Class m$5 = ame$$ExternalSyntheticApiModelOutline0.m$5();
                Method method49 = m$5.getMethod("setSplitRatio", Float.TYPE);
                Method method50 = m$5.getMethod("setLayoutDirection", Integer.TYPE);
                ogo.b(method49);
                if (xf.l(method49) && xf.i(method49, ame$$ExternalSyntheticApiModelOutline0.m$5())) {
                    ogo.b(method50);
                    if (xf.l(method50)) {
                        break;
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 18:
                Class<?>[] clsArr2 = {ame$$ExternalSyntheticApiModelOutline0.m$21(), ame$$ExternalSyntheticApiModelOutline0.m$21(), ame$$ExternalSyntheticApiModelOutline0.m$21()};
                Class m$52 = ame$$ExternalSyntheticApiModelOutline0.m$5();
                Constructor declaredConstructor4 = m$52.getDeclaredConstructor(clsArr2);
                Method method51 = m$52.getMethod("setDefaultSplitAttributes", ame$$ExternalSyntheticApiModelOutline0.m$3());
                Method method52 = m$52.getMethod("setTag", String.class);
                ogo.b(declaredConstructor4);
                if (xf.j(declaredConstructor4)) {
                    ogo.b(method51);
                    if (xf.l(method51) && xf.i(method51, ame$$ExternalSyntheticApiModelOutline0.m$5())) {
                        ogo.b(method52);
                        if (xf.l(method52)) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 19:
                Class m$4 = ame$$ExternalSyntheticApiModelOutline0.m$4();
                Method method53 = m$4.getMethod("getFinishPrimaryWithSecondary", null);
                Method method54 = m$4.getMethod("getFinishSecondaryWithPrimary", null);
                Method method55 = m$4.getMethod("shouldClearTop", null);
                ogo.b(method53);
                if (xf.l(method53) && xf.i(method53, Integer.TYPE)) {
                    ogo.b(method54);
                    if (xf.l(method54) && xf.i(method54, Integer.TYPE)) {
                        ogo.b(method55);
                        if (xf.l(method55)) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                Class m$1 = ame$$ExternalSyntheticApiModelOutline0.m$1();
                Method method56 = m$1.getMethod("setSplitRatio", Float.TYPE);
                Method method57 = m$1.getMethod("setLayoutDirection", Integer.TYPE);
                Method method58 = m$1.getMethod("setSticky", Boolean.TYPE);
                Method method59 = m$1.getMethod("setFinishPrimaryWithSecondary", Integer.TYPE);
                ogo.b(method56);
                if (xf.l(method56) && xf.i(method56, ame$$ExternalSyntheticApiModelOutline0.m$1())) {
                    ogo.b(method57);
                    if (xf.l(method57) && xf.i(method57, ame$$ExternalSyntheticApiModelOutline0.m$1())) {
                        ogo.b(method58);
                        if (xf.l(method58) && xf.i(method58, ame$$ExternalSyntheticApiModelOutline0.m$1())) {
                            ogo.b(method59);
                            if (xf.l(method59)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
        }
    }
}
