package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jrn  reason: default package */
/* loaded from: classes.dex */
public final class jrn implements obb {
    private final int a;
    private final jrm b;

    public jrn(jrm jrmVar, int i) {
        this.b = jrmVar;
        this.a = i;
    }

    @Override // defpackage.obb
    public final void a(Object obj, obe obeVar) {
        int i = this.a;
        jrm jrmVar = this.b;
        if (i != 0) {
            jrmVar.b((jru) obj, obeVar);
        } else {
            jrmVar.a((jrs) obj, obeVar);
        }
    }
}
