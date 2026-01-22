package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
/* loaded from: classes.dex */
final class d0 extends e0 implements Serializable {

    /* renamed from: g  reason: collision with root package name */
    final byte[] f6783g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(byte[] bArr) {
        bArr.getClass();
        this.f6783g = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.e0
    public final int a() {
        byte[] bArr = this.f6783g;
        int length = bArr.length;
        if (length >= 4) {
            return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        }
        throw new IllegalStateException(c.a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
    }

    @Override // com.google.android.gms.internal.play_billing.e0
    public final int b() {
        return this.f6783g.length * 8;
    }

    @Override // com.google.android.gms.internal.play_billing.e0
    final boolean c(e0 e0Var) {
        if (this.f6783g.length != e0Var.d().length) {
            return false;
        }
        int i10 = 0;
        boolean z9 = true;
        while (true) {
            byte[] bArr = this.f6783g;
            if (i10 >= bArr.length) {
                return z9;
            }
            z9 &= bArr[i10] == e0Var.d()[i10];
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.e0
    public final byte[] d() {
        return this.f6783g;
    }
}
