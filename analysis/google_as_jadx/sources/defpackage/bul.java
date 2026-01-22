package defpackage;
/* compiled from: PG */
/* renamed from: bul  reason: default package */
/* loaded from: classes.dex */
final class bul extends ogp implements oft {
    final /* synthetic */ bum a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bul(bum bumVar, int i) {
        super(1);
        this.b = i;
        this.a = bumVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
            jbo jboVar = (jbo) obj;
            ogo.e(jboVar, "it");
            this.a.b.a(jboVar);
            return ocn.a;
        }
        jbw jbwVar = (jbw) obj;
        ogo.e(jbwVar, "it");
        this.a.b.b(lgq.m(jbwVar));
        return ocn.a;
    }
}
