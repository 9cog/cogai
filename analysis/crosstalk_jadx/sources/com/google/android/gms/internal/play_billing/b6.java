package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class b6 extends g2 implements n3 {
    private static final m2 zzb = new v5();
    private static final b6 zzd;
    private int zze;
    private int zzg;
    private u5 zzj;
    private boolean zzk;
    private boolean zzl;
    private String zzf = "";
    private l2 zzh = g2.o();
    private n2 zzi = g2.p();

    static {
        b6 b6Var = new b6();
        zzd = b6Var;
        g2.v(b6.class, b6Var);
    }

    private b6() {
    }

    public static b6 C(byte[] bArr, s1 s1Var) {
        return (b6) g2.n(zzd, bArr, s1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void D(b6 b6Var, s6 s6Var) {
        s6Var.getClass();
        n2 n2Var = b6Var.zzi;
        if (!n2Var.a()) {
            b6Var.zzi = g2.q(n2Var);
        }
        b6Var.zzi.add(s6Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void E(b6 b6Var, u5 u5Var) {
        u5Var.getClass();
        b6Var.zzj = u5Var;
        b6Var.zze |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void F(b6 b6Var, boolean z9) {
        b6Var.zze |= 8;
        b6Var.zzk = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void G(b6 b6Var, boolean z9) {
        b6Var.zze |= 16;
        b6Var.zzl = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void H(b6 b6Var, Iterable iterable) {
        l2 l2Var = b6Var.zzh;
        if (!l2Var.a()) {
            int size = l2Var.size();
            b6Var.zzh = l2Var.q(size == 0 ? 10 : size + size);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b6Var.zzh.d(((y5) it.next()).zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void I(b6 b6Var, int i10) {
        b6Var.zzg = i10 - 1;
        b6Var.zze |= 2;
    }

    public static z5 J() {
        return (z5) zzd.k();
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
                        return zzd;
                    }
                    return new z5(null);
                }
                return new b6();
            }
            return g2.s(zzd, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zze", "zzf", "zzg", a6.f6772a, "zzh", x5.f6967a, "zzi", s6.class, "zzj", "zzk", "zzl"});
        }
        return (byte) 1;
    }
}
