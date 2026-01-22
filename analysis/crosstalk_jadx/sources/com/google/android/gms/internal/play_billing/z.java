package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class z extends c0 {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f6977a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // com.google.android.gms.internal.play_billing.c0
    public final g0 b(char c10) {
        this.f6977a.putChar(c10);
        try {
            c(this.f6977a.array(), 0, 2);
            return this;
        } finally {
            this.f6977a.clear();
        }
    }

    protected abstract void c(byte[] bArr, int i10, int i11);
}
