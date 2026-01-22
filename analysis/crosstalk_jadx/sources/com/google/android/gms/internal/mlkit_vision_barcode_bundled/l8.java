package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class l8 extends h3 implements u4 {
    private static final l8 zza;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private f2 zzh = f2.f6535f;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        l8 l8Var = new l8();
        zza = l8Var;
        h3.B(l8.class, l8Var);
    }

    private l8() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 == 2) {
                l3 l3Var = k8.f6589a;
                return h3.y(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", j8.f6580a, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", l3Var, "zzn", l3Var, "zzo"});
            } else if (i11 != 3) {
                if (i11 != 4) {
                    if (i11 != 5) {
                        return null;
                    }
                    return zza;
                }
                return new h8(null);
            } else {
                return new l8();
            }
        }
        return (byte) 1;
    }
}
