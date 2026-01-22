package g6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.u4;
/* loaded from: classes.dex */
public final class o0 extends h3 implements u4 {
    private static final o0 zza;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        o0 o0Var = new o0();
        zza = o0Var;
        h3.B(o0.class, o0Var);
    }

    private o0() {
    }

    public static o0 J() {
        return zza;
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
                    return new k0(null);
                }
                return new o0();
            }
            return h3.y(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", m0.f8988a, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }

    public final String K() {
        return this.zzf;
    }

    public final String L() {
        return this.zzh;
    }

    public final String M() {
        return this.zzg;
    }

    public final int N() {
        int a10 = n0.a(this.zze);
        if (a10 == 0) {
            return 1;
        }
        return a10;
    }
}
