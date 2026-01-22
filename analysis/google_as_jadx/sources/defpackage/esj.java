package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: esj  reason: default package */
/* loaded from: classes.dex */
public final class esj extends ogp implements oft {
    final /* synthetic */ oft a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esj(oft oftVar, Object obj, int i) {
        super(1);
        this.c = i;
        this.a = oftVar;
        this.b = obj;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            euk eukVar = (euk) obj;
            ogo.e(eukVar, "it");
            return (Boolean) this.a.a(eukVar.a((Context) this.b));
        }
        etz etzVar = (etz) obj;
        ogo.e(etzVar, "it");
        return (Boolean) this.a.a(etzVar.a((fau) this.b));
    }
}
