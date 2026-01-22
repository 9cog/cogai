package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class ba extends h3 implements u4 {
    private static final ba zza;
    private int zzd;
    private c zze;

    static {
        ba baVar = new ba();
        zza = baVar;
        h3.B(ba.class, baVar);
    }

    private ba() {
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
                    return new aa(null);
                }
                return new ba();
            }
            return h3.y(zza, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        return (byte) 1;
    }
}
