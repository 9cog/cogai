package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class s9 extends h3 implements u4 {
    private static final s9 zza;
    private int zzd;
    private n9 zzj;
    private byte zzk = 2;
    private n3 zze = h3.u();
    private m3 zzf = h3.r();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        s9 s9Var = new s9();
        zza = s9Var;
        h3.B(s9.class, s9Var);
    }

    private s9() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            this.zzk = obj == null ? (byte) 0 : (byte) 1;
                            return null;
                        }
                        return zza;
                    }
                    return new r9(null);
                }
                return new s9();
            }
            return h3.y(zza, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        return Byte.valueOf(this.zzk);
    }
}
