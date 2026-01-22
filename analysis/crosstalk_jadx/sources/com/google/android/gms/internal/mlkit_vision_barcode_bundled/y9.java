package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class y9 extends h3 implements u4 {
    public static final g3 zza;
    private static final y9 zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private n9 zzh;
    private byte zzi = 2;

    static {
        y9 y9Var = new y9();
        zzd = y9Var;
        h3.B(y9.class, y9Var);
        zza = h3.m(n9.K(), y9Var, y9Var, null, 13258261, v6.zzk, y9.class);
    }

    private y9() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            this.zzi = obj == null ? (byte) 0 : (byte) 1;
                            return null;
                        }
                        return zzd;
                    }
                    return new x9(null);
                }
                return new y9();
            }
            return h3.y(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        return Byte.valueOf(this.zzi);
    }
}
