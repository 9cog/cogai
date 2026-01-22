package defpackage;
/* compiled from: PG */
/* renamed from: ffn  reason: default package */
/* loaded from: classes.dex */
final class ffn extends ogp implements oft {
    final /* synthetic */ ffl a;
    final /* synthetic */ ffo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffn(ffl fflVar, ffo ffoVar) {
        super(1);
        this.a = fflVar;
        this.b = ffoVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "it");
        return Boolean.valueOf(!obr.aq(this.a.b, ((Number) this.b.b.a()).intValue()).contains(ewiVar));
    }
}
