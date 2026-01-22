package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class o8 extends h3 implements u4 {
    private static final o8 zza;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        o8 o8Var = new o8();
        zza = o8Var;
        h3.B(o8.class, o8Var);
    }

    private o8() {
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
                    return new n8(null);
                }
                return new o8();
            }
            return h3.y(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", m8.f6599a, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
