package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class y7 extends h3 implements u4 {
    private static final y7 zza;
    private int zzd;
    private int zze;
    private r7 zzh;
    private int zzj;
    private int zzk;
    private p3 zzf = h3.v();
    private int zzg = -1;
    private String zzi = "";
    private n3 zzl = h3.u();
    private String zzm = "";

    static {
        y7 y7Var = new y7();
        zza = y7Var;
        h3.B(y7.class, y7Var);
    }

    private y7() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return null;
                        }
                        return zza;
                    }
                    return new v7(null);
                }
                return new y7();
            }
            return h3.y(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006", new Object[]{"zzd", "zze", u7.f6696a, "zzf", t7.class, "zzg", "zzh", "zzi", "zzj", w7.f6741a, "zzk", x7.f6752a, "zzl", "zzm"});
        }
        return (byte) 1;
    }
}
