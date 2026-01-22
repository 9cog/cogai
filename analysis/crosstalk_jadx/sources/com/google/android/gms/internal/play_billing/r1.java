package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class r1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6909a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6910b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r1(Object obj, int i10) {
        this.f6909a = obj;
        this.f6910b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r1) {
            r1 r1Var = (r1) obj;
            return this.f6909a == r1Var.f6909a && this.f6910b == r1Var.f6910b;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6909a) * 65535) + this.f6910b;
    }
}
