package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class m6 extends g2 implements n3 {
    private static final m6 zzb;
    private int zzd;
    private int zze;

    static {
        m6 m6Var = new m6();
        zzb = m6Var;
        g2.v(m6.class, m6Var);
    }

    private m6() {
    }

    public static /* synthetic */ void C(m6 m6Var, int i10) {
        m6Var.zze = i10 - 1;
        m6Var.zzd |= 1;
    }

    public static k6 D() {
        return (k6) zzb.k();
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
                    return new k6(null);
                }
                return new m6();
            }
            return g2.s(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", l6.f6851a});
        }
        return (byte) 1;
    }
}
