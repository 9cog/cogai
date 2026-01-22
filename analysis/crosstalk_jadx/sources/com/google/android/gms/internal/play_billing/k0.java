package com.google.android.gms.internal.play_billing;

import java.security.MessageDigest;
import java.util.Arrays;
/* loaded from: classes.dex */
final class k0 extends z {

    /* renamed from: b  reason: collision with root package name */
    private final MessageDigest f6831b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6832c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f6833d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ k0(MessageDigest messageDigest, int i10, j0 j0Var) {
        this.f6831b = messageDigest;
        this.f6832c = i10;
    }

    private final void d() {
        if (!(!this.f6833d)) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
    }

    @Override // com.google.android.gms.internal.play_billing.g0
    public final e0 a() {
        d();
        this.f6833d = true;
        int i10 = this.f6832c;
        if (i10 == this.f6831b.getDigestLength()) {
            byte[] digest = this.f6831b.digest();
            int i11 = e0.f6788f;
            return new d0(digest);
        }
        byte[] copyOf = Arrays.copyOf(this.f6831b.digest(), i10);
        int i12 = e0.f6788f;
        return new d0(copyOf);
    }

    @Override // com.google.android.gms.internal.play_billing.z
    protected final void c(byte[] bArr, int i10, int i11) {
        d();
        this.f6831b.update(bArr, 0, 2);
    }
}
