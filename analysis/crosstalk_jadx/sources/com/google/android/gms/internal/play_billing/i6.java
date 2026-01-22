package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class i6 extends g2 implements n3 {
    private static final i6 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        i6 i6Var = new i6();
        zzb = i6Var;
        g2.v(i6.class, i6Var);
    }

    private i6() {
    }

    public static /* synthetic */ void C(i6 i6Var, boolean z9) {
        i6Var.zzd |= 2;
        i6Var.zzf = false;
    }

    public static h6 D() {
        return (h6) zzb.k();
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
                    return new h6(null);
                }
                return new i6();
            }
            return g2.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
