package defpackage;

import android.provider.DeviceConfig;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: ees  reason: default package */
/* loaded from: classes.dex */
public final class ees extends hdv {
    public static final ees a = new ees();

    static {
        try {
            String str = hej.DEVICE_PERSONALIZATION_SERVICES.e;
            nhh nhhVar = new nhh(null, null);
            nhhVar.i(1);
            nhhVar.h("aiai-bnd-exs-cnfg-%d");
            DeviceConfig.addOnPropertiesChangedListener(str, Executors.newSingleThreadExecutor(nhh.j(nhhVar)), new DeviceConfig.OnPropertiesChangedListener() { // from class: eeq
                public final void onPropertiesChanged(DeviceConfig.Properties properties) {
                    ees eesVar = ees.a;
                    ogo.e(properties, "it");
                    if (hfc.h(properties.getKeyset(), "BoundedExecutors__")) {
                        flj.a.l().s("Bounded executors experiment flags were changed");
                        ees.a.d();
                    }
                }
            });
        } catch (SecurityException unused) {
        }
        a.f();
    }

    private ees() {
    }

    private static final Object c(ofi ofiVar, Object obj) {
        try {
            return ofiVar.a();
        } catch (SecurityException unused) {
            return obj;
        }
    }

    private static final int e(hee heeVar) {
        return ((Number) c(new eer(heeVar, 0), heeVar.b)).intValue();
    }

    @Override // defpackage.hdv
    public final /* bridge */ /* synthetic */ Object a() {
        heb hebVar = eet.a;
        heb hebVar2 = eet.a;
        ogo.d(hebVar2, "<get-ENABLE>(...)");
        boolean booleanValue = ((Boolean) c(new eer(hebVar2, 1), hebVar2.b)).booleanValue();
        hee heeVar = eet.b;
        ogo.d(heeVar, "<get-QUEUE_LIMIT>(...)");
        int e = e(heeVar);
        hee heeVar2 = eet.c;
        ogo.d(heeVar2, "<get-EXCEPTION_ENTRIES_LIMIT>(...)");
        return new eep(booleanValue, e, e(heeVar2));
    }
}
