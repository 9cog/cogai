package defpackage;

import android.content.pm.ShortcutInfo;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.people.common.shortcut.Shortcut;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Map;
import j$.util.Map$Entry$CC;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: fbo  reason: default package */
/* loaded from: classes.dex */
public final class fbo implements fft {
    public static final /* synthetic */ int e = 0;
    private static final Integer f = 10;
    public final eyu a;
    public final mar b;
    final List c;
    final eyt d;
    private final fjf g;
    private final fce h;
    private final hdy i;
    private final egr j;
    private final Optional k;
    private final hdy l;
    private final hel m;

    public fbo(eyu eyuVar, fjf fjfVar, fce fceVar, mar marVar, hdy hdyVar, egr egrVar, Optional optional, hdy hdyVar2) {
        fbk fbkVar = new fbk(this);
        this.d = fbkVar;
        fbm fbmVar = new fbm(this);
        this.m = fbmVar;
        this.a = eyuVar;
        this.g = fjfVar;
        this.h = fceVar;
        this.b = marVar;
        this.i = hdyVar;
        this.j = egrVar;
        this.k = optional;
        this.l = hdyVar2;
        this.c = new ArrayList();
        if (((Boolean) eyuVar.d().c()).booleanValue()) {
            i();
        }
        eyuVar.f(ews.SHARESHEET, fbkVar);
        hdyVar.g(fbmVar);
    }

    @Override // defpackage.ffs
    public final int a() {
        throw null;
    }

    @Override // defpackage.fft
    public final ewx b(ewx ewxVar) {
        if (((gaa) this.i.f()).b) {
            String str = "com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl";
            String str2 = "predictAppShare";
            ((lpe) ((lpe) flu.a.f()).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl", "predictAppShare", 292, "EchoSharesheetPredictorImpl.java")).s("EchoSharesheetPredictorImpl predictAppShare");
            Stream filter = Collection.EL.stream(this.c).filter(new fbe(1));
            int i = lgq.d;
            List list = (List) filter.collect(led.a);
            fce fceVar = this.h;
            int i2 = 2;
            int l = fce.l(this.g.d());
            long epochMilli = Instant.now().toEpochMilli();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            fce.m(list, hashMap, hashMap2, hashMap3, l, epochMilli);
            fcb d = fce.d(hashMap2);
            fcb d2 = fce.d(hashMap3);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) Collection.EL.stream(ewxVar.b).filter(new fbe(2)).map(new fbf(0)).collect(led.a)).iterator();
            while (it.hasNext()) {
                ewi ewiVar = (ewi) it.next();
                String f2 = fce.f(ewiVar);
                if (!hashSet.contains(f2)) {
                    hashSet.add(f2);
                    String str3 = str;
                    ArrayList arrayList2 = arrayList;
                    hgz.B(ewiVar.b, f2, new fcd(ewiVar, fceVar.k(f2, hashMap, hashMap2, hashMap3, lmh.a, d, d2)), arrayList2);
                    arrayList = arrayList2;
                    i2 = i2;
                    fceVar = fceVar;
                    it = it;
                    str = str3;
                    hashSet = hashSet;
                    str2 = str2;
                }
            }
            lih A = hgz.A(arrayList);
            this.h.i(A, 0.1f);
            List list2 = (List) Collection.EL.stream(A.o()).sorted(new fbg(0)).map(new fbf(i2)).collect(led.a);
            ((lpe) ((lpe) flu.a.f()).j(str, str2, 315, "EchoSharesheetPredictorImpl.java")).t("EchoSharesheetPredictorImpl predictAppShare finishes, %d result", list2.size());
            egr egrVar = this.j;
            mns createBuilder = bgp.a.createBuilder();
            mrz mrzVar = mrz.AIAI_SHARESHEET_APP_SHARE_REQUEST;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgp bgpVar = (bgp) createBuilder.b;
            bgpVar.c = mrzVar.bu;
            bgpVar.b |= 1;
            egrVar.s((bgp) createBuilder.m());
            return new ewx(ewxVar.a, list2);
        }
        return ewxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x03a7, code lost:
        if (r7 > 1) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x086d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x08e4  */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v24, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v66, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v55, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v36, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v38, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v61, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v81, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.fft
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ewx c() {
        boolean z;
        Iterator it;
        String str;
        HashMap hashMap;
        int i;
        lgy lgyVar;
        final int i2;
        final int i3;
        String str2;
        ShortcutInfo shortcutInfo;
        int i4;
        final int i5;
        float f2;
        int min;
        HashMap hashMap2;
        String str3;
        String str4;
        Object obj;
        Float f3;
        float floatValue;
        float floatValue2;
        float f4;
        String str5 = "share";
        if (((gaa) this.i.f()).b) {
            String str6 = "com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl";
            String str7 = "predictDirectShare";
            String str8 = "EchoSharesheetPredictorImpl.java";
            ((lpe) ((lpe) flu.a.f()).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl", "predictDirectShare", 166, "EchoSharesheetPredictorImpl.java")).s("EchoSharesheetPredictorImpl predictDirectShare");
            final fce fceVar = this.h;
            List list = this.c;
            fjf fjfVar = this.g;
            lgq j = lgq.j(list);
            lgq a = fjfVar.a();
            lgy c = fjfVar.c();
            int l = fce.l(fjfVar.d());
            long epochMilli = Instant.now().toEpochMilli();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            final HashMap hashMap3 = new HashMap();
            Collection.EL.stream(a).forEach(new fbr(hashMap3, arrayList2, 0));
            Collection.EL.stream(j).filter(new Predicate() { // from class: fbs
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return hashMap3.containsKey(fce.f(((ewq) obj2).b));
                }
            }).forEach(new fbr(hashMap3, arrayList, 2));
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            HashMap hashMap6 = new HashMap();
            int size = arrayList.size() - 1;
            float f5 = 0.4f;
            while (true) {
                float f6 = 0.05f;
                if (size < 0) {
                    break;
                }
                ewq ewqVar = (ewq) arrayList.get(size);
                String str9 = str5;
                String g = fce.g(ewqVar.b);
                int l2 = fce.l(ewqVar.c);
                String str10 = str6;
                Float valueOf = Float.valueOf(0.0f);
                String str11 = str7;
                hashMap5.put(g, Float.valueOf(((Float) Map.EL.getOrDefault(hashMap5, g, valueOf)).floatValue() + fce.a(epochMilli - ewqVar.g.toEpochMilli())));
                if (l != 1 && l == l2) {
                    hashMap6.put(g, Float.valueOf(((Float) Map.EL.getOrDefault(hashMap6, g, valueOf)).floatValue() + fce.a(epochMilli - ewqVar.g.toEpochMilli())));
                }
                int size2 = arrayList.size() - size;
                fce.a.intValue();
                if (size2 <= 6) {
                    if (l != 1 && l == l2) {
                        f4 = 0.05f;
                    } else {
                        f4 = 0.0f;
                    }
                    hashMap4.put(g, Float.valueOf(Math.max(f5 + f4, ((Float) Map.EL.getOrDefault(hashMap4, g, valueOf)).floatValue())));
                    if (size != arrayList.size() - 1) {
                        f6 = 0.02f;
                    }
                    f5 -= f6;
                }
                size--;
                str5 = str9;
                str6 = str10;
                str7 = str11;
            }
            String str12 = str5;
            String str13 = str6;
            String str14 = str7;
            Stream stream = Collection.EL.stream(hashMap5.values());
            Float valueOf2 = Float.valueOf(0.0f);
            Float f7 = (Float) stream.reduce(valueOf2, new BinaryOperator() { // from class: fbq
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    return Float.valueOf(((Float) obj2).floatValue() + ((Float) obj3).floatValue());
                }
            });
            Float f8 = (Float) Collection.EL.stream(hashMap6.values()).reduce(valueOf2, new BinaryOperator() { // from class: fbq
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    return Float.valueOf(((Float) obj2).floatValue() + ((Float) obj3).floatValue());
                }
            });
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ewi ewiVar = (ewi) it2.next();
                String f9 = fce.f(ewiVar);
                Float valueOf3 = Float.valueOf(0.0f);
                HashMap hashMap7 = hashMap4;
                Float f10 = (Float) Map.EL.getOrDefault(hashMap4, f9, valueOf3);
                Iterator it3 = it2;
                float floatValue3 = f10.floatValue();
                if (f7.equals(valueOf3)) {
                    f3 = f7;
                    floatValue = 0.0f;
                } else {
                    f3 = f7;
                    floatValue = (((Float) Map.EL.getOrDefault(hashMap5, f9, valueOf3)).floatValue() * 0.25f) / f7.floatValue();
                }
                if (f8.equals(valueOf3)) {
                    floatValue2 = 0.0f;
                } else {
                    floatValue2 = (((Float) Map.EL.getOrDefault(hashMap6, f9, valueOf3)).floatValue() * 0.15f) / f8.floatValue();
                }
                float c2 = fce.c(floatValue3, floatValue);
                Float f11 = f8;
                boolean z2 = ((ggi) fceVar.l.f()).b;
                HashMap hashMap8 = hashMap5;
                lph lphVar = flu.a;
                Float valueOf4 = Float.valueOf(floatValue);
                HashMap hashMap9 = hashMap6;
                Float valueOf5 = Float.valueOf(floatValue2);
                float c3 = fce.c(c2, floatValue2);
                gbt.c(z2, lphVar, "Direct share app base score; Id: %s, recency:%.2f, freq_all:%.2f, freq_mime:%.2f, total:%.2f", f9, f10, valueOf4, valueOf5, Float.valueOf(c3));
                hgz.B(ewiVar.b, f9, new fcd(ewiVar, c3), arrayList3);
                it2 = it3;
                hashMap4 = hashMap7;
                f8 = f11;
                f7 = f3;
                hashMap5 = hashMap8;
                hashMap6 = hashMap9;
            }
            lih A = hgz.A(arrayList3);
            fceVar.i(A, (float) (Math.pow(0.800000011920929d, arrayList.size() - Collection.EL.stream(hashMap3.values()).mapToInt(new ToIntFunction() { // from class: fbu
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj2) {
                    return ((fcc) obj2).b;
                }
            }).sum()) * 0.10000000149011612d));
            Collection.EL.stream(A.o()).forEach(new fbr(fceVar, (java.util.Map) hashMap3, 1));
            boolean isEmpty = arrayList.isEmpty();
            Iterator it4 = hashMap3.values().iterator();
            while (it4.hasNext()) {
                fcc fccVar = (fcc) it4.next();
                if (!fccVar.c.isEmpty() && !fccVar.d.isEmpty()) {
                    ?? r5 = fccVar.c;
                    final HashMap hashMap10 = new HashMap();
                    final HashMap hashMap11 = new HashMap();
                    final HashMap hashMap12 = new HashMap();
                    final HashMap hashMap13 = new HashMap();
                    String str15 = ((fcd) r5.get(0)).a.b;
                    if (!fceVar.j(str15)) {
                        String str16 = ((fcd) r5.get(0)).a.c;
                        int size3 = fccVar.d.size() - 1;
                        int i6 = 0;
                        while (size3 >= 0) {
                            it = it4;
                            ewq ewqVar2 = (ewq) fccVar.d.get(size3);
                            hashMap2 = hashMap3;
                            str = str8;
                            if (!ewz.b.equals(ewqVar2.f) && epochMilli - ewqVar2.g.toEpochMilli() <= fce.f) {
                                fce.b.intValue();
                                if (i6 < 8) {
                                    int size4 = ewqVar2.e.size() - 1;
                                    while (size4 >= 0) {
                                        boolean z3 = isEmpty;
                                        List c4 = mjx.e('/').c((String) ewqVar2.e.get(size4));
                                        lgy lgyVar2 = c;
                                        if (c4.size() == 4 && "shortcut_target".equals(c4.get(3)) && str15.equals(c4.get(1)) && str16.equals(c4.get(2))) {
                                            Object obj2 = c4.get(0);
                                            str3 = str16;
                                            Object obj3 = c4.get(1);
                                            str4 = str15;
                                            if ("com.google.android.apps.messaging".equals(c4.get(1))) {
                                                obj = "classname.placeholder";
                                            } else {
                                                obj = c4.get(2);
                                            }
                                            String format = String.format("%s/%s/%s/%s", obj2, obj3, obj, Integer.valueOf(ewqVar2.b.d));
                                            if (!hashMap13.containsKey(format)) {
                                                int size5 = fccVar.c.size() - hashMap13.size();
                                                fce.e.intValue();
                                            }
                                            hashMap13.put(format, Float.valueOf(((Float) Map.EL.getOrDefault(hashMap13, format, Float.valueOf(0.0f))).floatValue() + (0.4f - (i6 * 0.05f))));
                                            size4--;
                                            str16 = str3;
                                            str15 = str4;
                                            isEmpty = z3;
                                            c = lgyVar2;
                                        } else {
                                            str3 = str16;
                                            str4 = str15;
                                        }
                                        size4--;
                                        str16 = str3;
                                        str15 = str4;
                                        isEmpty = z3;
                                        c = lgyVar2;
                                    }
                                    boolean z4 = isEmpty;
                                    String str17 = str16;
                                    String str18 = str15;
                                    lgy lgyVar3 = c;
                                    if (!ewqVar2.e.isEmpty()) {
                                        i6++;
                                    }
                                    size3--;
                                    str16 = str17;
                                    str15 = str18;
                                    it4 = it;
                                    hashMap3 = hashMap2;
                                    str8 = str;
                                    isEmpty = z4;
                                    c = lgyVar3;
                                }
                            }
                            z = isEmpty;
                            break;
                        }
                    }
                    z = isEmpty;
                    it = it4;
                    str = str8;
                    hashMap2 = hashMap3;
                    lgyVar = c;
                    fce.m((List) Collection.EL.stream(fccVar.d).filter(new fbt(1)).collect(led.a), hashMap10, hashMap11, hashMap12, l, epochMilli);
                    final fcb d = fce.d(hashMap11);
                    final fcb d2 = fce.d(hashMap12);
                    i3 = 3;
                    i2 = 0;
                    hashMap = hashMap2;
                    i = l;
                    Collection.EL.forEach(r5, new Consumer() { // from class: fbw
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj4) {
                            fcd fcdVar = (fcd) obj4;
                            fcdVar.b = fce.this.k(fce.g(fcdVar.a), hashMap10, hashMap11, hashMap12, hashMap13, d, d2);
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else {
                    z = isEmpty;
                    it = it4;
                    str = str8;
                    hashMap = hashMap3;
                    i = l;
                    lgyVar = c;
                    i2 = 0;
                    i3 = 3;
                }
                ?? r2 = fccVar.c;
                if (fceVar.g.isEmpty()) {
                    ((lpe) ((lpe) flu.a.h()).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/ModelScorer", "promotePriorityConversation", 782, "ModelScorer.java")).s("ShortcutEntityStore is unavailable");
                } else {
                    ((lpe) ((lpe) flu.a.f()).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/ModelScorer", "promotePriorityConversation", 785, "ModelScorer.java")).s("Sharesheet ranking search PriorityConversation");
                    Set b = ((gar) fceVar.g.get()).b();
                    for (final fcd fcdVar : r2) {
                        final ShortcutInfo shortcutInfo2 = fcdVar.a.e;
                        if (shortcutInfo2 != null) {
                            Collection.EL.stream(b).filter(new Predicate() { // from class: fbx
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                public final /* synthetic */ Predicate negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj4) {
                                    Shortcut shortcut = (Shortcut) obj4;
                                    Integer num = fce.a;
                                    String str19 = shortcut.getAppId().a;
                                    fcd fcdVar2 = fcd.this;
                                    if (TextUtils.equals(str19, fcdVar2.a.b) && shortcut.getAppId().b == fcdVar2.a.d) {
                                        if (TextUtils.equals(shortcut.getShortcutId(), shortcutInfo2.getId())) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                            }).findFirst().ifPresent(new fbr(fceVar, fcdVar, i3));
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                if (!fccVar.c.isEmpty()) {
                    str2 = ((fcd) fccVar.c.get(i2)).a.b;
                } else {
                    str2 = "";
                }
                if (ewd.x.contains(str2)) {
                    fceVar.i.isPresent();
                    boolean z5 = ((exb) fceVar.j.f()).q;
                    for (fcd fcdVar2 : fccVar.c) {
                        if (Float.compare(fcdVar2.b, 0.0f) <= 0 && (shortcutInfo = fcdVar2.a.e) != null && shortcutInfo.getShortLabel() != null) {
                            fceVar.h.isPresent();
                            if (gao.a.matcher(shortcutInfo.getShortLabel()).matches()) {
                                fcdVar2.b = -2.0f;
                                hashSet.add(fcdVar2);
                                gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Demote non-CP2 pure phone number SMS shortcut, Id: %s, label: %s, new score:%.2f", fce.g(fcdVar2.a), shortcutInfo.getShortLabel(), Float.valueOf(fcdVar2.b));
                            }
                        }
                    }
                }
                if (((ggi) fceVar.l.f()).a && !fceVar.g.isEmpty() && !fccVar.c.isEmpty()) {
                    final ewi ewiVar2 = ((fcd) fccVar.c.get(i2)).a;
                    if (fceVar.j(ewiVar2.b)) {
                        lgy.j(Integer.valueOf(i2), new gaq(ewiVar2.b, ewiVar2.d));
                        lgy lgyVar4 = (lgy) Collection.EL.stream(((gar) fceVar.g.get()).a()).filter(new fbt(2)).collect(led.a(new Function() { // from class: fbv
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                switch (r1) {
                                    case 0:
                                        return Function$CC.$default$andThen(this, function);
                                    case 1:
                                        return Function$CC.$default$andThen(this, function);
                                    case 2:
                                        return Function$CC.$default$andThen(this, function);
                                    case 3:
                                        return Function$CC.$default$andThen(this, function);
                                    case 4:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.PRODUCT /* 5 */:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.SMS /* 6 */:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.TEXT /* 7 */:
                                        return Function$CC.$default$andThen(this, function);
                                    default:
                                        return Function$CC.$default$andThen(this, function);
                                }
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                switch (r1) {
                                    case 0:
                                        return (String) ((Map.Entry) obj4).getKey();
                                    case 1:
                                        Integer num = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case 2:
                                        Integer num2 = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case 3:
                                        return Float.valueOf(((fcd) obj4).b);
                                    case 4:
                                        Integer num3 = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case Barcode.PRODUCT /* 5 */:
                                        return ((Shortcut) obj4).getShortcutId();
                                    case Barcode.SMS /* 6 */:
                                        return Long.valueOf(((Shortcut) obj4).b);
                                    case Barcode.TEXT /* 7 */:
                                        return Float.valueOf(((fcc) obj4).a);
                                    default:
                                        return ((fcc) obj4).c;
                                }
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                switch (r1) {
                                    case 0:
                                        return Function$CC.$default$compose(this, function);
                                    case 1:
                                        return Function$CC.$default$compose(this, function);
                                    case 2:
                                        return Function$CC.$default$compose(this, function);
                                    case 3:
                                        return Function$CC.$default$compose(this, function);
                                    case 4:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.PRODUCT /* 5 */:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.SMS /* 6 */:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.TEXT /* 7 */:
                                        return Function$CC.$default$compose(this, function);
                                    default:
                                        return Function$CC.$default$compose(this, function);
                                }
                            }
                        }, new Function() { // from class: fbv
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                switch (r1) {
                                    case 0:
                                        return Function$CC.$default$andThen(this, function);
                                    case 1:
                                        return Function$CC.$default$andThen(this, function);
                                    case 2:
                                        return Function$CC.$default$andThen(this, function);
                                    case 3:
                                        return Function$CC.$default$andThen(this, function);
                                    case 4:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.PRODUCT /* 5 */:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.SMS /* 6 */:
                                        return Function$CC.$default$andThen(this, function);
                                    case Barcode.TEXT /* 7 */:
                                        return Function$CC.$default$andThen(this, function);
                                    default:
                                        return Function$CC.$default$andThen(this, function);
                                }
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                switch (r1) {
                                    case 0:
                                        return (String) ((Map.Entry) obj4).getKey();
                                    case 1:
                                        Integer num = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case 2:
                                        Integer num2 = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case 3:
                                        return Float.valueOf(((fcd) obj4).b);
                                    case 4:
                                        Integer num3 = fce.a;
                                        return ((fcd) obj4).a.e;
                                    case Barcode.PRODUCT /* 5 */:
                                        return ((Shortcut) obj4).getShortcutId();
                                    case Barcode.SMS /* 6 */:
                                        return Long.valueOf(((Shortcut) obj4).b);
                                    case Barcode.TEXT /* 7 */:
                                        return Float.valueOf(((fcc) obj4).a);
                                    default:
                                        return ((fcc) obj4).c;
                                }
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                switch (r1) {
                                    case 0:
                                        return Function$CC.$default$compose(this, function);
                                    case 1:
                                        return Function$CC.$default$compose(this, function);
                                    case 2:
                                        return Function$CC.$default$compose(this, function);
                                    case 3:
                                        return Function$CC.$default$compose(this, function);
                                    case 4:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.PRODUCT /* 5 */:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.SMS /* 6 */:
                                        return Function$CC.$default$compose(this, function);
                                    case Barcode.TEXT /* 7 */:
                                        return Function$CC.$default$compose(this, function);
                                    default:
                                        return Function$CC.$default$compose(this, function);
                                }
                            }
                        }));
                        if (!lgyVar4.isEmpty()) {
                            if (((ggi) fceVar.l.f()).b) {
                                Map.EL.forEach(lgyVar4, new BiConsumer() { // from class: fby
                                    @Override // java.util.function.BiConsumer
                                    public final void accept(Object obj4, Object obj5) {
                                        Integer num = fce.a;
                                        gbt.c(true, flu.a, "Latest outgoing msg time: %s, %s, %s", ewi.this.b, (String) obj4, (Long) obj5);
                                    }

                                    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                        return BiConsumer$CC.$default$andThen(this, biConsumer);
                                    }
                                });
                            }
                            final HashMap hashMap14 = new HashMap();
                            Stream sorted = Collection.EL.stream(lgyVar4.entrySet()).sorted(Map$Entry$CC.comparingByValue(Collections.reverseOrder()));
                            fce.d.intValue();
                            sorted.limit(2L).map(new Function() { // from class: fbv
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    switch (i2) {
                                        case 0:
                                            return Function$CC.$default$andThen(this, function);
                                        case 1:
                                            return Function$CC.$default$andThen(this, function);
                                        case 2:
                                            return Function$CC.$default$andThen(this, function);
                                        case 3:
                                            return Function$CC.$default$andThen(this, function);
                                        case 4:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$andThen(this, function);
                                        default:
                                            return Function$CC.$default$andThen(this, function);
                                    }
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj4) {
                                    switch (i2) {
                                        case 0:
                                            return (String) ((Map.Entry) obj4).getKey();
                                        case 1:
                                            Integer num = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 2:
                                            Integer num2 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 3:
                                            return Float.valueOf(((fcd) obj4).b);
                                        case 4:
                                            Integer num3 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case Barcode.PRODUCT /* 5 */:
                                            return ((Shortcut) obj4).getShortcutId();
                                        case Barcode.SMS /* 6 */:
                                            return Long.valueOf(((Shortcut) obj4).b);
                                        case Barcode.TEXT /* 7 */:
                                            return Float.valueOf(((fcc) obj4).a);
                                        default:
                                            return ((fcc) obj4).c;
                                    }
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    switch (i2) {
                                        case 0:
                                            return Function$CC.$default$compose(this, function);
                                        case 1:
                                            return Function$CC.$default$compose(this, function);
                                        case 2:
                                            return Function$CC.$default$compose(this, function);
                                        case 3:
                                            return Function$CC.$default$compose(this, function);
                                        case 4:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$compose(this, function);
                                        default:
                                            return Function$CC.$default$compose(this, function);
                                    }
                                }
                            }).forEach(new Consumer() { // from class: fbz
                                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj4) {
                                    int i7 = i2;
                                    if (i7 != 0) {
                                        if (i7 != 1) {
                                            hashMap14.addAll((List) obj4);
                                            return;
                                        }
                                        Integer num = fce.a;
                                        ?? r22 = hashMap14;
                                        r22.put((String) obj4, Float.valueOf(fce.b(r22.size() + 1, false)));
                                        return;
                                    }
                                    Integer num2 = fce.a;
                                    ?? r23 = hashMap14;
                                    r23.put((String) obj4, Float.valueOf(fce.b(r23.size() + 1, true)));
                                }

                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    int i7 = i2;
                                    if (i7 != 0) {
                                        if (i7 != 1) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            i4 = i2;
                            for (fcd fcdVar3 : fccVar.c) {
                                ShortcutInfo shortcutInfo3 = fcdVar3.a.e;
                                if (shortcutInfo3 != null && hashMap14.containsKey(shortcutInfo3.getId())) {
                                    Float f12 = (Float) hashMap14.get(shortcutInfo3.getId());
                                    fcdVar3.b = fce.c(fcdVar3.b, f12.floatValue());
                                    i4++;
                                    gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Promote recent outgoing messaged contact as per app-reported signal, target:%s, title:%s, bonus:%.2f, new score:%.2f", fce.g(fcdVar3.a), shortcutInfo3.getShortLabel(), f12, Float.valueOf(fcdVar3.b));
                                }
                            }
                            if (i4 != 0) {
                                HashSet hashSet2 = new HashSet();
                                if (((ggi) fceVar.l.f()).d && !lgyVar.isEmpty() && !fccVar.c.isEmpty() && "com.whatsapp".equals(((fcd) fccVar.c.get(i2)).a.b)) {
                                    final HashMap hashMap15 = new HashMap();
                                    Stream sorted2 = Collection.EL.stream(lgyVar.entrySet()).sorted(Map$Entry$CC.comparingByValue(Collections.reverseOrder()));
                                    fce.c.intValue();
                                    i5 = 1;
                                    sorted2.limit(3L).map(new Function() { // from class: fbv
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            switch (i2) {
                                                case 0:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 1:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 2:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 3:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 4:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                default:
                                                    return Function$CC.$default$andThen(this, function);
                                            }
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj4) {
                                            switch (i2) {
                                                case 0:
                                                    return (String) ((Map.Entry) obj4).getKey();
                                                case 1:
                                                    Integer num = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 2:
                                                    Integer num2 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 3:
                                                    return Float.valueOf(((fcd) obj4).b);
                                                case 4:
                                                    Integer num3 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case Barcode.PRODUCT /* 5 */:
                                                    return ((Shortcut) obj4).getShortcutId();
                                                case Barcode.SMS /* 6 */:
                                                    return Long.valueOf(((Shortcut) obj4).b);
                                                case Barcode.TEXT /* 7 */:
                                                    return Float.valueOf(((fcc) obj4).a);
                                                default:
                                                    return ((fcc) obj4).c;
                                            }
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            switch (i2) {
                                                case 0:
                                                    return Function$CC.$default$compose(this, function);
                                                case 1:
                                                    return Function$CC.$default$compose(this, function);
                                                case 2:
                                                    return Function$CC.$default$compose(this, function);
                                                case 3:
                                                    return Function$CC.$default$compose(this, function);
                                                case 4:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$compose(this, function);
                                                default:
                                                    return Function$CC.$default$compose(this, function);
                                            }
                                        }
                                    }).forEach(new Consumer() { // from class: fbz
                                        /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
                                        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
                                        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
                                        @Override // java.util.function.Consumer
                                        public final void accept(Object obj4) {
                                            int i7 = i2;
                                            if (i7 != 0) {
                                                if (i7 != 1) {
                                                    hashMap15.addAll((List) obj4);
                                                    return;
                                                }
                                                Integer num = fce.a;
                                                ?? r22 = hashMap15;
                                                r22.put((String) obj4, Float.valueOf(fce.b(r22.size() + 1, false)));
                                                return;
                                            }
                                            Integer num2 = fce.a;
                                            ?? r23 = hashMap15;
                                            r23.put((String) obj4, Float.valueOf(fce.b(r23.size() + 1, true)));
                                        }

                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            int i7 = i2;
                                            if (i7 != 0) {
                                                if (i7 != 1) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    Collections.sort(fccVar.c, Comparator.CC.comparing(new Function() { // from class: fbv
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            switch (i2) {
                                                case 0:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 1:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 2:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 3:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 4:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                default:
                                                    return Function$CC.$default$andThen(this, function);
                                            }
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj4) {
                                            switch (i2) {
                                                case 0:
                                                    return (String) ((Map.Entry) obj4).getKey();
                                                case 1:
                                                    Integer num = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 2:
                                                    Integer num2 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 3:
                                                    return Float.valueOf(((fcd) obj4).b);
                                                case 4:
                                                    Integer num3 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case Barcode.PRODUCT /* 5 */:
                                                    return ((Shortcut) obj4).getShortcutId();
                                                case Barcode.SMS /* 6 */:
                                                    return Long.valueOf(((Shortcut) obj4).b);
                                                case Barcode.TEXT /* 7 */:
                                                    return Float.valueOf(((fcc) obj4).a);
                                                default:
                                                    return ((fcc) obj4).c;
                                            }
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            switch (i2) {
                                                case 0:
                                                    return Function$CC.$default$compose(this, function);
                                                case 1:
                                                    return Function$CC.$default$compose(this, function);
                                                case 2:
                                                    return Function$CC.$default$compose(this, function);
                                                case 3:
                                                    return Function$CC.$default$compose(this, function);
                                                case 4:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$compose(this, function);
                                                default:
                                                    return Function$CC.$default$compose(this, function);
                                            }
                                        }
                                    }, fceVar.k));
                                    for (fcd fcdVar4 : fccVar.c) {
                                        ShortcutInfo shortcutInfo4 = fcdVar4.a.e;
                                        if (shortcutInfo4 != null && shortcutInfo4.getShortLabel() != null && hashMap15.containsKey(shortcutInfo4.getShortLabel().toString())) {
                                            String charSequence = shortcutInfo4.getShortLabel().toString();
                                            Float f13 = (Float) hashMap15.get(charSequence);
                                            fcdVar4.b = fce.c(fcdVar4.b, f13.floatValue());
                                            hashSet2.add(fcdVar4);
                                            hashMap15.remove(charSequence);
                                            gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Promote recent outgoing messaged contact as per Pecan, target:%s, title:%s, bonus:%.2f, new score:%.2f", fce.g(fcdVar4.a), charSequence, f13, Float.valueOf(fcdVar4.b));
                                        }
                                    }
                                } else {
                                    i5 = 1;
                                }
                                ?? r6 = fccVar.c;
                                String str19 = ((fcd) r6.get(i2)).a.b;
                                int size6 = fccVar.d.size();
                                int i7 = fccVar.b;
                                int i8 = size6 - (i7 + i7);
                                i4 = hashSet2.size();
                                if (z) {
                                    fce.c.intValue();
                                    min = i3;
                                } else {
                                    fce.c.intValue();
                                    min = Math.min(i8 + i5, i3);
                                }
                                int i9 = min - i4;
                                if (i9 > 0) {
                                    PriorityQueue priorityQueue = new PriorityQueue(i9, Collections.reverseOrder(Comparator.CC.comparing(new Function() { // from class: fbv
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            switch (i5) {
                                                case 0:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 1:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 2:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 3:
                                                    return Function$CC.$default$andThen(this, function);
                                                case 4:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$andThen(this, function);
                                                default:
                                                    return Function$CC.$default$andThen(this, function);
                                            }
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj4) {
                                            switch (i5) {
                                                case 0:
                                                    return (String) ((Map.Entry) obj4).getKey();
                                                case 1:
                                                    Integer num = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 2:
                                                    Integer num2 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case 3:
                                                    return Float.valueOf(((fcd) obj4).b);
                                                case 4:
                                                    Integer num3 = fce.a;
                                                    return ((fcd) obj4).a.e;
                                                case Barcode.PRODUCT /* 5 */:
                                                    return ((Shortcut) obj4).getShortcutId();
                                                case Barcode.SMS /* 6 */:
                                                    return Long.valueOf(((Shortcut) obj4).b);
                                                case Barcode.TEXT /* 7 */:
                                                    return Float.valueOf(((fcc) obj4).a);
                                                default:
                                                    return ((fcc) obj4).c;
                                            }
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            switch (i5) {
                                                case 0:
                                                    return Function$CC.$default$compose(this, function);
                                                case 1:
                                                    return Function$CC.$default$compose(this, function);
                                                case 2:
                                                    return Function$CC.$default$compose(this, function);
                                                case 3:
                                                    return Function$CC.$default$compose(this, function);
                                                case 4:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.SMS /* 6 */:
                                                    return Function$CC.$default$compose(this, function);
                                                case Barcode.TEXT /* 7 */:
                                                    return Function$CC.$default$compose(this, function);
                                                default:
                                                    return Function$CC.$default$compose(this, function);
                                            }
                                        }
                                    }, fceVar.k)));
                                    for (fcd fcdVar5 : r6) {
                                        if (!hashSet.contains(fcdVar5) && !hashSet2.contains(fcdVar5)) {
                                            if (priorityQueue.size() < i9 || fceVar.k.compare(fcdVar5.a.e, ((fcd) priorityQueue.peek()).a.e) < 0) {
                                                if (priorityQueue.size() == i9) {
                                                    priorityQueue.poll();
                                                }
                                                priorityQueue.offer(fcdVar5);
                                            }
                                        }
                                    }
                                    while (!priorityQueue.isEmpty()) {
                                        float b2 = fce.b(priorityQueue.size() + hashSet2.size(), fceVar.j(str19));
                                        fcd fcdVar6 = (fcd) priorityQueue.poll();
                                        fcdVar6.b = fce.c(fcdVar6.b, b2);
                                        if (Float.compare(b2, 0.0f) > 0) {
                                            i4++;
                                        }
                                        gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Promote top shortcut as per native ranking, target:%s, bonus: %.2f, new score:%.2f", fce.g(fcdVar6.a), Float.valueOf(b2), Float.valueOf(fcdVar6.b));
                                    }
                                }
                            } else {
                                i5 = 1;
                            }
                            Collections.sort(fccVar.c, Comparator.EL.thenComparing(Comparator.CC.comparing(new Function() { // from class: fbv
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    switch (i3) {
                                        case 0:
                                            return Function$CC.$default$andThen(this, function);
                                        case 1:
                                            return Function$CC.$default$andThen(this, function);
                                        case 2:
                                            return Function$CC.$default$andThen(this, function);
                                        case 3:
                                            return Function$CC.$default$andThen(this, function);
                                        case 4:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$andThen(this, function);
                                        default:
                                            return Function$CC.$default$andThen(this, function);
                                    }
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj4) {
                                    switch (i3) {
                                        case 0:
                                            return (String) ((Map.Entry) obj4).getKey();
                                        case 1:
                                            Integer num = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 2:
                                            Integer num2 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 3:
                                            return Float.valueOf(((fcd) obj4).b);
                                        case 4:
                                            Integer num3 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case Barcode.PRODUCT /* 5 */:
                                            return ((Shortcut) obj4).getShortcutId();
                                        case Barcode.SMS /* 6 */:
                                            return Long.valueOf(((Shortcut) obj4).b);
                                        case Barcode.TEXT /* 7 */:
                                            return Float.valueOf(((fcc) obj4).a);
                                        default:
                                            return ((fcc) obj4).c;
                                    }
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    switch (i3) {
                                        case 0:
                                            return Function$CC.$default$compose(this, function);
                                        case 1:
                                            return Function$CC.$default$compose(this, function);
                                        case 2:
                                            return Function$CC.$default$compose(this, function);
                                        case 3:
                                            return Function$CC.$default$compose(this, function);
                                        case 4:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$compose(this, function);
                                        default:
                                            return Function$CC.$default$compose(this, function);
                                    }
                                }
                            }, Collections.reverseOrder()), new Function() { // from class: fbv
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    switch (i3) {
                                        case 0:
                                            return Function$CC.$default$andThen(this, function);
                                        case 1:
                                            return Function$CC.$default$andThen(this, function);
                                        case 2:
                                            return Function$CC.$default$andThen(this, function);
                                        case 3:
                                            return Function$CC.$default$andThen(this, function);
                                        case 4:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$andThen(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$andThen(this, function);
                                        default:
                                            return Function$CC.$default$andThen(this, function);
                                    }
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj4) {
                                    switch (i3) {
                                        case 0:
                                            return (String) ((Map.Entry) obj4).getKey();
                                        case 1:
                                            Integer num = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 2:
                                            Integer num2 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case 3:
                                            return Float.valueOf(((fcd) obj4).b);
                                        case 4:
                                            Integer num3 = fce.a;
                                            return ((fcd) obj4).a.e;
                                        case Barcode.PRODUCT /* 5 */:
                                            return ((Shortcut) obj4).getShortcutId();
                                        case Barcode.SMS /* 6 */:
                                            return Long.valueOf(((Shortcut) obj4).b);
                                        case Barcode.TEXT /* 7 */:
                                            return Float.valueOf(((fcc) obj4).a);
                                        default:
                                            return ((fcc) obj4).c;
                                    }
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    switch (i3) {
                                        case 0:
                                            return Function$CC.$default$compose(this, function);
                                        case 1:
                                            return Function$CC.$default$compose(this, function);
                                        case 2:
                                            return Function$CC.$default$compose(this, function);
                                        case 3:
                                            return Function$CC.$default$compose(this, function);
                                        case 4:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.PRODUCT /* 5 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.SMS /* 6 */:
                                            return Function$CC.$default$compose(this, function);
                                        case Barcode.TEXT /* 7 */:
                                            return Function$CC.$default$compose(this, function);
                                        default:
                                            return Function$CC.$default$compose(this, function);
                                    }
                                }
                            }, fceVar.k));
                            float f14 = 0.0f;
                            if (Float.compare(fccVar.a, 0.0f) != 0) {
                                for (fcd fcdVar7 : fccVar.c) {
                                    fcdVar7.b = f14;
                                    fceVar.h(fcdVar7);
                                    gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Shortcut:%s, label:%s, final score:%.6f", fce.g(fcdVar7.a), fcdVar7.a.e.getShortLabel(), Float.valueOf(fcdVar7.b));
                                    f14 = 0.0f;
                                }
                            } else {
                                float f15 = 0.0f;
                                int i10 = 0;
                                for (fcd fcdVar8 : fccVar.c) {
                                    int compare = Float.compare(fcdVar8.b, 0.0f);
                                    float f16 = fcdVar8.b;
                                    if (compare > 0) {
                                        f15 += f16;
                                    } else if (Float.compare(f16, 0.0f) == 0) {
                                        i10++;
                                    }
                                }
                                float f17 = fccVar.a;
                                int size7 = fccVar.d.size();
                                int i11 = fccVar.b;
                                int i12 = (size7 - (i11 + i11)) - i4;
                                int i13 = 0;
                                for (fcd fcdVar9 : fccVar.c) {
                                    if (Float.compare(fcdVar9.b, 0.0f) > 0) {
                                        fcdVar9.b = (fccVar.a * fcdVar9.b) / f15;
                                    } else if (Float.compare(fcdVar9.b, 0.0f) == 0 && Float.compare(f15, 0.0f) == 0) {
                                        fcdVar9.b = fccVar.a / i10;
                                    } else if (i12 > 0 && Float.compare(fcdVar9.b, -1.0f) >= 0) {
                                        i12--;
                                        if (i5 != i13) {
                                            f2 = 0.1f;
                                        } else {
                                            f2 = 0.9f;
                                        }
                                        fcdVar9.b = f17 * f2;
                                        i13 = i5;
                                    }
                                    f17 = fcdVar9.b;
                                    fceVar.h(fcdVar9);
                                    gbt.c(((ggi) fceVar.l.f()).b, flu.a, "Shortcut:%s, label:%s, final score:%.6f", fce.g(fcdVar9.a), fcdVar9.a.e.getShortLabel(), Float.valueOf(fcdVar9.b));
                                }
                            }
                            l = i;
                            hashMap3 = hashMap;
                            it4 = it;
                            str8 = str;
                            isEmpty = z;
                            c = lgyVar;
                        }
                    }
                }
                i4 = i2;
                if (i4 != 0) {
                }
                Collections.sort(fccVar.c, Comparator.EL.thenComparing(Comparator.CC.comparing(new Function() { // from class: fbv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        switch (i3) {
                            case 0:
                                return Function$CC.$default$andThen(this, function);
                            case 1:
                                return Function$CC.$default$andThen(this, function);
                            case 2:
                                return Function$CC.$default$andThen(this, function);
                            case 3:
                                return Function$CC.$default$andThen(this, function);
                            case 4:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.PRODUCT /* 5 */:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.SMS /* 6 */:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.TEXT /* 7 */:
                                return Function$CC.$default$andThen(this, function);
                            default:
                                return Function$CC.$default$andThen(this, function);
                        }
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj4) {
                        switch (i3) {
                            case 0:
                                return (String) ((Map.Entry) obj4).getKey();
                            case 1:
                                Integer num = fce.a;
                                return ((fcd) obj4).a.e;
                            case 2:
                                Integer num2 = fce.a;
                                return ((fcd) obj4).a.e;
                            case 3:
                                return Float.valueOf(((fcd) obj4).b);
                            case 4:
                                Integer num3 = fce.a;
                                return ((fcd) obj4).a.e;
                            case Barcode.PRODUCT /* 5 */:
                                return ((Shortcut) obj4).getShortcutId();
                            case Barcode.SMS /* 6 */:
                                return Long.valueOf(((Shortcut) obj4).b);
                            case Barcode.TEXT /* 7 */:
                                return Float.valueOf(((fcc) obj4).a);
                            default:
                                return ((fcc) obj4).c;
                        }
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        switch (i3) {
                            case 0:
                                return Function$CC.$default$compose(this, function);
                            case 1:
                                return Function$CC.$default$compose(this, function);
                            case 2:
                                return Function$CC.$default$compose(this, function);
                            case 3:
                                return Function$CC.$default$compose(this, function);
                            case 4:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.PRODUCT /* 5 */:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.SMS /* 6 */:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.TEXT /* 7 */:
                                return Function$CC.$default$compose(this, function);
                            default:
                                return Function$CC.$default$compose(this, function);
                        }
                    }
                }, Collections.reverseOrder()), new Function() { // from class: fbv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        switch (i3) {
                            case 0:
                                return Function$CC.$default$andThen(this, function);
                            case 1:
                                return Function$CC.$default$andThen(this, function);
                            case 2:
                                return Function$CC.$default$andThen(this, function);
                            case 3:
                                return Function$CC.$default$andThen(this, function);
                            case 4:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.PRODUCT /* 5 */:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.SMS /* 6 */:
                                return Function$CC.$default$andThen(this, function);
                            case Barcode.TEXT /* 7 */:
                                return Function$CC.$default$andThen(this, function);
                            default:
                                return Function$CC.$default$andThen(this, function);
                        }
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj4) {
                        switch (i3) {
                            case 0:
                                return (String) ((Map.Entry) obj4).getKey();
                            case 1:
                                Integer num = fce.a;
                                return ((fcd) obj4).a.e;
                            case 2:
                                Integer num2 = fce.a;
                                return ((fcd) obj4).a.e;
                            case 3:
                                return Float.valueOf(((fcd) obj4).b);
                            case 4:
                                Integer num3 = fce.a;
                                return ((fcd) obj4).a.e;
                            case Barcode.PRODUCT /* 5 */:
                                return ((Shortcut) obj4).getShortcutId();
                            case Barcode.SMS /* 6 */:
                                return Long.valueOf(((Shortcut) obj4).b);
                            case Barcode.TEXT /* 7 */:
                                return Float.valueOf(((fcc) obj4).a);
                            default:
                                return ((fcc) obj4).c;
                        }
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        switch (i3) {
                            case 0:
                                return Function$CC.$default$compose(this, function);
                            case 1:
                                return Function$CC.$default$compose(this, function);
                            case 2:
                                return Function$CC.$default$compose(this, function);
                            case 3:
                                return Function$CC.$default$compose(this, function);
                            case 4:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.PRODUCT /* 5 */:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.SMS /* 6 */:
                                return Function$CC.$default$compose(this, function);
                            case Barcode.TEXT /* 7 */:
                                return Function$CC.$default$compose(this, function);
                            default:
                                return Function$CC.$default$compose(this, function);
                        }
                    }
                }, fceVar.k));
                float f142 = 0.0f;
                if (Float.compare(fccVar.a, 0.0f) != 0) {
                }
                l = i;
                hashMap3 = hashMap;
                it4 = it;
                str8 = str;
                isEmpty = z;
                c = lgyVar;
            }
            final ArrayList arrayList4 = new ArrayList();
            Stream map = Collection.EL.stream(hashMap3.values()).sorted(Comparator.CC.comparing(new Function() { // from class: fbv
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    switch (i3) {
                        case 0:
                            return Function$CC.$default$andThen(this, function);
                        case 1:
                            return Function$CC.$default$andThen(this, function);
                        case 2:
                            return Function$CC.$default$andThen(this, function);
                        case 3:
                            return Function$CC.$default$andThen(this, function);
                        case 4:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.PRODUCT /* 5 */:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.SMS /* 6 */:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.TEXT /* 7 */:
                            return Function$CC.$default$andThen(this, function);
                        default:
                            return Function$CC.$default$andThen(this, function);
                    }
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj4) {
                    switch (i3) {
                        case 0:
                            return (String) ((Map.Entry) obj4).getKey();
                        case 1:
                            Integer num = fce.a;
                            return ((fcd) obj4).a.e;
                        case 2:
                            Integer num2 = fce.a;
                            return ((fcd) obj4).a.e;
                        case 3:
                            return Float.valueOf(((fcd) obj4).b);
                        case 4:
                            Integer num3 = fce.a;
                            return ((fcd) obj4).a.e;
                        case Barcode.PRODUCT /* 5 */:
                            return ((Shortcut) obj4).getShortcutId();
                        case Barcode.SMS /* 6 */:
                            return Long.valueOf(((Shortcut) obj4).b);
                        case Barcode.TEXT /* 7 */:
                            return Float.valueOf(((fcc) obj4).a);
                        default:
                            return ((fcc) obj4).c;
                    }
                }

                public final /* synthetic */ Function compose(Function function) {
                    switch (i3) {
                        case 0:
                            return Function$CC.$default$compose(this, function);
                        case 1:
                            return Function$CC.$default$compose(this, function);
                        case 2:
                            return Function$CC.$default$compose(this, function);
                        case 3:
                            return Function$CC.$default$compose(this, function);
                        case 4:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.PRODUCT /* 5 */:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.SMS /* 6 */:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.TEXT /* 7 */:
                            return Function$CC.$default$compose(this, function);
                        default:
                            return Function$CC.$default$compose(this, function);
                    }
                }
            }, Collections.reverseOrder())).map(new Function() { // from class: fbv
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    switch (i3) {
                        case 0:
                            return Function$CC.$default$andThen(this, function);
                        case 1:
                            return Function$CC.$default$andThen(this, function);
                        case 2:
                            return Function$CC.$default$andThen(this, function);
                        case 3:
                            return Function$CC.$default$andThen(this, function);
                        case 4:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.PRODUCT /* 5 */:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.SMS /* 6 */:
                            return Function$CC.$default$andThen(this, function);
                        case Barcode.TEXT /* 7 */:
                            return Function$CC.$default$andThen(this, function);
                        default:
                            return Function$CC.$default$andThen(this, function);
                    }
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj4) {
                    switch (i3) {
                        case 0:
                            return (String) ((Map.Entry) obj4).getKey();
                        case 1:
                            Integer num = fce.a;
                            return ((fcd) obj4).a.e;
                        case 2:
                            Integer num2 = fce.a;
                            return ((fcd) obj4).a.e;
                        case 3:
                            return Float.valueOf(((fcd) obj4).b);
                        case 4:
                            Integer num3 = fce.a;
                            return ((fcd) obj4).a.e;
                        case Barcode.PRODUCT /* 5 */:
                            return ((Shortcut) obj4).getShortcutId();
                        case Barcode.SMS /* 6 */:
                            return Long.valueOf(((Shortcut) obj4).b);
                        case Barcode.TEXT /* 7 */:
                            return Float.valueOf(((fcc) obj4).a);
                        default:
                            return ((fcc) obj4).c;
                    }
                }

                public final /* synthetic */ Function compose(Function function) {
                    switch (i3) {
                        case 0:
                            return Function$CC.$default$compose(this, function);
                        case 1:
                            return Function$CC.$default$compose(this, function);
                        case 2:
                            return Function$CC.$default$compose(this, function);
                        case 3:
                            return Function$CC.$default$compose(this, function);
                        case 4:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.PRODUCT /* 5 */:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.SMS /* 6 */:
                            return Function$CC.$default$compose(this, function);
                        case Barcode.TEXT /* 7 */:
                            return Function$CC.$default$compose(this, function);
                        default:
                            return Function$CC.$default$compose(this, function);
                    }
                }
            });
            Objects.requireNonNull(arrayList4);
            map.forEach(new Consumer() { // from class: fbz
                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
                @Override // java.util.function.Consumer
                public final void accept(Object obj4) {
                    int i72 = i2;
                    if (i72 != 0) {
                        if (i72 != 1) {
                            arrayList4.addAll((List) obj4);
                            return;
                        }
                        Integer num = fce.a;
                        ?? r22 = arrayList4;
                        r22.put((String) obj4, Float.valueOf(fce.b(r22.size() + 1, false)));
                        return;
                    }
                    Integer num2 = fce.a;
                    ?? r23 = arrayList4;
                    r23.put((String) obj4, Float.valueOf(fce.b(r23.size() + 1, true)));
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    int i72 = i2;
                    if (i72 != 0) {
                        if (i72 != 1) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            Stream sorted3 = Collection.EL.stream(arrayList4).sorted(new fbg(1));
            f.intValue();
            List list2 = (List) sorted3.limit(10L).map(new fbf(2)).collect(led.a);
            ((lpe) ((lpe) flu.a.f()).j(str13, str14, 182, str8)).t("EchoSharesheetPredictorImpl predictDirectShare finishes, %d result", list2.size());
            egr egrVar = this.j;
            mns createBuilder = bgp.a.createBuilder();
            mrz mrzVar = mrz.AIAI_SHARESHEET_DIRECT_SHARE_REQUEST;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgp bgpVar = (bgp) createBuilder.b;
            bgpVar.c = mrzVar.bu;
            bgpVar.b |= 1;
            egrVar.s((bgp) createBuilder.m());
            return new ewx(str12, list2);
        }
        int i14 = lgq.d;
        return new ewx("share", lmc.a);
    }

    @Override // defpackage.ffs
    public final ffu d() {
        return ffu.i;
    }

    @Override // defpackage.fft
    public final void h(Consumer consumer) {
        if (((exb) this.l.f()).s && !this.k.isEmpty()) {
            lgy lgyVar = (lgy) Collection.EL.stream(this.g.a()).filter(new fbe(3)).collect(led.b(new fbf(3), new fbf(4), new BinaryOperator() { // from class: fbh
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    ewi ewiVar = (ewi) obj;
                    ewi ewiVar2 = (ewi) obj2;
                    int i = fbo.e;
                    return ewiVar;
                }
            }));
            new gbn(gbk.SHARESHEET, lmi.a);
            lgq.m(gbl.b);
            f.intValue();
            kxc.d(knj.C(((gbo) this.k.get()).a(), new kza() { // from class: fbi
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    gbp gbpVar = (gbp) obj;
                    int i = fbo.e;
                    throw null;
                }
            }, this.b)).a(Exception.class, new kza() { // from class: fbd
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    ((lpe) ((lpe) ((lpe) flu.a.h()).i((Exception) obj)).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl", "predictDirectShare", 260, "EchoSharesheetPredictorImpl.java")).s("Failed to get top people from PWM service and convert to PredictionUpdate. Fallback to the existing prediction direct share algorithm.");
                    return fbo.this.c();
                }
            }, this.b).g(new fbn(consumer), this.b);
            return;
        }
        consumer.accept(c());
    }

    public final void i() {
        this.b.execute(new fbj(this, 1));
    }

    @Override // defpackage.ffs
    public final void k() {
        throw null;
    }

    @Override // defpackage.ffs
    public final void e() {
    }

    @Override // defpackage.ffs
    public final void j() {
    }

    @Override // defpackage.ffs
    public final void l(String str) {
    }

    @Override // defpackage.ffs
    public final void f(long j, long j2) {
    }

    @Override // defpackage.ffs
    public final void g(String str, int i) {
    }
}
