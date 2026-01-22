package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class y2 extends a3 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ y2(x2 x2Var) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.a3
    public final void a(Object obj, long j10) {
        ((n2) y4.k(obj, j10)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.a3
    public final void b(Object obj, Object obj2, long j10) {
        n2 n2Var = (n2) y4.k(obj, j10);
        n2 n2Var2 = (n2) y4.k(obj2, j10);
        int size = n2Var.size();
        int size2 = n2Var2.size();
        if (size > 0 && size2 > 0) {
            if (!n2Var.a()) {
                n2Var = n2Var.e(size2 + size);
            }
            n2Var.addAll(n2Var2);
        }
        if (size > 0) {
            n2Var2 = n2Var;
        }
        y4.x(obj, j10, n2Var2);
    }
}
