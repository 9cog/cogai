package defpackage;
/* compiled from: PG */
/* renamed from: lps  reason: default package */
/* loaded from: classes.dex */
public final class lps extends lpt {
    public static final lps a = new lps();

    private lps() {
    }

    @Override // defpackage.lpt
    public final int b() {
        return 0;
    }

    @Override // defpackage.lpt
    public final lot c(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // defpackage.lpt
    public final Object d(lot lotVar) {
        return null;
    }

    @Override // defpackage.lpt
    public final Object e(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }
}
