package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class o5 extends g2 implements n3 {
    private static final o5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;

    static {
        o5 o5Var = new o5();
        zzb = o5Var;
        g2.v(o5.class, o5Var);
    }

    private o5() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void C(o5 o5Var, m6 m6Var) {
        m6Var.getClass();
        o5Var.zzf = m6Var;
        o5Var.zze = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void D(o5 o5Var, int i10) {
        o5Var.zzg = i10 - 1;
        o5Var.zzd |= 1;
    }

    public static n5 E() {
        return (n5) zzb.k();
    }

    @Override // com.google.android.gms.internal.play_billing.g2
    protected final Object z(int i10, Object obj, Object obj2) {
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
                    return new n5(null);
                }
                return new o5();
            }
            return g2.s(zzb, "\u0001\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", l5.f6850a, m6.class});
        }
        return (byte) 1;
    }
}
