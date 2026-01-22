package defpackage;
/* compiled from: PG */
/* renamed from: nqg  reason: default package */
/* loaded from: classes.dex */
final class nqg implements Runnable {
    final /* synthetic */ nkf a;
    final /* synthetic */ npc b;
    final /* synthetic */ niy c;
    final /* synthetic */ nqh d;

    public nqg(nqh nqhVar, nkf nkfVar, npc npcVar, niy niyVar) {
        this.a = nkfVar;
        this.b = npcVar;
        this.c = niyVar;
        this.d = nqhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.a(this.a, this.b, this.c);
    }
}
