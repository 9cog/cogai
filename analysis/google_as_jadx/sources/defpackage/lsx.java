package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lsx  reason: default package */
/* loaded from: classes.dex */
public final class lsx extends lsz implements Serializable {
    private static final long serialVersionUID = 0;
    public final int a;

    public lsx(int i) {
        this.a = i;
    }

    @Override // defpackage.lsz
    public final int a() {
        return this.a;
    }

    @Override // defpackage.lsz
    public final int b() {
        return 32;
    }

    @Override // defpackage.lsz
    public final long c() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // defpackage.lsz
    public final boolean d(lsz lszVar) {
        if (this.a == lszVar.a()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lsz
    public final byte[] e() {
        int i = this.a;
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }
}
