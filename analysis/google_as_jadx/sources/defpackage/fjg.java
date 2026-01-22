package defpackage;

import j$.time.Instant;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fjg  reason: default package */
/* loaded from: classes.dex */
public final class fjg extends ogp implements oft {
    final /* synthetic */ Instant a;
    final /* synthetic */ ogw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjg(Instant instant, ogw ogwVar) {
        super(1);
        this.a = instant;
        this.b = ogwVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewl ewlVar = (ewl) obj;
        ogo.e(ewlVar, "it");
        boolean z = false;
        if (ewlVar instanceof ewq) {
            ewq ewqVar = (ewq) ewlVar;
            if (ewqVar.g.compareTo(this.a) < 0 && ewqVar.f == ewz.b && ewqVar.b.a == evx.g && !((Set) this.b.a).contains(fjk.i(ewqVar.b))) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
