package defpackage;

import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: nr  reason: default package */
/* loaded from: classes.dex */
final class nr extends ogp implements oft {
    final /* synthetic */ nx a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(nx nxVar, int i) {
        super(1);
        this.b = i;
        this.a = nxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Object obj2 = null;
        if (this.b != 0) {
            mx mxVar = (mx) obj;
            ogo.e(mxVar, "backEvent");
            nx nxVar = this.a;
            ocz oczVar = nxVar.a;
            ListIterator<E> listIterator = oczVar.listIterator(oczVar.a);
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object previous = listIterator.previous();
                if (((nq) previous).b) {
                    obj2 = previous;
                    break;
                }
            }
            nq nqVar = (nq) obj2;
            if (nxVar.b != null) {
                nxVar.b();
            }
            nxVar.b = nqVar;
            if (nqVar != null) {
                nqVar.d(mxVar);
            }
            return ocn.a;
        }
        mx mxVar2 = (mx) obj;
        ogo.e(mxVar2, "backEvent");
        nx nxVar2 = this.a;
        nq nqVar2 = nxVar2.b;
        if (nqVar2 == null) {
            ocz oczVar2 = nxVar2.a;
            ListIterator<E> listIterator2 = oczVar2.listIterator(oczVar2.a);
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                Object previous2 = listIterator2.previous();
                if (((nq) previous2).b) {
                    obj2 = previous2;
                    break;
                }
            }
            nqVar2 = (nq) obj2;
        }
        if (nqVar2 != null) {
            nqVar2.c(mxVar2);
        }
        return ocn.a;
    }
}
