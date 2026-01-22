package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lss  reason: default package */
/* loaded from: classes.dex */
public final class lss extends lsr {
    final lst a = new lst();
    final /* synthetic */ lsq b;

    public lss(lsq lsqVar) {
        this.b = lsqVar;
    }

    @Override // defpackage.ltb
    public final void b(byte b) {
        this.a.write(b);
    }

    @Override // defpackage.lsr
    public final void f(byte[] bArr, int i) {
        this.a.write(bArr, 0, i);
    }

    @Override // defpackage.ltb
    public final lsz n() {
        lst lstVar = this.a;
        return this.b.b(lstVar.b(), lstVar.a());
    }
}
