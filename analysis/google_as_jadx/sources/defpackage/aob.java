package defpackage;

import android.app.Activity;
import android.os.IBinder;
import com.google.android.libraries.barhopper.Barcode;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aob  reason: default package */
/* loaded from: classes.dex */
public final class aob extends ogp implements ofi {
    final /* synthetic */ anm a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aob(anm anmVar, int i) {
        super(0);
        this.b = i;
        this.a = anmVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x009e, code lost:
        if (defpackage.xf.l(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01ad, code lost:
        if (defpackage.xf.l(r6) != false) goto L45;
     */
    @Override // defpackage.ofi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        boolean z = true;
        Class cls = null;
        switch (this.b) {
            case 0:
                Method method = this.a.c().getMethod("clearEmbeddedActivityWindowInfoCallback", null);
                ogo.b(method);
                return Boolean.valueOf(xf.l(method));
            case 1:
                Method method2 = ((bdx) this.a.c).k().getMethod("getActivityEmbeddingComponent", null);
                Class c = this.a.c();
                ogo.b(method2);
                if (!xf.l(method2) || !xf.i(method2, c)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                Method method3 = this.a.c().getMethod("clearSplitInfoCallback", null);
                ogo.b(method3);
                return Boolean.valueOf(xf.l(method3));
            case 3:
                Method method4 = this.a.c().getMethod("getEmbeddedActivityWindowInfo", Activity.class);
                ogo.b(method4);
                if (!xf.l(method4) || !xf.i(method4, ame$$ExternalSyntheticApiModelOutline0.m$13())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                Method method5 = this.a.c().getMethod("invalidateTopVisibleSplitAttributes", null);
                ogo.b(method5);
                return Boolean.valueOf(xf.l(method5));
            case Barcode.PRODUCT /* 5 */:
                Method method6 = this.a.c().getMethod("isActivityEmbedded", Activity.class);
                ogo.b(method6);
                if (!xf.l(method6) || !xf.i(method6, Boolean.TYPE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Barcode.SMS /* 6 */:
                Method method7 = ame$$ExternalSyntheticApiModelOutline0.m$28().getMethod("isSticky", null);
                Method method8 = this.a.c().getMethod("pinTopActivityStack", Integer.TYPE, ame$$ExternalSyntheticApiModelOutline0.m$28());
                Method method9 = this.a.c().getMethod("unpinTopActivityStack", Integer.TYPE);
                ogo.b(method7);
                if (xf.l(method7) && xf.i(method7, Boolean.TYPE)) {
                    ogo.b(method8);
                    if (xf.l(method8) && xf.i(method8, Boolean.TYPE)) {
                        ogo.b(method9);
                        break;
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.TEXT /* 7 */:
                Method method10 = this.a.c().getMethod("registerActivityStackCallback", Executor.class, ame$$ExternalSyntheticApiModelOutline0.m$29());
                ogo.b(method10);
                return Boolean.valueOf(xf.l(method10));
            case 8:
                Method method11 = this.a.c().getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, ame$$ExternalSyntheticApiModelOutline0.m$29());
                ogo.b(method11);
                return Boolean.valueOf(xf.l(method11));
            case Barcode.WIFI /* 9 */:
                Method method12 = this.a.c().getMethod("setEmbeddingRules", Set.class);
                ogo.b(method12);
                return Boolean.valueOf(xf.l(method12));
            case Barcode.GEO /* 10 */:
                try {
                    cls = ((amd) this.a.d).a();
                } catch (ClassNotFoundException unused) {
                }
                if (cls == null) {
                    return false;
                }
                Method method13 = this.a.c().getMethod("setSplitInfoCallback", cls);
                ogo.b(method13);
                return Boolean.valueOf(xf.l(method13));
            case Barcode.CALENDAR_EVENT /* 11 */:
                Method method14 = this.a.c().getMethod("setSplitInfoCallback", ame$$ExternalSyntheticApiModelOutline0.m$29());
                ogo.b(method14);
                return Boolean.valueOf(xf.l(method14));
            case Barcode.DRIVER_LICENSE /* 12 */:
                Method method15 = this.a.c().getMethod("setSplitAttributesCalculator", ame$$ExternalSyntheticApiModelOutline0.m$30());
                Method method16 = this.a.c().getMethod("clearSplitAttributesCalculator", null);
                ogo.b(method15);
                if (xf.l(method15)) {
                    ogo.b(method16);
                    break;
                }
                z = false;
                return Boolean.valueOf(z);
            case Barcode.BOARDING_PASS /* 13 */:
                Method method17 = this.a.c().getMethod("unregisterActivityStackCallback", ame$$ExternalSyntheticApiModelOutline0.m$29());
                ogo.b(method17);
                return Boolean.valueOf(xf.l(method17));
            case 14:
                Method method18 = this.a.c().getMethod("updateSplitAttributes", IBinder.class, ame$$ExternalSyntheticApiModelOutline0.m$3());
                ogo.b(method18);
                return Boolean.valueOf(xf.l(method18));
            default:
                Method method19 = this.a.c().getMethod("updateSplitAttributes", ame$$ExternalSyntheticApiModelOutline0.m$8(), ame$$ExternalSyntheticApiModelOutline0.m$3());
                ogo.b(method19);
                return Boolean.valueOf(xf.l(method19));
        }
    }
}
