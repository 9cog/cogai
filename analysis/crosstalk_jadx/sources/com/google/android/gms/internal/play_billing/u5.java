package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class u5 extends g2 implements n3 {
    private static final u5 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private String zzf = "";
    private String zzh = "";

    static {
        u5 u5Var = new u5();
        zzb = u5Var;
        g2.v(u5.class, u5Var);
    }

    private u5() {
    }

    public static /* synthetic */ void C(u5 u5Var, int i10) {
        u5Var.zzd |= 1;
        u5Var.zze = i10;
    }

    public static /* synthetic */ void D(u5 u5Var, String str) {
        str.getClass();
        u5Var.zzd |= 2;
        u5Var.zzf = str;
    }

    public static /* synthetic */ void E(u5 u5Var, String str) {
        u5Var.zzd |= 8;
        u5Var.zzh = str;
    }

    public static /* synthetic */ void F(u5 u5Var, int i10) {
        u5Var.zzg = i10 - 1;
        u5Var.zzd |= 4;
    }

    public static q5 G() {
        return (q5) zzb.k();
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
                    return new q5(null);
                }
                return new u5();
            }
            return g2.s(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", s5.f6927a, "zzh"});
        }
        return (byte) 1;
    }
}
