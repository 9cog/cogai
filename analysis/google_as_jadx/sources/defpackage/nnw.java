package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nnw  reason: default package */
/* loaded from: classes.dex */
public final class nnw implements Runnable {
    final /* synthetic */ nkf a;
    final /* synthetic */ npc b;
    final /* synthetic */ niy c;
    final /* synthetic */ noa d;

    public nnw(noa noaVar, nkf nkfVar, npc npcVar, niy niyVar) {
        this.a = nkfVar;
        this.b = npcVar;
        this.c = niyVar;
        this.d = noaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.d(this.a, this.b, this.c);
    }
}
