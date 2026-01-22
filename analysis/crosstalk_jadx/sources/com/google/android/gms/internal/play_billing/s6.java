package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class s6 extends g2 implements n3 {
    private static final s6 zzb;
    private int zzd;
    private int zzf;
    private n2 zze = g2.p();
    private String zzg = "";

    static {
        s6 s6Var = new s6();
        zzb = s6Var;
        g2.v(s6.class, s6Var);
    }

    private s6() {
    }

    public static /* synthetic */ void C(s6 s6Var, Iterable iterable) {
        n2 n2Var = s6Var.zze;
        if (!n2Var.a()) {
            s6Var.zze = g2.q(n2Var);
        }
        o0.g(iterable, s6Var.zze);
    }

    public static /* synthetic */ void D(s6 s6Var, int i10) {
        s6Var.zzd |= 1;
        s6Var.zzf = i10;
    }

    public static /* synthetic */ void E(s6 s6Var, String str) {
        str.getClass();
        s6Var.zzd |= 2;
        s6Var.zzg = str;
    }

    public static r6 F() {
        return (r6) zzb.k();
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
                    return new r6(null);
                }
                return new s6();
            }
            return g2.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
