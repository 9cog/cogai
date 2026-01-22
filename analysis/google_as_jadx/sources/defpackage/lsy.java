package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lsy  reason: default package */
/* loaded from: classes.dex */
final class lsy extends lsz implements Serializable {
    private static final long serialVersionUID = 0;
    final long a;

    public lsy(long j) {
        this.a = j;
    }

    @Override // defpackage.lsz
    public final int a() {
        return (int) this.a;
    }

    @Override // defpackage.lsz
    public final int b() {
        return 64;
    }

    @Override // defpackage.lsz
    public final long c() {
        return this.a;
    }

    @Override // defpackage.lsz
    public final boolean d(lsz lszVar) {
        if (this.a == lszVar.c()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lsz
    public final byte[] e() {
        long j = this.a;
        return new byte[]{(byte) j, (byte) (j >> 8), (byte) (j >> 16), (byte) (j >> 24), (byte) (j >> 32), (byte) (j >> 40), (byte) (j >> 48), (byte) (j >> 56)};
    }
}
