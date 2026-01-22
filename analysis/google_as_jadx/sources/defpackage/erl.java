package defpackage;
/* compiled from: PG */
/* renamed from: erl  reason: default package */
/* loaded from: classes.dex */
final class erl extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erl(String str, int i) {
        super(1);
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        erf erfVar = (erf) obj;
        ogo.e(erfVar, "it");
        boolean z = false;
        if (ogo.i(erfVar.a, this.a) && erfVar.b == this.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
