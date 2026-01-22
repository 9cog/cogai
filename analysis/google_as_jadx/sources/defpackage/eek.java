package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: eek  reason: default package */
/* loaded from: classes.dex */
public final class eek extends ogp implements oft {
    final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eek(int i) {
        super(1);
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ogo.e(entry, "<destruct>");
        double intValue = ((Number) entry.getValue()).intValue();
        return "[ " + ((String) entry.getKey()) + " = " + ((int) ((intValue / this.a) * 10.0d)) + "0% ]";
    }
}
