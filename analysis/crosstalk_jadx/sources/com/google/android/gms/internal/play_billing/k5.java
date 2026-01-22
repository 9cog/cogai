package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class k5 extends g2 implements n3 {
    private static final k5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private u5 zzh;

    static {
        k5 k5Var = new k5();
        zzb = k5Var;
        g2.v(k5.class, k5Var);
    }

    private k5() {
    }

    public static k5 C(byte[] bArr, s1 s1Var) {
        return (k5) g2.n(zzb, bArr, s1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void D(k5 k5Var, u5 u5Var) {
        u5Var.getClass();
        k5Var.zzh = u5Var;
        k5Var.zzd |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void E(k5 k5Var, m6 m6Var) {
        m6Var.getClass();
        k5Var.zzf = m6Var;
        k5Var.zze = 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void F(k5 k5Var, int i10) {
        k5Var.zzg = i10 - 1;
        k5Var.zzd |= 1;
    }

    public static j5 G() {
        return (j5) zzb.k();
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
                    return new j5(null);
                }
                return new k5();
            }
            return g2.s(zzb, "\u0001\u0003\u0001\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", l5.f6850a, "zzh", m6.class});
        }
        return (byte) 1;
    }
}
