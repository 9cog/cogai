package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: cmn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmn implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cmn(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                List list = (List) obj;
                ((cmv) this.a).a.q();
                return null;
            }
            List list2 = (List) obj;
            cme cmeVar = new cme(0);
            Object obj2 = this.a;
            cmw cmwVar = (cmw) obj2;
            cmwVar.g.ifPresent(cmeVar);
            cmwVar.g.ifPresent(new cmf(obj2, 1));
            return null;
        }
        Void r5 = (Void) obj;
        return ((cmw) this.a).o();
    }
}
