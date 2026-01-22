package defpackage;

import java.util.Collection;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ezg  reason: default package */
/* loaded from: classes.dex */
public final class ezg extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ ezt c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezg(ezt eztVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = eztVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezg) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        if (r4.b.a(r3) != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        List list;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Object obj2 = this.a;
                obr.k(obj);
                list = obj2;
                list.addAll((Collection) obj);
                return ocn.a;
            }
            obr.k(obj);
        } else {
            obr.k(obj);
            ezt eztVar = this.c;
            this.b = 1;
        }
        ezt eztVar2 = this.c;
        List list2 = eztVar2.g;
        this.a = list2;
        this.b = 2;
        obj = eztVar2.q(this);
        if (obj != oeqVar) {
            list = list2;
            list.addAll((Collection) obj);
            return ocn.a;
        }
        return oeqVar;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ezg(this.c, oeiVar);
    }
}
