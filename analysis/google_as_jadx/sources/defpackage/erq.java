package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: erq  reason: default package */
/* loaded from: classes.dex */
public final class erq extends esc {
    final /* synthetic */ euc a;
    final /* synthetic */ Context b;
    private final Set i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erq(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, euc eucVar, Context context) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = eucVar;
        this.b = context;
        ogo.e(set, "listeners");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(lxuVar, "timeSource");
        ogo.e(okhVar, "scope");
        ogo.e(hdyVar, "configReader");
        this.i = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(erq erqVar, List list, int i, oei oeiVar) {
        erp erpVar;
        int i2;
        Object obj;
        List<ewl> list2;
        String str;
        Iterator it;
        String str2;
        String str3;
        CharSequence shortLabel;
        ComponentName activity;
        lnq it2;
        erq erqVar2 = erqVar;
        if (oeiVar instanceof erp) {
            erpVar = (erp) oeiVar;
            int i3 = erpVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                erpVar.d = i3 - Integer.MIN_VALUE;
                Object obj2 = erpVar.b;
                oeq oeqVar = oeq.a;
                i2 = erpVar.d;
                if (i2 == 0) {
                    if (i2 == 1) {
                        Object obj3 = erpVar.a;
                        erq erqVar3 = erpVar.e;
                        obr.k(obj2);
                        list2 = obj3;
                        erqVar2 = erqVar3;
                        obj = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    erpVar.e = erqVar2;
                    erpVar.a = list;
                    erpVar.d = 1;
                    ArrayList arrayList = new ArrayList(obr.aC(list));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ewo ewoVar = (ewo) it3.next();
                        ogo.e(ewoVar, "event");
                        ewi ewiVar = ewoVar.b;
                        String str4 = ewiVar.b;
                        String str5 = ewiVar.c;
                        int i4 = ewiVar.d;
                        ShortcutInfo shortcutInfo = ewiVar.e;
                        String str6 = null;
                        if (shortcutInfo != null) {
                            str = shortcutInfo.getId();
                        } else {
                            str = null;
                        }
                        if (shortcutInfo != null && (activity = shortcutInfo.getActivity()) != null) {
                            it = it3;
                            str2 = activity.flattenToShortString();
                        } else {
                            it = it3;
                            str2 = null;
                        }
                        if (shortcutInfo != null && (shortLabel = shortcutInfo.getShortLabel()) != null) {
                            str3 = shortLabel.toString();
                        } else {
                            str3 = null;
                        }
                        ete eteVar = new ete(str4, str5, i4, new evf(str, str2, str3, 1), ewiVar.a.j, 1);
                        long epochMilli = ewoVar.g.toEpochMilli();
                        int i5 = ewoVar.c.d;
                        int i6 = ewoVar.d;
                        int i7 = ewoVar.e;
                        ewf ewfVar = ewoVar.f;
                        if (ewfVar != null && ewfVar.b) {
                            str6 = ewfVar.a;
                        }
                        arrayList.add(new euk(eteVar, epochMilli, i5, i6, i7, str6, 1));
                        it3 = it;
                    }
                    Object c = erqVar2.a.c(arrayList, i, erpVar);
                    if (c != oeqVar) {
                        obj = c;
                        list2 = list;
                    } else {
                        return oeqVar;
                    }
                }
                if (((Number) obj).intValue() > 0) {
                    lnq it4 = ((lmi) erqVar2.i).iterator();
                    while (it4.hasNext()) {
                        ((esy) it4.next()).a();
                    }
                }
                it2 = ((lmi) erqVar2.i).iterator();
                while (it2.hasNext()) {
                    esy esyVar = (esy) it2.next();
                    for (ewl ewlVar : list2) {
                        esyVar.c();
                    }
                }
                return ocn.a;
            }
        }
        erpVar = new erp(erqVar2, oeiVar);
        Object obj22 = erpVar.b;
        oeq oeqVar2 = oeq.a;
        i2 = erpVar.d;
        if (i2 == 0) {
        }
        if (((Number) obj).intValue() > 0) {
        }
        it2 = ((lmi) erqVar2.i).iterator();
        while (it2.hasNext()) {
        }
        return ocn.a;
    }

    @Override // defpackage.esc
    public final boolean b() {
        return false;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esj(oftVar, this.b, 1), oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[LOOP:0: B:17:0x0051->B:19:0x0057, LOOP_END] */
    @Override // defpackage.esc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(oei oeiVar) {
        esd esdVar;
        int i;
        if (oeiVar instanceof esd) {
            esdVar = (esd) oeiVar;
            int i2 = esdVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esdVar.b = i2 - Integer.MIN_VALUE;
                Object obj = esdVar.a;
                oeq oeqVar = oeq.a;
                i = esdVar.b;
                if (i == 0) {
                    if (i == 1) {
                        this = esdVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    euc eucVar = this.a;
                    esdVar.d = this;
                    esdVar.b = 1;
                    obj = eucVar.b(esdVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<euk> iterable = (Iterable) obj;
                Context context = this.b;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (euk eukVar : iterable) {
                    arrayList.add(eukVar.a(context));
                }
                return arrayList;
            }
        }
        esdVar = new esd(this, oeiVar);
        Object obj2 = esdVar.a;
        oeq oeqVar2 = oeq.a;
        i = esdVar.b;
        if (i == 0) {
        }
        Iterable<euk> iterable2 = (Iterable) obj2;
        Context context2 = this.b;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
