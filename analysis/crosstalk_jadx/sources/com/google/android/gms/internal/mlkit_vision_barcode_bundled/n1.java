package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1;
import java.io.IOException;
/* loaded from: classes.dex */
public abstract class n1<MessageType extends n1<MessageType, BuilderType>, BuilderType extends m1<MessageType, BuilderType>> implements t4 {
    protected int zzb = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(n5 n5Var) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.t4
    public final f2 e() {
        try {
            int c10 = c();
            f2 f2Var = f2.f6535f;
            byte[] bArr = new byte[c10];
            n2 a10 = n2.a(bArr, 0, c10);
            f(a10);
            a10.b();
            return new b2(bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
