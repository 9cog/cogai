package com.google.android.apps.miphone.aiai.common.cpu;

import android.os.Build;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class CpuUtils {
    public static final lph a = fkx.a;
    public static final boolean b;
    public static final int c;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        if (r2.equals("sailfish") != false) goto L9;
     */
    static {
        boolean z;
        char c2 = 0;
        int i = 1;
        try {
            System.loadLibrary("cpuutils");
            z = true;
        } catch (UnsatisfiedLinkError e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/common/cpu/CpuUtils", "<clinit>", '/', "CpuUtils.java")).s("Native code library failed to load.");
            z = false;
        }
        b = z;
        String str = Build.DEVICE;
        switch (str.hashCode()) {
            case -1856917852:
                if (str.equals("sunfish")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1383418045:
                if (str.equals("bonito")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1081304973:
                if (str.equals("marlin")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -934887974:
                if (str.equals("redfin")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 109207500:
                if (str.equals("sargo")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 137697119:
                if (str.equals("bramble")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1857181129:
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                break;
            case 2:
            case 3:
            case 4:
            case Barcode.PRODUCT /* 5 */:
            case Barcode.SMS /* 6 */:
                i = 5;
                break;
            default:
                i = 3;
                break;
        }
        c = i;
    }

    public static native int setAffinityToSpecifiedCores(int i, int i2);
}
