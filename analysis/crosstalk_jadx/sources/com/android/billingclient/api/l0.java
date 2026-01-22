package com.android.billingclient.api;
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6163a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ l0(c2.n0 n0Var) {
    }

    public final l0 a() {
        this.f6163a = true;
        return this;
    }

    public final m0 b() {
        if (this.f6163a) {
            return new m0(true, false, null);
        }
        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
    }
}
