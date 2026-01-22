package defpackage;

import android.os.Build;
import android.os.SystemProperties;
/* compiled from: PG */
/* renamed from: ebw  reason: default package */
/* loaded from: classes.dex */
public final class ebw {
    private static final lph a = fkx.a;

    public static ebv a() {
        String str = SystemProperties.get("ro.boot.hardware.revision");
        String str2 = Build.HARDWARE;
        ebv ebvVar = ebv.STANDARD;
        String str3 = Build.SOC_MODEL;
        if (str3.equalsIgnoreCase("Tensor")) {
            if (str2.equals("oriole") && str.equals("PROTO1.0")) {
                ebvVar = ebv.A0;
            } else {
                ebvVar = ebv.B0;
            }
        } else if (str3.equalsIgnoreCase("GS201")) {
            ebvVar = ebv.C0;
        } else if (str3.equalsIgnoreCase("ZUMA") || str3.equalsIgnoreCase("Tensor G3") || str3.equalsIgnoreCase("ZUMAPRO") || str3.equalsIgnoreCase("Tensor G4")) {
            ebvVar = ebv.D0;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/chipinfo/ChipUtils", "getChipType", 55, "ChipUtils.java")).L("chip type: %s, hardware: %s, revision: %s, sdk: %d", ebvVar, str2, str, Integer.valueOf(Build.VERSION.SDK_INT));
        return ebvVar;
    }
}
