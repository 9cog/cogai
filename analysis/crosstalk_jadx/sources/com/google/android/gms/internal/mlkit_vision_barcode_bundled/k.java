package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public final class k extends h3 implements u4 {
    public static final g3 zza;
    private static final o3 zzd = new h();
    private static final k zze;
    private int zzf;
    private ba zzl;
    private n9 zzm;
    private byte zzn = 2;
    private String zzg = "";
    private String zzh = "";
    private n3 zzi = h3.u();
    private String zzj = "";
    private String zzk = "";

    static {
        k kVar = new k();
        zze = kVar;
        h3.B(k.class, kVar);
        zza = h3.m(n9.K(), kVar, kVar, null, 308676116, v6.zzk, k.class);
    }

    private k() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3
    public final Object H(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            this.zzn = obj == null ? (byte) 0 : (byte) 1;
                            return null;
                        }
                        return zze;
                    }
                    return new i(null);
                }
                return new k();
            }
            return h3.y(zze, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzf", "zzg", "zzh", "zzi", j.f6574a, "zzj", "zzk", "zzm", "zzl"});
        }
        return Byte.valueOf(this.zzn);
    }
}
