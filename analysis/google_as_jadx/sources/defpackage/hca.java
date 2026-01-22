package defpackage;
/* compiled from: PG */
/* renamed from: hca  reason: default package */
/* loaded from: classes.dex */
public final class hca extends ogp implements oft {
    final /* synthetic */ hcb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hca(hcb hcbVar) {
        super(1);
        this.a = hcbVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        jdy jdyVar = (jdy) obj;
        ogo.e(jdyVar, "it");
        if (this.a.f.containsKey(Long.valueOf(jdyVar.c))) {
            hcb hcbVar = this.a;
            mbc mbcVar = (mbc) hcbVar.f.remove(Long.valueOf(jdyVar.c));
            if (mbcVar != null) {
                mbcVar.d(Boolean.valueOf(jdyVar.d));
            }
        }
        return ocn.a;
    }
}
