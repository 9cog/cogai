package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ltj  reason: default package */
/* loaded from: classes.dex */
final class ltj extends lsp {
    private final MessageDigest b;
    private final int c;
    private boolean d;

    public ltj(MessageDigest messageDigest, int i) {
        this.b = messageDigest;
        this.c = i;
    }

    private final void j() {
        hgz.an(!this.d, "Cannot re-use a Hasher after calling hash() on it");
    }

    @Override // defpackage.lsp
    protected final void a(byte b) {
        j();
        this.b.update(b);
    }

    @Override // defpackage.lsp
    protected final void e(byte[] bArr, int i) {
        j();
        this.b.update(bArr, 0, i);
    }

    @Override // defpackage.ltb
    public final lsz n() {
        j();
        this.d = true;
        int i = this.c;
        if (i == this.b.getDigestLength()) {
            byte[] digest = this.b.digest();
            int i2 = lsz.b;
            return new lsw(digest);
        }
        byte[] copyOf = Arrays.copyOf(this.b.digest(), i);
        int i3 = lsz.b;
        return new lsw(copyOf);
    }
}
