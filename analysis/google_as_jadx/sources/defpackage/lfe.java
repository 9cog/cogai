package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lfe  reason: default package */
/* loaded from: classes.dex */
public final class lfe extends lfc {
    final /* synthetic */ lff a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfe(lff lffVar) {
        super(lffVar.d.length);
        this.a = lffVar;
    }

    @Override // defpackage.lfc
    public final lgy a() {
        return this.a.b;
    }

    @Override // defpackage.lfc
    public final /* bridge */ /* synthetic */ Object b(int i) {
        return new lfd(this.a, i);
    }

    @Override // defpackage.lgy
    public final boolean c() {
        return false;
    }

    @Override // defpackage.lfc, defpackage.lgw, defpackage.lgy
    public Object writeReplace() {
        return super.writeReplace();
    }
}
