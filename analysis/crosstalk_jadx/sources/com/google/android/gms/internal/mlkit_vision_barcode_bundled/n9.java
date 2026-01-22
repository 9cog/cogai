package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class n9 extends d3 {
    private static final n9 zzd;
    private byte zze = 2;

    static {
        n9 n9Var = new n9();
        zzd = n9Var;
        h3.B(n9.class, n9Var);
    }

    private n9() {
    }

    public static n9 K() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            this.zze = obj == null ? (byte) 0 : (byte) 1;
                            return null;
                        }
                        return zzd;
                    }
                    return new m9(null);
                }
                return new n9();
            }
            return h3.y(zzd, "\u0003\u0000", null);
        }
        return Byte.valueOf(this.zze);
    }
}
