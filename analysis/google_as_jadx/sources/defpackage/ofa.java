package defpackage;

import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: ofa  reason: default package */
/* loaded from: classes.dex */
public final class ofa extends oez implements ogm, ofx {
    int a;
    final /* synthetic */ View b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofa(View view, oei oeiVar) {
        super(oeiVar);
        this.b = view;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ofa) c((oid) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r4 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
        if (r1.a(r5, r4) != r0) goto L9;
     */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        oid oidVar;
        oeq oeqVar = oeq.a;
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return ocn.a;
            }
            oidVar = (oid) this.c;
            obr.k(obj);
        } else {
            obr.k(obj);
            oidVar = (oid) this.c;
            View view = this.b;
            this.c = oidVar;
            this.a = 1;
        }
        View view2 = this.b;
        if (view2 instanceof ViewGroup) {
            ww wwVar = new ww((ViewGroup) view2, 0);
            this.c = null;
            this.a = 2;
            Object b = oidVar.b(wwVar.a(), this);
            if (b != oeq.a) {
                b = ocn.a;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ofa ofaVar = new ofa(this.b, oeiVar);
        ofaVar.c = obj;
        return ofaVar;
    }

    @Override // defpackage.ogm
    public final int i() {
        return 2;
    }

    @Override // defpackage.oev
    public final String toString() {
        if (this.l == null) {
            int i = ogx.a;
            String k = ogo.k(this);
            ogo.d(k, "renderLambdaToString(...)");
            return k;
        }
        return super.toString();
    }
}
