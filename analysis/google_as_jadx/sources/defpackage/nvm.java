package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nvm  reason: default package */
/* loaded from: classes.dex */
public final class nvm implements Runnable {
    final /* synthetic */ nkf a;
    final /* synthetic */ npc b;
    final /* synthetic */ niy c;
    final /* synthetic */ nvy d;

    public nvm(nvy nvyVar, nkf nkfVar, npc npcVar, niy niyVar) {
        this.a = nkfVar;
        this.b = npcVar;
        this.c = niyVar;
        this.d = nvyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.z = true;
        this.d.v.a(this.a, this.b, this.c);
    }
}
