package defpackage;
/* compiled from: PG */
/* renamed from: lov  reason: default package */
/* loaded from: classes.dex */
final class lov extends loy {
    final /* synthetic */ loy a;
    final /* synthetic */ loy b;

    public lov(loy loyVar, loy loyVar2) {
        this.a = loyVar;
        this.b = loyVar2;
    }

    @Override // defpackage.loy
    public final void a() {
        try {
            this.a.a();
        } finally {
            this.b.a();
        }
    }
}
