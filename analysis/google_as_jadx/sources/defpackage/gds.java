package defpackage;

import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generatedv2.EntitiesData;
import j$.util.Optional;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
/* compiled from: PG */
/* renamed from: gds  reason: default package */
/* loaded from: classes.dex */
final class gds implements maa {
    final /* synthetic */ gdc a;
    final /* synthetic */ fnq b;
    final /* synthetic */ foo c;
    final /* synthetic */ eil d;
    final /* synthetic */ gca e;
    final /* synthetic */ gdt f;
    final /* synthetic */ frd g;

    public gds(gdt gdtVar, gdc gdcVar, fnq fnqVar, foo fooVar, eil eilVar, frd frdVar, gca gcaVar) {
        this.a = gdcVar;
        this.b = fnqVar;
        this.c = fooVar;
        this.d = eilVar;
        this.g = frdVar;
        this.e = gcaVar;
        this.f = gdtVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) gdt.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onFailure", (char) 324, "ScreenProcessorManagerImpl.java")).s("Encountered exception classifying selections.");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f7  */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.maa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void b(Object obj) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        lnr lnrVar;
        Optional optional;
        boolean z;
        nzn nznVar;
        gca gcaVar;
        gca gcaVar2 = (gca) obj;
        ArrayList arrayList2 = new ArrayList();
        if (gcaVar2 != null) {
            lgq lgqVar = (lgq) this.f.g.get(this.a);
            int size = lgqVar.size();
            int i4 = 0;
            while (i4 < size) {
                lnr listIterator = ((lgq) ((gcd) lgqVar.get(i4)).e()).listIterator();
                gca gcaVar3 = gcaVar2;
                while (true) {
                    i = i4 + 1;
                    if (listIterator.hasNext()) {
                        gcb gcbVar = (gcb) listIterator.next();
                        Optional empty = Optional.empty();
                        if (gcbVar.a().b != null) {
                            empty = Optional.of(new egy(this.f.c, gcbVar.a().b, null));
                        }
                        Optional optional2 = empty;
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 252, "ScreenProcessorManagerImpl.java")).v("Running classifySelections of %s", gcbVar);
                        long epochMilli = hnd.K().toEpochMilli();
                        lgq lgqVar2 = lgqVar;
                        eil f = this.f.f("CLASSIFY__".concat(String.valueOf(gcbVar.b())));
                        try {
                            nznVar = this.f.m;
                            lgq lgqVar3 = lmc.a;
                            i2 = size;
                        } catch (Throwable th) {
                            th = th;
                            arrayList = arrayList2;
                            i2 = size;
                        }
                        try {
                            arrayList2.addAll(gcbVar.f(nznVar, this.b, gcaVar3, this.c));
                            gbz gbzVar = new gbz(gcaVar3);
                            gdt gdtVar = this.f;
                            StringWriter stringWriter = new StringWriter();
                            i3 = i4;
                            try {
                                PrintWriter printWriter = new PrintWriter(stringWriter);
                                lnrVar = listIterator;
                                try {
                                    gdtVar.k.g(printWriter);
                                    gdw.a(gdtVar.j, printWriter);
                                    gbzVar.h = stringWriter.toString();
                                    gca a = gbzVar.a();
                                    try {
                                        ((ftf) this.f.k.b).d = Integer.valueOf(arrayList2.size());
                                        gdt gdtVar2 = this.f;
                                        nzn nznVar2 = gdtVar2.m;
                                        Object obj2 = gdtVar2.k.b;
                                        ((ftf) obj2).a = a.e;
                                        ((ftf) obj2).g = lgy.h(((fhq) nznVar2.c).d);
                                        ((ftf) obj2).h = lgy.h(((fhq) nznVar2.c).a);
                                        hmg hmgVar = gdtVar2.k;
                                        Object obj3 = hmgVar.a;
                                        Object obj4 = hmgVar.b;
                                        Long l = ((ftf) obj4).a;
                                        gcaVar = a;
                                        try {
                                            Integer num = ((ftf) obj4).b;
                                            Integer num2 = ((ftf) obj4).c;
                                            Integer num3 = ((ftf) obj4).d;
                                            arrayList = arrayList2;
                                            try {
                                                String str = ((ftf) obj4).e;
                                                String str2 = ((ftf) obj4).f;
                                                lgy lgyVar = ((ftf) obj4).g;
                                                optional = optional2;
                                                try {
                                                    lgy lgyVar2 = ((ftf) obj4).h;
                                                    Integer num4 = ((ftf) obj4).i;
                                                    ((lfr) obj3).add(new ftg(l, num3, lgyVar, lgyVar2));
                                                    hmgVar.b = new ftf();
                                                    f.f();
                                                    gcaVar3 = gcaVar;
                                                    z = false;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    gcaVar3 = gcaVar;
                                                    try {
                                                        this.f.m.E("Error running classifySelections " + th.toString());
                                                        ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 277, "ScreenProcessorManagerImpl.java")).v("%s.classifySelections failed", gcbVar.b());
                                                        f.f();
                                                        z = true;
                                                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                                                        if (!z) {
                                                        }
                                                        lgqVar = lgqVar2;
                                                        size = i2;
                                                        i4 = i3;
                                                        listIterator = lnrVar;
                                                        arrayList2 = arrayList;
                                                    } catch (Throwable th3) {
                                                        f.f();
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                optional = optional2;
                                                gcaVar3 = gcaVar;
                                                this.f.m.E("Error running classifySelections " + th.toString());
                                                ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 277, "ScreenProcessorManagerImpl.java")).v("%s.classifySelections failed", gcbVar.b());
                                                f.f();
                                                z = true;
                                                ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                                                if (!z) {
                                                }
                                                lgqVar = lgqVar2;
                                                size = i2;
                                                i4 = i3;
                                                listIterator = lnrVar;
                                                arrayList2 = arrayList;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            arrayList = arrayList2;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        arrayList = arrayList2;
                                        gcaVar = a;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    arrayList = arrayList2;
                                    optional = optional2;
                                    this.f.m.E("Error running classifySelections " + th.toString());
                                    ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 277, "ScreenProcessorManagerImpl.java")).v("%s.classifySelections failed", gcbVar.b());
                                    f.f();
                                    z = true;
                                    ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                                    if (!z) {
                                    }
                                    lgqVar = lgqVar2;
                                    size = i2;
                                    i4 = i3;
                                    listIterator = lnrVar;
                                    arrayList2 = arrayList;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                arrayList = arrayList2;
                                lnrVar = listIterator;
                                optional = optional2;
                                this.f.m.E("Error running classifySelections " + th.toString());
                                ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 277, "ScreenProcessorManagerImpl.java")).v("%s.classifySelections failed", gcbVar.b());
                                f.f();
                                z = true;
                                ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                                if (!z) {
                                }
                                lgqVar = lgqVar2;
                                size = i2;
                                i4 = i3;
                                listIterator = lnrVar;
                                arrayList2 = arrayList;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            arrayList = arrayList2;
                            i3 = i4;
                            lnrVar = listIterator;
                            optional = optional2;
                            this.f.m.E("Error running classifySelections " + th.toString());
                            ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 277, "ScreenProcessorManagerImpl.java")).v("%s.classifySelections failed", gcbVar.b());
                            f.f();
                            z = true;
                            ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                            if (!z) {
                            }
                            lgqVar = lgqVar2;
                            size = i2;
                            i4 = i3;
                            listIterator = lnrVar;
                            arrayList2 = arrayList;
                        }
                        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 281, "ScreenProcessorManagerImpl.java")).F("%s.classifySelections took %d ms", gcbVar.getClass().getSimpleName(), hnd.K().toEpochMilli() - epochMilli);
                        if (!z) {
                            optional.ifPresent(new gdg(2));
                        } else {
                            optional.ifPresent(new gdg(3));
                        }
                        lgqVar = lgqVar2;
                        size = i2;
                        i4 = i3;
                        listIterator = lnrVar;
                        arrayList2 = arrayList;
                    }
                }
                gcaVar2 = gcaVar3;
                i4 = i;
            }
        }
        ArrayList<gbx> arrayList3 = arrayList2;
        this.d.f();
        if (this.a == gdc.CHIPS && ((fte) this.f.e.f()).j) {
            this.f.d.isPresent();
        }
        fph fphVar = (fph) ((mns) this.f.m.a).m();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        mns createBuilder = foy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        foy foyVar = (foy) createBuilder.b;
        fphVar.getClass();
        foyVar.j = fphVar;
        foyVar.b |= 64;
        for (gbx gbxVar : arrayList3) {
            createBuilder.q(gbxVar.a.a);
            hashMap.putAll(gbxVar.a.b);
            hashMap2.putAll(gbxVar.a.c);
        }
        EntitiesData create = EntitiesData.create(doz.ab((foy) createBuilder.m()), hashMap, hashMap2);
        ((lpe) gdt.a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", 303, "ScreenProcessorManagerImpl.java")).t("Found %d Entities", create.entities().e.size());
        try {
            this.g.b(doz.F(create, this.e.g.intValue(), ((fte) this.f.e.f()).m));
        } catch (RemoteException e) {
            this.f.b.b(String.format("Overview.%s.RemoteException", "getEntities"));
            ((lpe) ((lpe) ((lpe) gdt.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl$2", "onSuccess", (char) 317, "ScreenProcessorManagerImpl.java")).s("ScreenProcessorManagerImpl#classifyContentSelections: remote failure.");
        }
    }
}
