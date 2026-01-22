package defpackage;

import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: lsq  reason: default package */
/* loaded from: classes.dex */
public class lsq implements lta {
    public lsq() {
    }

    @Override // defpackage.lta
    public final lsz a(CharSequence charSequence, Charset charset) {
        return c().h(charSequence, charset).n();
    }

    public lsz b(byte[] bArr, int i) {
        throw null;
    }

    @Override // defpackage.lta
    public ltb c() {
        hgz.aa(true);
        return new lss(this);
    }

    public lsq(byte[] bArr) {
        this();
    }
}
