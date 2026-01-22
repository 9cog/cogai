package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;
/* loaded from: classes.dex */
final class u2 extends t2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final int a(Map.Entry entry) {
        return ((f3) entry.getKey()).f6539e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final x2 b(Object obj) {
        return ((d3) obj).zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final x2 c(Object obj) {
        return ((d3) obj).I();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final Object d(s2 s2Var, t4 t4Var, int i10) {
        return s2Var.b(t4Var, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final void e(Object obj) {
        ((d3) obj).zza.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final void f(x6 x6Var, Map.Entry entry) {
        f3 f3Var = (f3) entry.getKey();
        v6 v6Var = v6.zza;
        switch (f3Var.f6540f.ordinal()) {
            case 0:
                x6Var.o(f3Var.f6539e, ((Double) entry.getValue()).doubleValue());
                return;
            case 1:
                x6Var.q(f3Var.f6539e, ((Float) entry.getValue()).floatValue());
                return;
            case 2:
                x6Var.h(f3Var.f6539e, ((Long) entry.getValue()).longValue());
                return;
            case 3:
                x6Var.M(f3Var.f6539e, ((Long) entry.getValue()).longValue());
                return;
            case 4:
                x6Var.n(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 5:
                x6Var.u(f3Var.f6539e, ((Long) entry.getValue()).longValue());
                return;
            case 6:
                x6Var.f(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 7:
                x6Var.g(f3Var.f6539e, ((Boolean) entry.getValue()).booleanValue());
                return;
            case 8:
                x6Var.v(f3Var.f6539e, (String) entry.getValue());
                return;
            case 9:
                x6Var.C(f3Var.f6539e, entry.getValue(), c5.a().b(entry.getValue().getClass()));
                return;
            case 10:
                x6Var.K(f3Var.f6539e, entry.getValue(), c5.a().b(entry.getValue().getClass()));
                return;
            case 11:
                x6Var.w(f3Var.f6539e, (f2) entry.getValue());
                return;
            case 12:
                x6Var.x(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 13:
                x6Var.n(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 14:
                x6Var.H(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 15:
                x6Var.B(f3Var.f6539e, ((Long) entry.getValue()).longValue());
                return;
            case 16:
                x6Var.J(f3Var.f6539e, ((Integer) entry.getValue()).intValue());
                return;
            case 17:
                x6Var.E(f3Var.f6539e, ((Long) entry.getValue()).longValue());
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2
    public final boolean g(t4 t4Var) {
        return t4Var instanceof d3;
    }
}
