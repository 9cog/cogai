package defpackage;
/* compiled from: PG */
/* renamed from: eey  reason: default package */
/* loaded from: classes.dex */
final class eey extends ogp implements ofi {
    final /* synthetic */ String a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eey(String str, int i) {
        super(0);
        this.b = i;
        this.a = str;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.b;
        String str = this.a;
        if (i != 0) {
            return eez.c(str, true);
        }
        return eez.c(str, false);
    }
}
