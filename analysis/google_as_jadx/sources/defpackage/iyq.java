package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: iyq  reason: default package */
/* loaded from: classes.dex */
public final class iyq extends ogp implements oft {
    final /* synthetic */ Set a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iyq(Set set) {
        super(1);
        this.a = set;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izb izbVar = (izb) obj;
        ogo.e(izbVar, "it");
        return Boolean.valueOf(this.a.contains(izbVar.a().a));
    }
}
