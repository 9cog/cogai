package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class f6 extends g2 implements n3 {
    private static final f6 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        f6 f6Var = new f6();
        zzb = f6Var;
        g2.v(f6.class, f6Var);
    }

    private f6() {
    }

    public static /* synthetic */ void C(f6 f6Var, String str) {
        str.getClass();
        f6Var.zzd |= 1;
        f6Var.zze = str;
    }

    public static /* synthetic */ void D(f6 f6Var, String str) {
        str.getClass();
        f6Var.zzd |= 2;
        f6Var.zzf = str;
    }

    public static e6 E() {
        return (e6) zzb.k();
    }

    @Override // com.google.android.gms.internal.play_billing.g2
    public final Object z(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new e6(null);
                }
                return new f6();
            }
            return g2.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
