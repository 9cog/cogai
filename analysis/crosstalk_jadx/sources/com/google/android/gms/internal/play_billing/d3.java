package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class d3 implements k3 {

    /* renamed from: a  reason: collision with root package name */
    private final k3[] f6784a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d3(k3... k3VarArr) {
        this.f6784a = k3VarArr;
    }

    @Override // com.google.android.gms.internal.play_billing.k3
    public final j3 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            k3 k3Var = this.f6784a[i10];
            if (k3Var.b(cls)) {
                return k3Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.k3
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f6784a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
