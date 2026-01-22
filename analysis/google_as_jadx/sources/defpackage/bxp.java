package defpackage;
/* compiled from: PG */
/* renamed from: bxp  reason: default package */
/* loaded from: classes.dex */
final class bxp extends ogp implements oft {
    final /* synthetic */ okh a;
    final /* synthetic */ bxq b;
    final /* synthetic */ bxv c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxp(okh okhVar, bxq bxqVar, bxv bxvVar) {
        super(1);
        this.a = okhVar;
        this.b = bxqVar;
        this.c = bxvVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        fww fwwVar = (fww) obj;
        ogo.e(fwwVar, "conversationFragment");
        ogl.s(this.a, null, null, new bxo(fwwVar, this.b, this.c, null), 3);
        return ocn.a;
    }
}
