package defpackage;
/* compiled from: PG */
/* renamed from: ltp  reason: default package */
/* loaded from: classes.dex */
final class ltp implements Appendable {
    final /* synthetic */ Appendable b;
    final /* synthetic */ String c = "\n";
    int a = 64;

    public ltp(Appendable appendable) {
        this.b = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        if (this.a == 0) {
            this.b.append(this.c);
            this.a = 64;
        }
        this.b.append(c);
        this.a--;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
