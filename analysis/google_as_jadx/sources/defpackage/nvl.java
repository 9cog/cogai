package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nvl  reason: default package */
/* loaded from: classes.dex */
public final class nvl implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nvl(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                ((nvf) this.a).f.z = true;
                nvy nvyVar = ((nvf) this.a).f;
                npd npdVar = nvyVar.v;
                nzn nznVar = nvyVar.E;
                Object obj = nznVar.b;
                nkf nkfVar = (nkf) obj;
                npdVar.a(nkfVar, (npc) nznVar.c, (niy) nznVar.a);
                return;
            } else if (i == 2) {
                ((nvv) this.a).b.z = true;
                nvy nvyVar2 = ((nvv) this.a).b;
                npd npdVar2 = nvyVar2.v;
                nzn nznVar2 = nvyVar2.E;
                Object obj2 = nznVar2.b;
                nkf nkfVar2 = (nkf) obj2;
                npdVar2.a(nkfVar2, (npc) nznVar2.c, (niy) nznVar2.a);
                return;
            } else {
                nvy nvyVar3 = ((nvv) this.a).b;
                if (!nvyVar3.z) {
                    nvyVar3.v.e();
                    return;
                }
                return;
            }
        }
        nvy nvyVar4 = (nvy) this.a;
        if (!nvyVar4.z) {
            nvyVar4.v.e();
        }
    }
}
