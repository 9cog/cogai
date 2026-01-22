package defpackage;

import android.os.Trace;
import j$.time.LocalDateTime;
import j$.time.format.DateTimeFormatter;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gxh  reason: default package */
/* loaded from: classes.dex */
public final class gxh implements gyp {
    public final mft a;
    public final lhz b;
    public final mfp c;
    public final hdy d;

    public gxh(mft mftVar, lhz lhzVar, mfp mfpVar, hdy hdyVar) {
        this.a = mftVar;
        this.b = lhzVar;
        this.c = mfpVar;
        this.d = hdyVar;
    }

    @Override // defpackage.gyp
    public final List a(final iru iruVar) {
        Trace.beginSection("LCAS.onView");
        Stream stream = Collection.EL.stream(iruVar.a(this.a));
        final icq icqVar = (icq) iruVar.a;
        Trace.endSection();
        return lgq.j((List) stream.map(new Function() { // from class: gxd
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Code restructure failed: missing block: B:123:0x028c, code lost:
                if (r7.c.toLowerCase(java.util.Locale.ROOT).equals(r10.c.toLowerCase(java.util.Locale.ROOT)) == false) goto L225;
             */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0299  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x02c7  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0338  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x034b  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x0354  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x035e  */
            /* JADX WARN: Removed duplicated region for block: B:164:0x0368  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0374  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x037e  */
            /* JADX WARN: Removed duplicated region for block: B:171:0x0388  */
            /* JADX WARN: Removed duplicated region for block: B:174:0x03a2  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x03ac  */
            /* JADX WARN: Type inference failed for: r0v48, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v50, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v56, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v2, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v0, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v47, types: [bqq, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v50, types: [bqq, java.lang.Object] */
            @Override // java.util.function.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                String str;
                String str2;
                boolean z;
                boolean z2;
                gvq gvqVar;
                gvq gvqVar2;
                gvq gvqVar3;
                gwy c;
                CharSequence z3;
                lnq lnqVar;
                Object obj2;
                gxd gxdVar = this;
                hdg hdgVar = (hdg) obj;
                EnumMap enumMap = new EnumMap(mft.class);
                final iru iruVar2 = iruVar;
                gvq i = icq.i(iruVar2.c, hdgVar);
                gxh gxhVar = gxh.this;
                mft mftVar = gxhVar.a;
                enumMap.put((EnumMap) mftVar, (mft) i);
                lnq it = gxhVar.b.iterator();
                while (true) {
                    str = null;
                    r8 = null;
                    r8 = null;
                    hdg hdgVar2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    icq icqVar2 = icqVar;
                    mft mftVar2 = (mft) it.next();
                    long j = Long.MAX_VALUE;
                    if (mftVar2.equals(mft.CONTACT_NAME)) {
                        PriorityQueue priorityQueue = new PriorityQueue(100, Comparator.CC.comparing(new Function() { // from class: gzm
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX WARN: Type inference failed for: r0v2, types: [bqq, java.lang.Object] */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                return Float.valueOf(grx.e(iru.this.c, (hdg) obj3).e);
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new java.util.Comparator() { // from class: gzn
                            @Override // java.util.Comparator
                            public final int compare(Object obj3, Object obj4) {
                                return Float.compare(((Float) obj4).floatValue(), ((Float) obj3).floatValue());
                            }
                        }));
                        for (hdg hdgVar3 : iruVar2.a(mftVar2)) {
                            long f = icqVar2.f(hdgVar, hdgVar3);
                            float f2 = grx.e(iruVar2.c, hdgVar).e;
                            lnq lnqVar2 = it;
                            float f3 = grx.e(iruVar2.c, hdgVar3).e;
                            int i2 = (f > j ? 1 : (f == j ? 0 : -1));
                            if (i2 < 0) {
                                hdgVar2 = hdgVar3;
                                j = f;
                            } else if (i2 == 0 && f != 2147483647L && f3 < f2) {
                                priorityQueue.add(hdgVar3);
                            }
                            it = lnqVar2;
                        }
                        lnqVar = it;
                        if (hdgVar2 != null) {
                            if (grx.e(iruVar2.c, hdgVar2).e < grx.e(iruVar2.c, hdgVar).e) {
                                priorityQueue.add(hdgVar2);
                            }
                            if (!priorityQueue.isEmpty()) {
                                hdgVar2 = (hdg) priorityQueue.remove();
                            }
                        }
                    } else {
                        lnqVar = it;
                        if (mftVar2.equals(mft.TITLE) && !iruVar2.a(mftVar2).isEmpty()) {
                            Stream filter = Collection.EL.stream(iruVar2.a(mftVar2)).filter(new Predicate() { // from class: gzl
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
                                public final boolean test(Object obj3) {
                                    hdg hdgVar4 = (hdg) obj3;
                                    if (hdgVar4 != null && hdgVar4.d() != null) {
                                        return true;
                                    }
                                    return false;
                                }
                            });
                            int i3 = lgq.d;
                            lgq lgqVar = (lgq) filter.collect(led.a);
                            if (lgqVar.isEmpty()) {
                                obj2 = iruVar2.a(mftVar2).get(0);
                            } else {
                                obj2 = lgqVar.get(0);
                            }
                            hdgVar2 = (hdg) obj2;
                        } else if (mftVar2.equals(mft.DELETION_REQUESTED) && !iruVar2.a(mftVar2).isEmpty()) {
                            hdgVar2 = (hdg) iruVar2.a(mftVar2).get(0);
                        } else if (!mftVar2.equals(mft.STATUS_TEXT) && !mftVar2.equals(mft.PROFILE_IMAGE)) {
                            for (hdg hdgVar4 : iruVar2.a(mftVar2)) {
                                long f4 = icqVar2.f(hdgVar, hdgVar4);
                                int i4 = (f4 > j ? 1 : (f4 == j ? 0 : -1));
                                if (i4 < 0) {
                                    hdgVar2 = hdgVar4;
                                }
                                if (i4 < 0) {
                                    j = f4;
                                }
                            }
                        } else {
                            Iterator it2 = iruVar2.a(mftVar2).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                hdg hdgVar5 = (hdg) it2.next();
                                Object obj3 = iruVar2.a;
                                if (hdgVar5 != null && hdgVar != null) {
                                    String c2 = hdgVar5.c();
                                    hdg hdgVar6 = hdgVar;
                                    for (int i5 = 0; i5 < 4; i5++) {
                                        if (hdgVar6 != null) {
                                            hdgVar6 = ((icq) obj3).g(hdgVar6.c());
                                        } else {
                                            hdgVar6 = null;
                                        }
                                    }
                                    if (hdgVar6 != null && hdgVar6.b() != null && hdgVar6.b().equals(c2)) {
                                        hdgVar2 = hdgVar5;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (hdgVar2 != null) {
                        enumMap.put((EnumMap) mftVar2, (mft) icq.i(iruVar2.c, hdgVar2));
                    }
                    gxdVar = this;
                    it = lnqVar;
                }
                lgy h = lgy.h(enumMap);
                mfp mfpVar = gxhVar.c;
                hdy hdyVar = gxhVar.d;
                DateTimeFormatter dateTimeFormatter = gww.a;
                gvq gvqVar4 = (gvq) h.get(mftVar);
                if (gvqVar4 == null) {
                    return Optional.empty();
                }
                gvq gvqVar5 = (gvq) h.get(mft.TITLE);
                if (gvqVar5 == null) {
                    gvqVar5 = gvq.a;
                }
                gvq gvqVar6 = gvqVar5;
                gvq gvqVar7 = (gvq) h.get(mft.QUOTED_CONTACT_NAME);
                gvq gvqVar8 = (gvq) h.get(mft.CONTACT_NAME);
                if (mfpVar != null) {
                    str2 = mfpVar.m;
                } else {
                    str2 = null;
                }
                if (gvqVar7 != null) {
                    str = gvqVar7.c;
                }
                int ordinal = mftVar.ordinal();
                if (ordinal != 1) {
                    if (ordinal != 3) {
                        if (ordinal != 20) {
                            if (ordinal != 22) {
                                if (ordinal != 13) {
                                }
                            }
                        } else {
                            gvq gvqVar9 = (gvq) h.get(mft.STATUS_TEXT);
                            if (((gvq) h.get(mft.PROFILE_IMAGE)) != null) {
                                ((lpe) gww.b.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/Aggregators", "isSentMessage", 273, "Aggregators.java")).s("[Aggregators] Correcting Sent Text into Received Message");
                                z = false;
                            } else if (gvqVar9 != null) {
                                ((lpe) gww.b.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/Aggregators", "isSentMessage", 277, "Aggregators.java")).s("[Aggregators] Correcting Received Text into Sent Message");
                            }
                        }
                    } else if (gvqVar8 != null && gvqVar6 != gvq.a) {
                    }
                    final gvq gvqVar10 = (gvq) h.get(mft.DELETION_REQUESTED);
                    if (mfpVar != null) {
                        moo mooVar = mfpVar.s;
                        if (gvqVar10 != null && gvqVar10.c != null && !mooVar.isEmpty() && Collection.EL.stream(mooVar).anyMatch(new Predicate() { // from class: gwu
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
                                DateTimeFormatter dateTimeFormatter2 = gww.a;
                                return gvq.this.c.startsWith((String) obj4);
                            }
                        })) {
                            z2 = true;
                            String str3 = gvqVar4.c;
                            if (((gvy) hdyVar.f()).e) {
                                Optional flatMap = Collection.EL.stream(mfpVar.c).filter(new gwv(1)).findFirst().flatMap(new Function() { // from class: gwt
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj4) {
                                        if (r1 != 0) {
                                            DateTimeFormatter dateTimeFormatter2 = gww.a;
                                            return Collection.EL.stream(((mfc) obj4).f).filter(new gwv(0)).findFirst();
                                        }
                                        DateTimeFormatter dateTimeFormatter3 = gww.a;
                                        return Collection.EL.stream(((mfs) obj4).e).filter(new gwv(2)).findFirst();
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).flatMap(new Function() { // from class: gwt
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj4) {
                                        if (r1 != 0) {
                                            DateTimeFormatter dateTimeFormatter2 = gww.a;
                                            return Collection.EL.stream(((mfc) obj4).f).filter(new gwv(0)).findFirst();
                                        }
                                        DateTimeFormatter dateTimeFormatter3 = gww.a;
                                        return Collection.EL.stream(((mfs) obj4).e).filter(new gwv(2)).findFirst();
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                if (flatMap.isPresent() && (z3 = hdgVar.b.z()) != null) {
                                    String str4 = ((mfh) flatMap.get()).c;
                                    String charSequence = z3.toString();
                                    int lastIndexOf = charSequence.lastIndexOf(str3);
                                    if (lastIndexOf >= 0 && lastIndexOf < charSequence.length()) {
                                        String trim = charSequence.substring(0, lastIndexOf).trim();
                                        int lastIndexOf2 = trim.lastIndexOf(str4);
                                        if (lastIndexOf2 >= 0 && lastIndexOf2 < trim.length()) {
                                            gvqVar = gvq.a(trim.substring(0, lastIndexOf2).trim());
                                            gvqVar2 = (gvq) h.get(mft.DATE_TIME);
                                            if (gvqVar2 == null) {
                                                gvqVar2 = (gvq) h.get(mft.TIME);
                                            }
                                            if (gvqVar2 == null) {
                                                gvqVar2 = (gvq) h.get(mft.DATE);
                                            }
                                            if (gvqVar2 == null) {
                                                gvqVar2 = gvq.a(LocalDateTime.now(lxv.a).format(gww.a));
                                            }
                                            gvqVar3 = (gvq) h.get(mft.SUBTITLE);
                                            if (gvqVar3 == null) {
                                                gvqVar3 = gvq.a;
                                            }
                                            gvq gvqVar11 = gvqVar3;
                                            int i6 = Integer.MAX_VALUE;
                                            int i7 = Integer.MIN_VALUE;
                                            if (mfpVar == null && (mfpVar.b & 524288) != 0) {
                                                int i8 = mfpVar.u;
                                                ((lpe) gww.b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/Aggregators", "getAlignment", 105, "Aggregators.java")).t("[Aggregators] [Parent Number: %d]", i8);
                                                if (mftVar.equals(mft.SENT_MESSAGE_TEXT) || mftVar.equals(mft.RECEIVED_MESSAGE_TEXT)) {
                                                    bra e = iruVar2.c.a().e();
                                                    Optional optional = gvqVar4.b;
                                                    if (optional != null && optional.isPresent()) {
                                                        hdg c3 = e.c(((hdg) gvqVar4.b.get()).b());
                                                        for (int i9 = 0; i9 < i8 && c3 != null; i9++) {
                                                            c3 = e.c(c3.c());
                                                        }
                                                        if (c3 != null) {
                                                            brb brbVar = c3.b;
                                                            i7 = brbVar.e();
                                                            i6 = brbVar.q() + brbVar.e();
                                                        }
                                                        ((lpe) gww.b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/Aggregators", "getAlignment", 130, "Aggregators.java")).K("[Aggregators][Alignment][Node: %s][Left: %d][Right: %d]", gvqVar4.c, Integer.valueOf(i7), Integer.valueOf(i6));
                                                        jsc jscVar = new jsc();
                                                        jscVar.d(i7);
                                                        jscVar.e(i6);
                                                        c = jscVar.c();
                                                    }
                                                }
                                                jsc jscVar2 = new jsc();
                                                jscVar2.d(Integer.MIN_VALUE);
                                                jscVar2.e(Integer.MAX_VALUE);
                                                c = jscVar2.c();
                                            } else {
                                                jsc jscVar3 = new jsc();
                                                jscVar3.d(Integer.MIN_VALUE);
                                                jscVar3.e(Integer.MAX_VALUE);
                                                c = jscVar3.c();
                                            }
                                            return Optional.of(gvs.i(gvqVar6, gvqVar11, gvqVar4, gvqVar, gvqVar2, z, 1, z2, c.a, c.b));
                                        }
                                        if (!z && !mfpVar.p) {
                                            gvqVar = gvq.a("User");
                                        } else {
                                            if (!mftVar.equals(mft.RECEIVER_QUOTED_TEXT)) {
                                                gvqVar = (gvq) h.get(mft.QUOTED_CONTACT_NAME);
                                            } else {
                                                gvqVar = (gvq) h.get(mft.CONTACT_NAME);
                                            }
                                            if (gvqVar == null) {
                                                gvqVar = (gvq) h.get(mft.TITLE);
                                            }
                                            if (gvqVar == null) {
                                                gvqVar = gvq.a;
                                            }
                                        }
                                        gvqVar2 = (gvq) h.get(mft.DATE_TIME);
                                        if (gvqVar2 == null) {
                                        }
                                        if (gvqVar2 == null) {
                                        }
                                        if (gvqVar2 == null) {
                                        }
                                        gvqVar3 = (gvq) h.get(mft.SUBTITLE);
                                        if (gvqVar3 == null) {
                                        }
                                        gvq gvqVar112 = gvqVar3;
                                        int i62 = Integer.MAX_VALUE;
                                        int i72 = Integer.MIN_VALUE;
                                        if (mfpVar == null) {
                                        }
                                        jsc jscVar32 = new jsc();
                                        jscVar32.d(Integer.MIN_VALUE);
                                        jscVar32.e(Integer.MAX_VALUE);
                                        c = jscVar32.c();
                                        return Optional.of(gvs.i(gvqVar6, gvqVar112, gvqVar4, gvqVar, gvqVar2, z, 1, z2, c.a, c.b));
                                    }
                                }
                            }
                            if (!z) {
                            }
                            if (!mftVar.equals(mft.RECEIVER_QUOTED_TEXT)) {
                            }
                            if (gvqVar == null) {
                            }
                            if (gvqVar == null) {
                            }
                            gvqVar2 = (gvq) h.get(mft.DATE_TIME);
                            if (gvqVar2 == null) {
                            }
                            if (gvqVar2 == null) {
                            }
                            if (gvqVar2 == null) {
                            }
                            gvqVar3 = (gvq) h.get(mft.SUBTITLE);
                            if (gvqVar3 == null) {
                            }
                            gvq gvqVar1122 = gvqVar3;
                            int i622 = Integer.MAX_VALUE;
                            int i722 = Integer.MIN_VALUE;
                            if (mfpVar == null) {
                            }
                            jsc jscVar322 = new jsc();
                            jscVar322.d(Integer.MIN_VALUE);
                            jscVar322.e(Integer.MAX_VALUE);
                            c = jscVar322.c();
                            return Optional.of(gvs.i(gvqVar6, gvqVar1122, gvqVar4, gvqVar, gvqVar2, z, 1, z2, c.a, c.b));
                        }
                    }
                    z2 = false;
                    String str32 = gvqVar4.c;
                    if (((gvy) hdyVar.f()).e) {
                    }
                    if (!z) {
                    }
                    if (!mftVar.equals(mft.RECEIVER_QUOTED_TEXT)) {
                    }
                    if (gvqVar == null) {
                    }
                    if (gvqVar == null) {
                    }
                    gvqVar2 = (gvq) h.get(mft.DATE_TIME);
                    if (gvqVar2 == null) {
                    }
                    if (gvqVar2 == null) {
                    }
                    if (gvqVar2 == null) {
                    }
                    gvqVar3 = (gvq) h.get(mft.SUBTITLE);
                    if (gvqVar3 == null) {
                    }
                    gvq gvqVar11222 = gvqVar3;
                    int i6222 = Integer.MAX_VALUE;
                    int i7222 = Integer.MIN_VALUE;
                    if (mfpVar == null) {
                    }
                    jsc jscVar3222 = new jsc();
                    jscVar3222.d(Integer.MIN_VALUE);
                    jscVar3222.e(Integer.MAX_VALUE);
                    c = jscVar3222.c();
                    return Optional.of(gvs.i(gvqVar6, gvqVar11222, gvqVar4, gvqVar, gvqVar2, z, 1, z2, c.a, c.b));
                }
                z = true;
                final gvq gvqVar102 = (gvq) h.get(mft.DELETION_REQUESTED);
                if (mfpVar != null) {
                }
                z2 = false;
                String str322 = gvqVar4.c;
                if (((gvy) hdyVar.f()).e) {
                }
                if (!z) {
                }
                if (!mftVar.equals(mft.RECEIVER_QUOTED_TEXT)) {
                }
                if (gvqVar == null) {
                }
                if (gvqVar == null) {
                }
                gvqVar2 = (gvq) h.get(mft.DATE_TIME);
                if (gvqVar2 == null) {
                }
                if (gvqVar2 == null) {
                }
                if (gvqVar2 == null) {
                }
                gvqVar3 = (gvq) h.get(mft.SUBTITLE);
                if (gvqVar3 == null) {
                }
                gvq gvqVar112222 = gvqVar3;
                int i62222 = Integer.MAX_VALUE;
                int i72222 = Integer.MIN_VALUE;
                if (mfpVar == null) {
                }
                jsc jscVar32222 = new jsc();
                jscVar32222.d(Integer.MIN_VALUE);
                jscVar32222.e(Integer.MAX_VALUE);
                c = jscVar32222.c();
                return Optional.of(gvs.i(gvqVar6, gvqVar112222, gvqVar4, gvqVar, gvqVar2, z, 1, z2, c.a, c.b));
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: gxe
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
            public final boolean test(Object obj) {
                return ((Optional) obj).isPresent();
            }
        }).map(new Function() { // from class: gxf
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (gvs) ((Optional) obj).get();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).distinct().collect(Collectors.toCollection(new Supplier() { // from class: gxg
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        })));
    }
}
