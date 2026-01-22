package defpackage;
/* compiled from: PG */
/* renamed from: fem  reason: default package */
/* loaded from: classes.dex */
final class fem extends ogp implements ofx {
    final /* synthetic */ fet a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fem(fet fetVar) {
        super(2);
        this.a = fetVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        ogo.e(str, "key");
        if (ogo.i(str, "echo_pref_key_hotseat_shortcut_suggestions_enabled")) {
            this.a.d = booleanValue;
        }
        return ocn.a;
    }
}
