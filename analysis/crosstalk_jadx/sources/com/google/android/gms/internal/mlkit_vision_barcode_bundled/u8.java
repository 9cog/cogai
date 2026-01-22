package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class u8 extends h3 implements u4 {
    private static final u8 zza;
    private int zzd;
    private p3 zze = h3.v();
    private w8 zzf;
    private c7 zzg;

    static {
        u8 u8Var = new u8();
        zza = u8Var;
        h3.B(u8.class, u8Var);
    }

    private u8() {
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
                    return new t8(null);
                }
                return new u8();
            }
            return h3.y(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", g9.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
