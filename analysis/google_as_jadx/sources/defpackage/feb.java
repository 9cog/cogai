package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: feb  reason: default package */
/* loaded from: classes.dex */
final class feb extends ogp implements oft {
    final /* synthetic */ List a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feb(List list) {
        super(1);
        this.a = list;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "candidate");
        boolean z = false;
        if (ewiVar instanceof ewi) {
            List list = this.a;
            String str = ewiVar.b;
            String str2 = ewiVar.c;
            if (list.contains(str + "/" + str2)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
