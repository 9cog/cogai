package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public final class w6 extends g2 implements n3 {
    private static final w6 zzb;
    private int zzd;
    private int zze;

    static {
        w6 w6Var = new w6();
        zzb = w6Var;
        g2.v(w6.class, w6Var);
    }

    private w6() {
    }

    public static w6 B() {
        return zzb;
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
                    return new u6(null);
                }
                return new w6();
            }
            return g2.s(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", v6.f6956a});
        }
        return (byte) 1;
    }
}
