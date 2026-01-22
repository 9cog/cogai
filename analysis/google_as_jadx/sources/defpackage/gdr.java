package defpackage;

import android.os.RemoteException;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: gdr  reason: default package */
/* loaded from: classes.dex */
final class gdr implements maa {
    final /* synthetic */ foo a;
    final /* synthetic */ gca b;
    final /* synthetic */ gdc c;
    final /* synthetic */ gdt d;

    public gdr(gdt gdtVar, foo fooVar, gca gcaVar, gdc gdcVar) {
        this.a = fooVar;
        this.b = gcaVar;
        this.c = gdcVar;
        this.d = gdtVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$1", "onFailure", 207, "ScreenProcessorManagerImpl.java")).s("Encountered exception fetching resources.");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0192  */
    @Override // defpackage.maa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void b(Object obj) {
        eil f;
        fnq fnqVar;
        int i;
        gca gcaVar;
        boolean z;
        int i2;
        foo fooVar;
        int i3;
        lgq lgqVar;
        boolean z2;
        gca gcaVar2 = (gca) obj;
        if (gcaVar2 == null) {
            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$1", "onSuccess", 161, "ScreenProcessorManagerImpl.java")).s("-- ScreenInput is null");
        } else if (this.d.i(this.a, this.b, this.c)) {
            gdt gdtVar = this.d;
            foo fooVar2 = this.a;
            gdc gdcVar = this.c;
            eil f2 = gdtVar.f("PARSE_CONTENTS");
            ArrayList<out> arrayList = new ArrayList();
            lgq lgqVar2 = (lgq) gdtVar.g.get(gdcVar);
            int size = lgqVar2.size();
            int i4 = 0;
            while (true) {
                Long l = null;
                if (i4 >= size) {
                    break;
                }
                lnr listIterator = ((lgq) ((gcd) lgqVar2.get(i4)).e()).listIterator();
                while (true) {
                    i2 = i4 + 1;
                    if (listIterator.hasNext()) {
                        gcb gcbVar = (gcb) listIterator.next();
                        Optional empty = Optional.empty();
                        if (gcbVar.a().a != null) {
                            empty = Optional.of(new egy(gdtVar.c, gcbVar.a().a, l));
                        }
                        Optional optional = empty;
                        long epochMilli = hnd.K().toEpochMilli();
                        lgq lgqVar3 = lgqVar2;
                        int i5 = size;
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 642, "ScreenProcessorManagerImpl.java")).v("Running parseContents of %s", gcbVar);
                        lgq lgqVar4 = lmc.a;
                        f = gdtVar.f("PARSE__".concat(String.valueOf(gcbVar.b())));
                        try {
                            lgqVar = gcbVar.e(gdtVar.m, gcaVar2, fooVar2);
                            f.f();
                            fooVar = fooVar2;
                            i3 = i4;
                            z2 = false;
                        } finally {
                            try {
                                ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 660, "ScreenProcessorManagerImpl.java")).t("Found %d ContentGroups", ((lmc) lgqVar).c);
                                arrayList.addAll(lgqVar);
                                ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 662, "ScreenProcessorManagerImpl.java")).F("%s.parseContents took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                                if (!z2) {
                                }
                                lgqVar2 = lgqVar3;
                                size = i5;
                                fooVar2 = fooVar;
                                i4 = i3;
                                l = null;
                            } finally {
                            }
                        }
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 660, "ScreenProcessorManagerImpl.java")).t("Found %d ContentGroups", ((lmc) lgqVar).c);
                        arrayList.addAll(lgqVar);
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 662, "ScreenProcessorManagerImpl.java")).F("%s.parseContents took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                        if (!z2) {
                            optional.ifPresent(new gdg(1));
                        } else {
                            optional.ifPresent(new gdg(0));
                        }
                        lgqVar2 = lgqVar3;
                        size = i5;
                        fooVar2 = fooVar;
                        i4 = i3;
                        l = null;
                    }
                }
                i4 = i2;
            }
            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleParseContents", 672, "ScreenProcessorManagerImpl.java")).t("Found %d ContentGroups total", arrayList.size());
            lph lphVar = gdw.a;
            int i6 = 0;
            for (out outVar : arrayList) {
                outVar.a = i6;
                ArrayList arrayList2 = new ArrayList();
                for (fow fowVar : DesugarCollections.unmodifiableList(((fnp) ((mns) outVar.b).b).c)) {
                    mns builder = fowVar.toBuilder();
                    int i7 = outVar.a;
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    fow fowVar2 = (fow) builder.b;
                    fowVar2.b |= 32;
                    fowVar2.h = i7;
                    arrayList2.add((fow) builder.m());
                }
                mns mnsVar = (mns) outVar.b;
                if (!mnsVar.b.isMutable()) {
                    mnsVar.o();
                }
                ((fnp) mnsVar.b).c = fnp.emptyProtobufList();
                ((mns) outVar.b).t(arrayList2);
                i6++;
            }
            f2.f();
            gdt gdtVar2 = this.d;
            foo fooVar3 = this.a;
            gca gcaVar3 = this.b;
            gdc gdcVar2 = this.c;
            f = gdtVar2.f("SUGGEST_SELECTIONS");
            lgq j = lgq.j(arrayList);
            long j2 = fooVar3.c;
            mns createBuilder = fnq.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            String str = gcaVar3.d;
            mnz mnzVar = createBuilder.b;
            fnq fnqVar2 = (fnq) mnzVar;
            str.getClass();
            fnqVar2.b |= 1;
            fnqVar2.c = str;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar3 = (fnq) createBuilder.b;
            fnqVar3.b |= 2;
            fnqVar3.d = j2;
            ArrayList<gce> arrayList3 = new ArrayList();
            lgq lgqVar5 = (lgq) gdtVar2.g.get(gdcVar2);
            int size2 = lgqVar5.size();
            int i8 = 0;
            while (i8 < size2) {
                lnr listIterator2 = ((lgq) ((gcd) lgqVar5.get(i8)).e()).listIterator();
                while (true) {
                    i = i8 + 1;
                    if (listIterator2.hasNext()) {
                        gcb gcbVar2 = (gcb) listIterator2.next();
                        Optional empty2 = Optional.empty();
                        gcbVar2.a();
                        long epochMilli2 = hnd.K().toEpochMilli();
                        lgq lgqVar6 = lgqVar5;
                        int i9 = size2;
                        int i10 = i8;
                        lnr lnrVar = listIterator2;
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 697, "ScreenProcessorManagerImpl.java")).v("Running suggestSelections of %s", gcbVar2);
                        f = gdtVar2.f("SUGGEST_".concat(String.valueOf(gcbVar2.b())));
                        try {
                            try {
                                arrayList3.addAll(gcbVar2.d(gcaVar2));
                                f.f();
                                gcaVar = gcaVar2;
                                z = false;
                            } catch (Throwable unused) {
                                gcaVar = gcaVar2;
                                ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 707, "ScreenProcessorManagerImpl.java")).v("%s.suggestSelections failed", gcbVar2.b());
                                gdtVar2.m.E(String.format("%s.suggestSelections failed", gcbVar2.b()));
                                f.f();
                                z = true;
                            }
                            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 714, "ScreenProcessorManagerImpl.java")).t("Found %d Selections", Collection.EL.stream(arrayList3).map(new gdh(0)).mapToInt(new ToIntFunction() { // from class: gdi
                                @Override // java.util.function.ToIntFunction
                                public final int applyAsInt(Object obj2) {
                                    if (r1 != 0) {
                                        return ((lgq) obj2).size();
                                    }
                                    return ((List) obj2).size();
                                }
                            }).sum());
                            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 717, "ScreenProcessorManagerImpl.java")).F("%s.suggestSelections took %d ms", gcbVar2, hnd.K().toEpochMilli() - epochMilli2);
                            if (z) {
                                empty2.ifPresent(new gdg(1));
                            } else {
                                empty2.ifPresent(new gdg(0));
                            }
                            lgqVar5 = lgqVar6;
                            size2 = i9;
                            i8 = i10;
                            listIterator2 = lnrVar;
                            gcaVar2 = gcaVar;
                        } finally {
                        }
                    }
                }
                i8 = i;
            }
            HashMap hashMap = new HashMap();
            for (int i11 = 0; i11 < j.size(); i11++) {
                hashMap.put(Integer.valueOf(i11), ((out) j.get(i11)).b);
            }
            for (gce gceVar : arrayList3) {
                if (hashMap.containsKey(Integer.valueOf(gceVar.a()))) {
                    mns mnsVar2 = (mns) hashMap.get(Integer.valueOf(gceVar.a()));
                    lgq b = gceVar.b();
                    if (!mnsVar2.b.isMutable()) {
                        mnsVar2.o();
                    }
                    fnp fnpVar = (fnp) mnsVar2.b;
                    fnp fnpVar2 = fnp.a;
                    fnpVar.b();
                    mmh.addAll(b, fnpVar.d);
                }
            }
            createBuilder.v((List) Collection.EL.stream(hashMap.values()).map(new gdh(1)).collect(Collectors.toCollection(new Supplier() { // from class: gdk
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new ArrayList();
                }
            })));
            fph fphVar = (fph) ((mns) gdtVar2.m.a).m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar4 = (fnq) createBuilder.b;
            fphVar.getClass();
            fnqVar4.i = fphVar;
            fnqVar4.b |= 32;
            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 746, "ScreenProcessorManagerImpl.java")).t("Found %d Selections total", Collection.EL.stream(DesugarCollections.unmodifiableList(fnqVar4.e)).map(new gdh(2)).mapToInt(new ToIntFunction() { // from class: gdi
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj2) {
                    if (r1 != 0) {
                        return ((lgq) obj2).size();
                    }
                    return ((List) obj2).size();
                }
            }).sum());
            if (gdw.a.m().S()) {
                for (fnp fnpVar3 : DesugarCollections.unmodifiableList(((fnq) createBuilder.b).e)) {
                    for (fnt fntVar : fnpVar3.d) {
                        String str2 = "";
                        for (Integer num : fntVar.c) {
                            str2 = str2.concat(String.valueOf(((fow) fnpVar3.c.get(num.intValue())).d));
                        }
                        ((lpe) gdw.a.m().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils", "printContentGroups", 118, "ScreenProcessorManagerUtils.java")).v("Chips -- Selection: %s", str2);
                    }
                }
            }
            if (j.size() != ((fnq) createBuilder.b).e.size()) {
                ((lpe) ((lpe) gdt.a.g()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "handleSuggestSelections", 750, "ScreenProcessorManagerImpl.java")).s("OverviewService#binder#suggestSelections: Number of ContentGroups passed in does not equal number of ContentGroups with Selections.");
                fnqVar = null;
            } else {
                fnqVar = (fnq) createBuilder.m();
            }
            if (fnqVar != null) {
                try {
                    synchronized (this.d) {
                        gcq gcqVar = (gcq) this.d.h.get(this.c);
                        gca gcaVar4 = this.b;
                        gcqVar.b(gcaVar4.k, gcaVar4.i, gcaVar4.j, doz.E(doz.Y(fnqVar), this.b.g.intValue()), this.c);
                    }
                } catch (RemoteException e) {
                    this.d.b.b(String.format("Overview.%s.RemoteException", "suggestSelections"));
                    ((lpe) ((lpe) ((lpe) gdt.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$1", "onSuccess", (char) 200, "ScreenProcessorManagerImpl.java")).s("OverviewService#binder#suggestSelections: remote failure.");
                }
            }
        }
    }
}
