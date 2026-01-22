package defpackage;

import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: lsr  reason: default package */
/* loaded from: classes.dex */
abstract class lsr implements ltb {
    public void c(char c) {
        b((byte) c);
        b((byte) (c >>> '\b'));
    }

    public void f(byte[] bArr, int i) {
        throw null;
    }

    public void g(byte[] bArr) {
        f(bArr, bArr.length);
    }

    @Override // defpackage.ltb
    public final ltb h(CharSequence charSequence, Charset charset) {
        g(charSequence.toString().getBytes(charset));
        return this;
    }

    @Override // defpackage.ltb
    public final void i(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            c(charSequence.charAt(i));
        }
    }
}
