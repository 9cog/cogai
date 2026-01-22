package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class q4 extends o4 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* synthetic */ int a(Object obj) {
        return ((p4) obj).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* synthetic */ int b(Object obj) {
        return ((p4) obj).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        g2 g2Var = (g2) obj;
        p4 p4Var = g2Var.zzc;
        if (p4Var == p4.c()) {
            p4 f10 = p4.f();
            g2Var.zzc = f10;
            return f10;
        }
        return p4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* synthetic */ Object d(Object obj) {
        return ((g2) obj).zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        if (p4.c().equals(obj2)) {
            return obj;
        }
        p4 p4Var = (p4) obj2;
        if (p4.c().equals(obj)) {
            return p4.e((p4) obj, p4Var);
        }
        ((p4) obj).d(p4Var);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* bridge */ /* synthetic */ void f(Object obj, int i10, long j10) {
        ((p4) obj).j(i10 << 3, Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final void g(Object obj) {
        ((g2) obj).zzc.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* synthetic */ void h(Object obj, Object obj2) {
        ((g2) obj).zzc = (p4) obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o4
    public final /* synthetic */ void i(Object obj, h5 h5Var) {
        ((p4) obj).k(h5Var);
    }
}
