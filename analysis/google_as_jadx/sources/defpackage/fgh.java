package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: fgh  reason: default package */
/* loaded from: classes.dex */
final class fgh extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgh(String str, int i) {
        super(1);
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ogo.e(entry, "it");
        boolean z = false;
        if (ogo.i(((ewi) entry.getKey()).b, this.a) && ((ewi) entry.getKey()).d == this.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
