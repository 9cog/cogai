package defpackage;
/* compiled from: PG */
/* renamed from: fcz  reason: default package */
/* loaded from: classes.dex */
final class fcz extends ogp implements ofx {
    final /* synthetic */ fdb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcz(fdb fdbVar) {
        super(2);
        this.a = fdbVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        ogo.e(str, "key");
        if (ogo.i(str, "echo_pref_key_deduping_workspace_0_enabled")) {
            this.a.a = booleanValue;
        }
        return ocn.a;
    }
}
