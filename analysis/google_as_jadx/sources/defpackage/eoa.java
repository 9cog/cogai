package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: eoa  reason: default package */
/* loaded from: classes.dex */
public final class eoa implements eny {
    private final egr a;
    private final eob b;

    public eoa(egr egrVar, eob eobVar) {
        ogo.e(egrVar, "intelligenceStatsLog");
        this.a = egrVar;
        this.b = eobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
    @Override // defpackage.eny
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(enw enwVar, oei oeiVar) {
        enz enzVar;
        int i;
        enw enwVar2;
        if (oeiVar instanceof enz) {
            enzVar = (enz) oeiVar;
            int i2 = enzVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                enzVar.c = i2 - Integer.MIN_VALUE;
                Object obj = enzVar.a;
                oeq oeqVar = oeq.a;
                i = enzVar.c;
                if (i == 0) {
                    if (i == 1) {
                        this = enzVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    eob eobVar = this.b;
                    enzVar.d = this;
                    enzVar.c = 1;
                    obj = ((eog) eobVar).c(enwVar, enzVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                enwVar2 = (enw) obj;
                if (enwVar2.a.isEmpty()) {
                    List<env> list = enwVar2.a;
                    ArrayList arrayList = new ArrayList(obr.aC(list));
                    for (env envVar : list) {
                        mns createBuilder = bia.a.createBuilder();
                        ogo.e(createBuilder, "builder");
                        String str = envVar.a;
                        ogo.e(str, "value");
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar = createBuilder.b;
                        bia biaVar = (bia) mnzVar;
                        str.getClass();
                        biaVar.b |= 1;
                        biaVar.c = str;
                        long j = envVar.c;
                        if (!mnzVar.isMutable()) {
                            createBuilder.o();
                        }
                        bia biaVar2 = (bia) createBuilder.b;
                        biaVar2.b |= 2;
                        biaVar2.d = j;
                        mnz m = createBuilder.m();
                        ogo.d(m, "build(...)");
                        arrayList.add((bia) m);
                    }
                    mns createBuilder2 = bht.a.createBuilder();
                    ogo.e(createBuilder2, "builder");
                    mns createBuilder3 = bhz.a.createBuilder();
                    ogo.e(createBuilder3, "builder");
                    List unmodifiableList = DesugarCollections.unmodifiableList(((bhz) createBuilder3.b).b);
                    ogo.d(unmodifiableList, "getDirStatsList(...)");
                    new mqx(unmodifiableList);
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    bhz bhzVar = (bhz) createBuilder3.b;
                    moo mooVar = bhzVar.b;
                    if (!mooVar.c()) {
                        bhzVar.b = mnz.mutableCopy(mooVar);
                    }
                    mmh.addAll(arrayList, bhzVar.b);
                    mnz m2 = createBuilder3.m();
                    ogo.d(m2, "build(...)");
                    bhz bhzVar2 = (bhz) m2;
                    ogo.e(bhzVar2, "value");
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bht bhtVar = (bht) createBuilder2.b;
                    bhzVar2.getClass();
                    bhtVar.c = bhzVar2;
                    bhtVar.b |= 1;
                    mnz m3 = createBuilder2.m();
                    ogo.d(m3, "build(...)");
                    this.a.a((bht) m3);
                    return ocn.a;
                }
                return ocn.a;
            }
        }
        enzVar = new enz(this, oeiVar);
        Object obj2 = enzVar.a;
        oeq oeqVar2 = oeq.a;
        i = enzVar.c;
        if (i == 0) {
        }
        enwVar2 = (enw) obj2;
        if (enwVar2.a.isEmpty()) {
        }
    }
}
