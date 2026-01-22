package defpackage;
/* compiled from: PG */
/* renamed from: eju  reason: default package */
/* loaded from: classes.dex */
public final class eju implements ejd {
    private final lgq a;

    public eju(lgq lgqVar) {
        this.a = lgqVar;
    }

    @Override // defpackage.ejd
    public final void a(lwl lwlVar) {
        int i = 0;
        while (true) {
            lgq lgqVar = this.a;
            if (i < ((lmc) lgqVar).c) {
                ((ejd) lgqVar.get(i)).a(lwlVar);
                i++;
            } else {
                return;
            }
        }
    }
}
