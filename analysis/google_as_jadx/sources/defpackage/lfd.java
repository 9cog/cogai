package defpackage;
/* compiled from: PG */
/* renamed from: lfd  reason: default package */
/* loaded from: classes.dex */
final class lfd extends lfc {
    final /* synthetic */ lff a;
    private final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfd(lff lffVar, int i) {
        super(lffVar.d[i]);
        this.a = lffVar;
        this.b = i;
    }

    @Override // defpackage.lfc
    public final lgy a() {
        return this.a.c;
    }

    @Override // defpackage.lfc
    public final Object b(int i) {
        return this.a.f[this.b][i];
    }

    @Override // defpackage.lgy
    public final boolean c() {
        return true;
    }

    @Override // defpackage.lfc, defpackage.lgw, defpackage.lgy
    public Object writeReplace() {
        return super.writeReplace();
    }
}
