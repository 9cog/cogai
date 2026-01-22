package defpackage;

import android.os.Trace;
import android.text.TextUtils;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gyb  reason: default package */
/* loaded from: classes.dex */
public final class gyb implements brk {
    public static final lph a = flh.a;
    private final lgs b;
    private final gzc c;
    private final boolean d;

    public gyb(gzc gzcVar, hdy hdyVar) {
        this.b = gwx.b(gzcVar, hdyVar);
        this.c = gzcVar;
        this.d = ((gvy) hdyVar.f()).d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x04f4, code lost:
        if (r6.size() == 1) goto L132;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x048e A[LOOP:2: B:145:0x048c->B:146:0x048e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0521  */
    @Override // defpackage.bre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        boolean z;
        final boolean z2;
        boolean z3;
        final boolean z4;
        String str2;
        boolean z5;
        boolean z6;
        String str3;
        gyn gynVar;
        boolean z7;
        lgq e;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        lph lphVar;
        int size;
        int i;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        String packageName = bqqVar.a().d().b.getPackageName();
        String className = bqqVar.a().d().b.getClassName();
        mfp mfpVar = (mfp) this.c.c(packageName, className).orElse(null);
        if (mfpVar == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "annotate", 66, "MessageAggregatorSupervisorV2.java")).G("[MessageAggregatorSupervisor] No rules match package %s, activity %s.", packageName, className);
            return;
        }
        int i2 = mfpVar.b;
        if ((i2 & 32) != 0) {
            str = mfpVar.i;
        } else {
            str = null;
        }
        if ((i2 & 128) != 0 && mfpVar.k) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 64) != 0 && mfpVar.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 65536) != 0 && mfpVar.r) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!this.b.p(packageName)) {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "annotate", 80, "MessageAggregatorSupervisorV2.java")).v("MessageAggregatorSupervisor not evaluating event because package %s is not supported", packageName);
            return;
        }
        Trace.beginSection("MASV2");
        final iru iruVar = new iru(bqqVar);
        if ((mfpVar.b & 512) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        final mfr mfrVar = mfpVar.l;
        if (mfrVar == null) {
            mfrVar = mfr.a;
        }
        final lhx lhxVar = new lhx();
        Stream map = Collection.EL.stream(this.b.b(packageName)).flatMap(new Function() { // from class: gxz
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                lph lphVar2 = gyb.a;
                return Collection.EL.stream(((gyp) obj).a(iru.this));
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).map(new Function() { // from class: gya
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                gvs gvsVar = (gvs) obj;
                lph lphVar2 = gyb.a;
                if (z4) {
                    mfr mfrVar2 = mfrVar;
                    final String str4 = gvsVar.a.c;
                    Stream stream = Collection.EL.stream(mfrVar2.b);
                    Objects.requireNonNull(str4);
                    Optional findFirst = stream.filter(new Predicate() { // from class: gxu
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
                            return str4.endsWith((String) obj2);
                        }
                    }).findFirst();
                    if (findFirst.isPresent()) {
                        int length = str4.length() - ((String) findFirst.get()).length();
                        int i3 = 0;
                        String substring = str4.substring(0, length);
                        int length2 = substring.length();
                        while (i3 < length2) {
                            int codePointAt = substring.codePointAt(i3);
                            if (!Character.isWhitespace(codePointAt)) {
                                gvs b = gvsVar.b(gvsVar.a.b(substring));
                                ((lpe) gyb.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "applyTitleModifier", 147, "MessageAggregatorSupervisorV2.java")).G("[MessageAggregatorSupervisor] changes title from %s to %s", str4, substring);
                                return b;
                            }
                            i3 += Character.charCount(codePointAt);
                        }
                        return gvsVar;
                    }
                    return gvsVar;
                }
                return gvsVar;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        Objects.requireNonNull(lhxVar);
        map.forEach(new Consumer() { // from class: gxs
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lhx.this.c((gvs) obj);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        lgq w = lhxVar.f().w();
        if (!w.isEmpty()) {
            lgq lgqVar = (lgq) Collection.EL.stream(w).filter(new Predicate() { // from class: gxt
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i3 = r1;
                    boolean z20 = false;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            gwz gwzVar = (gwz) obj;
                            lph lphVar2 = gyb.a;
                            return gwzVar.a.equals(gwzVar.b);
                        }
                        lph lphVar3 = gyb.a;
                        int i4 = ((gvs) obj).i;
                        if (i4 == 2) {
                            z20 = true;
                        }
                        if (i4 != 0) {
                            return z20;
                        }
                        throw null;
                    }
                    lph lphVar4 = gyb.a;
                    int i5 = ((gvs) obj).i;
                    if (i5 == 1) {
                        z20 = true;
                    }
                    if (i5 != 0) {
                        return z20;
                    }
                    throw null;
                }
            }).collect(led.a);
            lgq lgqVar2 = (lgq) Collection.EL.stream(w).filter(new Predicate() { // from class: gxt
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i3 = r1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i3 = r1;
                    boolean z20 = false;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            gwz gwzVar = (gwz) obj;
                            lph lphVar2 = gyb.a;
                            return gwzVar.a.equals(gwzVar.b);
                        }
                        lph lphVar3 = gyb.a;
                        int i4 = ((gvs) obj).i;
                        if (i4 == 2) {
                            z20 = true;
                        }
                        if (i4 != 0) {
                            return z20;
                        }
                        throw null;
                    }
                    lph lphVar4 = gyb.a;
                    int i5 = ((gvs) obj).i;
                    if (i5 == 1) {
                        z20 = true;
                    }
                    if (i5 != 0) {
                        return z20;
                    }
                    throw null;
                }
            }).collect(led.a);
            if (lgqVar.isEmpty() || !lgqVar2.isEmpty()) {
                str2 = "annotate";
                z5 = z;
            } else {
                gyn gynVar2 = (gyn) Optional.ofNullable(gyo.c(bqqVar)).map(new Function() { // from class: gxv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                lgq lgqVar3 = gynVar2.b;
                if (!lgqVar3.isEmpty() ? lgqVar.size() > lgqVar3.size() : !lgqVar.isEmpty()) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (z19) {
                    str2 = "annotate";
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processZeroStateTurns", 359, "MessageAggregatorSupervisorV2.java")).s("Zero State New Message Received");
                } else {
                    str2 = "annotate";
                }
                bqqVar.e(gyo.d, new gyo(new gyn(lgq.j(lgqVar), gynVar2.c)));
                z5 = z;
                bqqVar.d(gvt.d, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(((bqx) bqjVar).b), false, false, str), lgqVar, z19, false));
            }
            if (!lgqVar2.isEmpty()) {
                boolean z20 = this.d;
                gyn gynVar3 = (gyn) Optional.ofNullable(gyo.b(bqqVar)).map(new Function() { // from class: gxv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                gyn gynVar4 = (gyn) Optional.ofNullable(gyo.a(bqqVar)).map(new Function() { // from class: gxv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                bqqVar.e(gyo.b, null);
                bqqVar.e(gyo.e, null);
                bqqVar.e(gvt.b, null);
                bqqVar.e(gvt.e, null);
                bqqVar.e(gvt.c, null);
                if (mfpVar.w && z20) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((mfpVar.b & 524288) != 0 && lgqVar2.size() > 1) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 190, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] Using Alignment algorithm for message turns");
                    int size2 = lgqVar2.size();
                    int i3 = Integer.MIN_VALUE;
                    int i4 = Integer.MIN_VALUE;
                    int i5 = 0;
                    int i6 = Integer.MAX_VALUE;
                    while (i5 < size2) {
                        int i7 = size2;
                        gvs gvsVar = (gvs) lgqVar2.get(i5);
                        String str4 = str;
                        int i8 = gvsVar.g;
                        if (i8 != i3) {
                            i6 = Math.min(i8, i6);
                        }
                        int i9 = gvsVar.h;
                        int i10 = i4;
                        if (i9 != Integer.MAX_VALUE) {
                            i4 = Math.max(i10, i9);
                        }
                        i5++;
                        size2 = i7;
                        str = str4;
                        i3 = Integer.MIN_VALUE;
                    }
                    str3 = str;
                    int i11 = i6;
                    int i12 = i4;
                    lph lphVar2 = a;
                    z7 = z5;
                    ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 207, "MessageAggregatorSupervisorV2.java")).x("[MessageAggregatorSupervisor] MinLeft = %d, maxRight = %d", i11, i12);
                    if ((mfpVar.b & 1048576) != 0 && mfpVar.v) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 && z16) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 213, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] Switching to RTL Mode");
                    }
                    ArrayList arrayList = new ArrayList();
                    int size3 = lgqVar2.size();
                    int i13 = 0;
                    while (i13 < size3) {
                        int i14 = size3;
                        gvs gvsVar2 = (gvs) lgqVar2.get(i13);
                        boolean z21 = gvsVar2.e;
                        lph lphVar3 = a;
                        gyn gynVar5 = gynVar4;
                        lgq lgqVar4 = lgqVar2;
                        ((lpe) lphVar3.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 219, "MessageAggregatorSupervisorV2.java")).v("[MessageAggregatorSupervisor][Reported: %s]", Boolean.valueOf(gvsVar2.e));
                        int i15 = gvsVar2.g;
                        if (i15 == i11 && gvsVar2.h != i12) {
                            z18 = false;
                        } else if (gvsVar2.h == i12 && i15 != i11) {
                            z18 = true;
                        } else {
                            z18 = z21;
                        }
                        if (z17) {
                            boolean z22 = !z18;
                            arrayList.add(gvsVar2.a(z22));
                            ((lpe) lphVar3.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 231, "MessageAggregatorSupervisorV2.java")).v("[MessageAggregatorSupervisor][Updated: ] %s", Boolean.valueOf(z22));
                        } else {
                            arrayList.add(gvsVar2.a(z18));
                            ((lpe) lphVar3.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 234, "MessageAggregatorSupervisorV2.java")).v("[MessageAggregatorSupervisor][Updated: ] %s", Boolean.valueOf(z18));
                        }
                        i13++;
                        size3 = i14;
                        gynVar4 = gynVar5;
                        lgqVar2 = lgqVar4;
                    }
                    gynVar = gynVar4;
                    e = gyl.e(lgq.j(arrayList), gynVar3.b, bqqVar, z2, z3, z6);
                } else {
                    str3 = str;
                    gynVar = gynVar4;
                    z7 = z5;
                    e = gyl.e(lgqVar2, gynVar3.b, bqqVar, z2, z3, z6);
                }
                if (e != null && !e.isEmpty()) {
                    gyn gynVar6 = new gyn(e, bqqVar.a().k());
                    if (gynVar6.a(gynVar3)) {
                        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 265, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] Identical MessageState captured.");
                    } else {
                        gyn gynVar7 = gynVar;
                        List list = (List) Collection.EL.stream(gynVar7.b).collect(Collectors.toCollection(new Supplier() { // from class: gxy
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                if (r1 != 0) {
                                    return new ArrayList();
                                }
                                return new gxa();
                            }
                        }));
                        if (!list.isEmpty()) {
                            final gvs gvsVar3 = (gvs) hgz.v(e);
                            final gvs gvsVar4 = (gvs) hgz.v(list);
                            if (Collection.EL.stream(list).anyMatch(new Predicate() { // from class: gxw
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                public final /* synthetic */ Predicate negate() {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$negate(this);
                                    }
                                    return Predicate$CC.$default$negate(this);
                                }

                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    if (r3 != 0) {
                                        lph lphVar4 = gyb.a;
                                        return ((gvs) obj).f(gvsVar3, z2);
                                    }
                                    lph lphVar5 = gyb.a;
                                    return ((gvs) obj).f(gvsVar3, z2);
                                }
                            })) {
                                int min = Math.min(e.size() - 1, list.size());
                                if (min > 0) {
                                    if (gwx.c(list.subList(list.size() - min, list.size()), e.subList((e.size() - 1) - min, e.size() - 1), z2)) {
                                        z10 = true;
                                        if (z10 && !gvsVar3.f(gvsVar4, z2)) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z10;
                                    }
                                }
                                z10 = false;
                                if (z10) {
                                }
                                z8 = false;
                                z9 = z10;
                            } else if (Collection.EL.stream(e).noneMatch(new Predicate() { // from class: gxw
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                public final /* synthetic */ Predicate negate() {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$negate(this);
                                    }
                                    return Predicate$CC.$default$negate(this);
                                }

                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    if (r3 != 0) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    if (r3 != 0) {
                                        lph lphVar4 = gyb.a;
                                        return ((gvs) obj).f(gvsVar4, z2);
                                    }
                                    lph lphVar5 = gyb.a;
                                    return ((gvs) obj).f(gvsVar4, z2);
                                }
                            })) {
                                z8 = true;
                                z9 = false;
                            }
                            gyq gyqVar = new gyq(z9, z8);
                            z11 = gyqVar.a;
                            boolean z23 = gyqVar.b;
                            lphVar = a;
                            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 279, "MessageAggregatorSupervisorV2.java")).J("[MessageAggregatorSupervisor] isScroll %s, hasNewMessage %s", z23, z11);
                            if (lphVar.m().S()) {
                                Collection.EL.forEach(e, new Consumer() { // from class: gxx
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        ((lpe) gyb.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 282, "MessageAggregatorSupervisorV2.java")).v("%s", ((gvs) obj).j());
                                    }

                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                            }
                            if (z11) {
                                list.clear();
                                list.addAll(e);
                            }
                            gxa gxaVar = (gxa) Optional.ofNullable((gxa) bqqVar.c(bqqVar.a(), gxa.a)).orElseGet(new Supplier() { // from class: gxy
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    if (r1 != 0) {
                                        return new ArrayList();
                                    }
                                    return new gxa();
                                }
                            });
                            lgq lgqVar5 = gynVar6.b;
                            size = lgqVar5.size();
                            i = 0;
                            while (i < size) {
                                gvs gvsVar5 = (gvs) lgqVar5.get(i);
                                ilw ilwVar = new ilw();
                                ilwVar.g(gvsVar5.c.c);
                                ilwVar.h(gvsVar5.a.c);
                                gxaVar.b.add(ilwVar.f());
                                i++;
                                lgqVar5 = lgqVar5;
                            }
                            lgq j = lgq.j(list);
                            if (!z7) {
                                lhz G = lhz.G(gxaVar.b);
                                if (G.size() <= 2 && Collection.EL.stream(G).filter(new Predicate() { // from class: gxt
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        int i32 = r1;
                                        if (i32 != 0) {
                                            if (i32 != 1) {
                                                return Predicate$CC.$default$and(this, predicate);
                                            }
                                            return Predicate$CC.$default$and(this, predicate);
                                        }
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    public final /* synthetic */ Predicate negate() {
                                        int i32 = r1;
                                        if (i32 != 0) {
                                            if (i32 != 1) {
                                                return Predicate$CC.$default$negate(this);
                                            }
                                            return Predicate$CC.$default$negate(this);
                                        }
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        int i32 = r1;
                                        if (i32 != 0) {
                                            if (i32 != 1) {
                                                return Predicate$CC.$default$or(this, predicate);
                                            }
                                            return Predicate$CC.$default$or(this, predicate);
                                        }
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        int i32 = r1;
                                        boolean z202 = false;
                                        if (i32 != 0) {
                                            if (i32 != 1) {
                                                gwz gwzVar = (gwz) obj;
                                                lph lphVar22 = gyb.a;
                                                return gwzVar.a.equals(gwzVar.b);
                                            }
                                            lph lphVar32 = gyb.a;
                                            int i42 = ((gvs) obj).i;
                                            if (i42 == 2) {
                                                z202 = true;
                                            }
                                            if (i42 != 0) {
                                                return z202;
                                            }
                                            throw null;
                                        }
                                        lph lphVar4 = gyb.a;
                                        int i52 = ((gvs) obj).i;
                                        if (i52 == 1) {
                                            z202 = true;
                                        }
                                        if (i52 != 0) {
                                            return z202;
                                        }
                                        throw null;
                                    }
                                }).count() == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                gxb gxbVar = new gxb();
                                gxbVar.b(z14);
                                if (z14) {
                                    z15 = true;
                                }
                                z15 = false;
                                gxbVar.c(z15);
                                gxc a2 = gxbVar.a();
                                boolean z24 = a2.a;
                                z13 = !z24;
                                if (!z24) {
                                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 309, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor]  In a Group Conversation");
                                }
                                if (a2.b) {
                                    z12 = false;
                                } else {
                                    z12 = z7;
                                }
                            } else {
                                z12 = z7;
                                z13 = false;
                            }
                            bqqVar.e(gyo.a, new gyo(gynVar6));
                            bqqVar.e(gyo.c, new gyo(new gyn(j, gynVar7.c)));
                            bqqVar.d(gvt.a, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(((bqx) bqjVar).b), z12, z13, str3), e, z11, z23));
                            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", str2, 128, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] Successfully processed MessageTurns");
                        }
                        z8 = false;
                        z9 = true;
                        gyq gyqVar2 = new gyq(z9, z8);
                        z11 = gyqVar2.a;
                        boolean z232 = gyqVar2.b;
                        lphVar = a;
                        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 279, "MessageAggregatorSupervisorV2.java")).J("[MessageAggregatorSupervisor] isScroll %s, hasNewMessage %s", z232, z11);
                        if (lphVar.m().S()) {
                        }
                        if (z11) {
                        }
                        gxa gxaVar2 = (gxa) Optional.ofNullable((gxa) bqqVar.c(bqqVar.a(), gxa.a)).orElseGet(new Supplier() { // from class: gxy
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                if (r1 != 0) {
                                    return new ArrayList();
                                }
                                return new gxa();
                            }
                        });
                        lgq lgqVar52 = gynVar6.b;
                        size = lgqVar52.size();
                        i = 0;
                        while (i < size) {
                        }
                        lgq j2 = lgq.j(list);
                        if (!z7) {
                        }
                        bqqVar.e(gyo.a, new gyo(gynVar6));
                        bqqVar.e(gyo.c, new gyo(new gyn(j2, gynVar7.c)));
                        bqqVar.d(gvt.a, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(((bqx) bqjVar).b), z12, z13, str3), e, z11, z232));
                        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", str2, 128, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] Successfully processed MessageTurns");
                    }
                } else {
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisorV2", "processAllMessageTurns", 256, "MessageAggregatorSupervisorV2.java")).s("[MessageAggregatorSupervisor] MessageTurns should never be empty.");
                }
            }
        }
        Trace.endSection();
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
