package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class p6 extends g2 implements n3 {
    private static final p6 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private f6 zzg;
    private i6 zzh;

    static {
        p6 p6Var = new p6();
        zzb = p6Var;
        g2.v(p6.class, p6Var);
    }

    private p6() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void C(p6 p6Var, w6 w6Var) {
        p6Var.zzf = w6Var;
        p6Var.zze = 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void D(p6 p6Var, b6 b6Var) {
        p6Var.zzf = b6Var;
        p6Var.zze = 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void E(p6 p6Var, i6 i6Var) {
        i6Var.getClass();
        p6Var.zzh = i6Var;
        p6Var.zzd |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void F(p6 p6Var, f6 f6Var) {
        p6Var.zzg = f6Var;
        p6Var.zzd |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void G(p6 p6Var, k5 k5Var) {
        p6Var.zzf = k5Var;
        p6Var.zze = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void H(p6 p6Var, o5 o5Var) {
        p6Var.zzf = o5Var;
        p6Var.zze = 3;
    }

    public static o6 I() {
        return (o6) zzb.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
                    return new o6(null);
                }
                return new p6();
            }
            return g2.s(zzb, "\u0001\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", k5.class, o5.class, w6.class, b6.class, "zzh"});
        }
        return (byte) 1;
    }
}
