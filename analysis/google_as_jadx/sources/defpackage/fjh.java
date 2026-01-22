package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fjh  reason: default package */
/* loaded from: classes.dex */
public final class fjh extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ fjk c;
    final /* synthetic */ Instant d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjh(fjk fjkVar, Instant instant, oei oeiVar) {
        super(2, oeiVar);
        this.c = fjkVar;
        this.d = instant;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fjh) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0129, code lost:
        if (r10.d.l(r3, r9) == r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012f, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
        if (r10 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ogw ogwVar;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return ocn.a;
            }
            Object obj2 = this.a;
            obr.k(obj);
            ogwVar = obj2;
        } else {
            obr.k(obj);
            ogw ogwVar2 = new ogw();
            ogwVar2.a = new LinkedHashSet();
            fjk fjkVar = this.c;
            this.a = ogwVar2;
            this.b = 1;
            obj = fjkVar.e.f(this);
            ogwVar = ogwVar2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            if (((fcs) obj3).b == ews.SHARESHEET.s) {
                arrayList.add(obj3);
            }
        }
        Instant instant = this.d;
        ArrayList<fcs> arrayList2 = new ArrayList();
        for (Object obj4 : arrayList) {
            if (((fcs) obj4).d >= instant.toEpochMilli()) {
                arrayList2.add(obj4);
            }
        }
        fjk fjkVar2 = this.c;
        ArrayList<ewq> arrayList3 = new ArrayList();
        for (fcs fcsVar : arrayList2) {
            arrayList3.add(ewq.a.b(fjkVar2.c, fcsVar.e, null));
        }
        for (ewq ewqVar : arrayList3) {
            ewi ewiVar = ewqVar.b;
            if (ewqVar.f == ewz.b && ewiVar.a == evx.g) {
                ((Set) ogwVar.a).add(fjk.i(ewiVar));
            } else if (ewqVar.f == ewz.c) {
                List list = ewqVar.e;
                ArrayList<String> arrayList4 = new ArrayList();
                for (Object obj5 : list) {
                    if (ogy.z((String) obj5, "chooser_target")) {
                        arrayList4.add(obj5);
                    }
                }
                for (String str : arrayList4) {
                    ((Set) ogwVar.a).add(str);
                }
            }
        }
        fjk fjkVar3 = this.c;
        fjg fjgVar = new fjg(this.d, ogwVar);
        this.a = null;
        this.b = 2;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fjh(this.c, this.d, oeiVar);
    }
}
