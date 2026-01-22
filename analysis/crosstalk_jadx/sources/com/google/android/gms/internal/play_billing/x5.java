package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class x5 implements k2 {

    /* renamed from: a  reason: collision with root package name */
    static final k2 f6967a = new x5();

    private x5() {
    }

    @Override // com.google.android.gms.internal.play_billing.k2
    public final boolean a(int i10) {
        y5 y5Var = y5.BROADCAST_ACTION_UNSPECIFIED;
        return (i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? null : y5.ALTERNATIVE_BILLING_ACTION : y5.LOCAL_PURCHASES_UPDATED_ACTION : y5.PURCHASES_UPDATED_ACTION : y5.BROADCAST_ACTION_UNSPECIFIED) != null;
    }
}
