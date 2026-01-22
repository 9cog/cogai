package defpackage;
/* compiled from: PG */
/* renamed from: jel  reason: default package */
/* loaded from: classes.dex */
public final class jel extends ogp implements ofx {
    final /* synthetic */ jfy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jel(jfy jfyVar) {
        super(2);
        this.a = jfyVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        ico icoVar = (ico) obj2;
        ogo.e((iyx) obj, "<unused var>");
        ogo.e(icoVar, "stream");
        return new jeg(icoVar, this.a);
    }
}
