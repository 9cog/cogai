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
@Deprecated
/* renamed from: gxr  reason: default package */
/* loaded from: classes.dex */
public final class gxr implements brk {
    public static final lph a = flh.a;
    private final lgs b;
    private final gzc c;
    private final boolean d;

    public gxr(gzc gzcVar, hdy hdyVar) {
        this.b = gwx.b(gzcVar, hdyVar);
        this.c = gzcVar;
        this.d = ((gvy) hdyVar.f()).d;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05c4  */
    @Override // defpackage.bre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        boolean z;
        boolean z2;
        boolean z3;
        final boolean z4;
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        lgq lgqVar;
        String str2;
        gyn gynVar;
        String str3;
        boolean z8;
        gyn gynVar2;
        gyn gynVar3;
        lgq e;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        bqq bqqVar2;
        lgq lgqVar2;
        gyn gynVar4;
        gyn gynVar5;
        String str4;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        String packageName = bqqVar.a().d().b.getPackageName();
        String className = bqqVar.a().d().b.getClassName();
        String str5 = null;
        mfp mfpVar = (mfp) this.c.c(packageName, className).orElse(null);
        if (mfpVar == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "annotate", 69, "MessageAggregatorSupervisor.java")).G("[MessageAggregatorSupervisor] No rules match package %s, activity %s.", packageName, className);
            return;
        }
        int i = mfpVar.b;
        if ((i & 32) != 0) {
            str5 = mfpVar.i;
        }
        String str6 = str5;
        if ((i & 128) != 0 && mfpVar.k) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 64) != 0 && mfpVar.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 65536) != 0 && mfpVar.r) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!this.b.p(packageName)) {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "annotate", 83, "MessageAggregatorSupervisor.java")).v("MessageAggregatorSupervisor not evaluating event because package %s is not supported", packageName);
            return;
        }
        Trace.beginSection("MAS");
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
        Stream map = Collection.EL.stream(this.b.b(packageName)).flatMap(new Function() { // from class: gxk
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                lph lphVar = gxr.a;
                return Collection.EL.stream(((gyp) obj).a(iru.this));
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).map(new Function() { // from class: gxl
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                gvs gvsVar = (gvs) obj;
                lph lphVar = gxr.a;
                if (z4) {
                    mfr mfrVar2 = mfrVar;
                    final String str7 = gvsVar.a.c;
                    Stream stream = Collection.EL.stream(mfrVar2.b);
                    Objects.requireNonNull(str7);
                    Optional findFirst = stream.filter(new Predicate() { // from class: gxj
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
                            return str7.endsWith((String) obj2);
                        }
                    }).findFirst();
                    if (findFirst.isPresent()) {
                        int length = str7.length() - ((String) findFirst.get()).length();
                        int i2 = 0;
                        String substring = str7.substring(0, length);
                        int length2 = substring.length();
                        while (i2 < length2) {
                            int codePointAt = substring.codePointAt(i2);
                            if (!Character.isWhitespace(codePointAt)) {
                                gvs b = gvsVar.b(gvsVar.a.b(substring));
                                ((lpe) gxr.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "applyTitleModifier", 150, "MessageAggregatorSupervisor.java")).G("[MessageAggregatorSupervisor] changes title from %s to %s", str7, substring);
                                return b;
                            }
                            i2 += Character.charCount(codePointAt);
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
        map.forEach(new Consumer() { // from class: gxm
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
            lgq lgqVar3 = (lgq) Collection.EL.stream(w).filter(new Predicate() { // from class: gxn
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i2 = r1;
                    boolean z21 = false;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            lph lphVar = gxr.a;
                            int i3 = ((gvs) obj).i;
                            if (i3 == 1) {
                                z21 = true;
                            }
                            if (i3 != 0) {
                                return z21;
                            }
                            throw null;
                        }
                        gwz gwzVar = (gwz) obj;
                        lph lphVar2 = gxr.a;
                        return gwzVar.a.equals(gwzVar.b);
                    }
                    lph lphVar3 = gxr.a;
                    int i4 = ((gvs) obj).i;
                    if (i4 == 2) {
                        z21 = true;
                    }
                    if (i4 != 0) {
                        return z21;
                    }
                    throw null;
                }
            }).collect(led.a);
            lgq lgqVar4 = (lgq) Collection.EL.stream(w).filter(new Predicate() { // from class: gxn
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    int i2 = r1;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i2 = r1;
                    boolean z21 = false;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            lph lphVar = gxr.a;
                            int i3 = ((gvs) obj).i;
                            if (i3 == 1) {
                                z21 = true;
                            }
                            if (i3 != 0) {
                                return z21;
                            }
                            throw null;
                        }
                        gwz gwzVar = (gwz) obj;
                        lph lphVar2 = gxr.a;
                        return gwzVar.a.equals(gwzVar.b);
                    }
                    lph lphVar3 = gxr.a;
                    int i4 = ((gvs) obj).i;
                    if (i4 == 2) {
                        z21 = true;
                    }
                    if (i4 != 0) {
                        return z21;
                    }
                    throw null;
                }
            }).collect(led.a);
            if (lgqVar3.isEmpty() || !lgqVar4.isEmpty()) {
                str = "annotate";
                z5 = z;
                z6 = z2;
            } else {
                gyn gynVar6 = (gyn) Optional.ofNullable(gyo.c(bqqVar)).map(new Function() { // from class: gxo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        if (r1 != 0) {
                            gvs gvsVar = (gvs) obj;
                            lph lphVar = gxr.a;
                            ilw ilwVar = new ilw();
                            ilwVar.g(gvsVar.c.c);
                            ilwVar.h(gvsVar.a.c);
                            return ilwVar.f();
                        }
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                lgq lgqVar5 = gynVar6.b;
                if (!lgqVar5.isEmpty() ? lgqVar3.size() > lgqVar5.size() : !lgqVar3.isEmpty()) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z20) {
                    str = "annotate";
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processZeroStateTurns", 442, "MessageAggregatorSupervisor.java")).s("Zero State New Message Received");
                } else {
                    str = "annotate";
                }
                bqqVar.e(gyo.d, new gyo(new gyn(lgq.j(lgqVar3), gynVar6.c)));
                z5 = z;
                z6 = z2;
                bqqVar.d(gvt.d, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(((bqx) bqjVar).b), false, false, str6), lgqVar3, z20, false));
            }
            if (!lgqVar4.isEmpty()) {
                boolean z21 = this.d;
                gyn gynVar7 = (gyn) Optional.ofNullable(gyo.b(bqqVar)).map(new Function() { // from class: gxo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        if (r1 != 0) {
                            gvs gvsVar = (gvs) obj;
                            lph lphVar = gxr.a;
                            ilw ilwVar = new ilw();
                            ilwVar.g(gvsVar.c.c);
                            ilwVar.h(gvsVar.a.c);
                            return ilwVar.f();
                        }
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                gyn gynVar8 = (gyn) Optional.ofNullable((gyo) bqqVar.c(bqqVar.a(), gyo.b)).map(new Function() { // from class: gxo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        if (r1 != 0) {
                            gvs gvsVar = (gvs) obj;
                            lph lphVar = gxr.a;
                            ilw ilwVar = new ilw();
                            ilwVar.g(gvsVar.c.c);
                            ilwVar.h(gvsVar.a.c);
                            return ilwVar.f();
                        }
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                gyn gynVar9 = (gyn) Optional.ofNullable(gyo.a(bqqVar)).map(new Function() { // from class: gxo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        if (r1 != 0) {
                            gvs gvsVar = (gvs) obj;
                            lph lphVar = gxr.a;
                            ilw ilwVar = new ilw();
                            ilwVar.g(gvsVar.c.c);
                            ilwVar.h(gvsVar.a.c);
                            return ilwVar.f();
                        }
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                gyn gynVar10 = (gyn) Optional.ofNullable((gyo) bqqVar.c(bqqVar.a(), gyo.e)).map(new Function() { // from class: gxo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        if (r1 != 0) {
                            gvs gvsVar = (gvs) obj;
                            lph lphVar = gxr.a;
                            ilw ilwVar = new ilw();
                            ilwVar.g(gvsVar.c.c);
                            ilwVar.h(gvsVar.a.c);
                            return ilwVar.f();
                        }
                        return ((gyo) obj).f;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        if (r1 != 0) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(gyn.a);
                if (mfpVar.w && z21) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((mfpVar.b & 524288) != 0) {
                    str3 = str6;
                    if (lgqVar4.size() > 1) {
                        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 195, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Using Alignment algorithm for message turns");
                        int size = lgqVar4.size();
                        z8 = z5;
                        int i2 = Integer.MIN_VALUE;
                        int i3 = 0;
                        int i4 = Integer.MAX_VALUE;
                        while (i3 < size) {
                            int i5 = size;
                            gvs gvsVar = (gvs) lgqVar4.get(i3);
                            gyn gynVar11 = gynVar8;
                            int i6 = gvsVar.g;
                            gyn gynVar12 = gynVar10;
                            if (i6 != Integer.MIN_VALUE) {
                                i4 = Math.min(i6, i4);
                            }
                            int i7 = gvsVar.h;
                            if (i7 != Integer.MAX_VALUE) {
                                i2 = Math.max(i2, i7);
                            }
                            i3++;
                            gynVar8 = gynVar11;
                            size = i5;
                            gynVar10 = gynVar12;
                        }
                        gynVar = gynVar10;
                        gynVar2 = gynVar8;
                        lph lphVar = a;
                        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 212, "MessageAggregatorSupervisor.java")).x("[MessageAggregatorSupervisor] MinLeft = %d, maxRight = %d", i4, i2);
                        if ((mfpVar.b & 1048576) != 0 && mfpVar.v) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 && z17) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 218, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Switching to RTL Mode");
                        }
                        ArrayList arrayList = new ArrayList();
                        int size2 = lgqVar4.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            gvs gvsVar2 = (gvs) lgqVar4.get(i8);
                            int i9 = size2;
                            boolean z22 = gvsVar2.e;
                            lph lphVar2 = a;
                            gyn gynVar13 = gynVar9;
                            lgq lgqVar6 = lgqVar4;
                            ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 224, "MessageAggregatorSupervisor.java")).v("[MessageAggregatorSupervisor][Reported: %s]", Boolean.valueOf(gvsVar2.e));
                            int i10 = gvsVar2.g;
                            if (i10 == i4 && gvsVar2.h != i2) {
                                z19 = false;
                            } else if (gvsVar2.h == i2 && i10 != i4) {
                                z19 = true;
                            } else {
                                z19 = z22;
                            }
                            if (z18) {
                                boolean z23 = !z19;
                                arrayList.add(gvsVar2.a(z23));
                                ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 236, "MessageAggregatorSupervisor.java")).v("[MessageAggregatorSupervisor][Updated: ] %s", Boolean.valueOf(z23));
                            } else {
                                arrayList.add(gvsVar2.a(z19));
                                ((lpe) lphVar2.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 239, "MessageAggregatorSupervisor.java")).v("[MessageAggregatorSupervisor][Updated: ] %s", Boolean.valueOf(z19));
                            }
                            i8++;
                            size2 = i9;
                            gynVar9 = gynVar13;
                            lgqVar4 = lgqVar6;
                        }
                        gynVar3 = gynVar9;
                        str2 = "processAllMessageTurns";
                        e = gyl.e(lgq.j(arrayList), gynVar7.b, bqqVar, z6, z3, z7);
                        if (e == null && !e.isEmpty()) {
                            gyn gynVar14 = new gyn(e, bqqVar.a().k());
                            if (gynVar14.a(gynVar7)) {
                                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 270, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Identical MessageState captured.");
                            } else {
                                gyn gynVar15 = gynVar3;
                                List list = (List) Collection.EL.stream(gynVar15.b).collect(Collectors.toCollection(new Supplier() { // from class: gxp
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new ArrayList();
                                    }
                                }));
                                if (!list.isEmpty()) {
                                    final gvs gvsVar3 = (gvs) hgz.v(e);
                                    final gvs gvsVar4 = (gvs) hgz.v(list);
                                    final boolean z24 = z6;
                                    if (Collection.EL.stream(list).anyMatch(new Predicate() { // from class: gxi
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
                                                lph lphVar3 = gxr.a;
                                                return ((gvs) obj).f(gvsVar3, z24);
                                            }
                                            lph lphVar4 = gxr.a;
                                            return ((gvs) obj).f(gvsVar3, z24);
                                        }
                                    })) {
                                        int min = Math.min(e.size() - 1, list.size());
                                        if (min > 0) {
                                            if (gwx.c(list.subList(list.size() - min, list.size()), e.subList((e.size() - 1) - min, e.size() - 1), z24)) {
                                                z10 = true;
                                                if (z10 && !gvsVar3.f(gvsVar4, z24)) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                            }
                                        }
                                        z10 = false;
                                        if (z10) {
                                        }
                                        z9 = false;
                                    } else if (Collection.EL.stream(e).noneMatch(new Predicate() { // from class: gxi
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
                                                lph lphVar3 = gxr.a;
                                                return ((gvs) obj).f(gvsVar4, z24);
                                            }
                                            lph lphVar4 = gxr.a;
                                            return ((gvs) obj).f(gvsVar4, z24);
                                        }
                                    })) {
                                        z9 = true;
                                        z10 = false;
                                    }
                                    gyq gyqVar = new gyq(z10, z9);
                                    z11 = gyqVar.a;
                                    z12 = gyqVar.b;
                                    lph lphVar3 = a;
                                    ((lpe) lphVar3.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 284, "MessageAggregatorSupervisor.java")).J("[MessageAggregatorSupervisor] isScroll %s, hasNewMessage %s", z12, z11);
                                    Collection.EL.forEach(e, new Consumer() { // from class: gxq
                                        @Override // java.util.function.Consumer
                                        public final void accept(Object obj) {
                                            ((lpe) gxr.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 286, "MessageAggregatorSupervisor.java")).v("%s", ((gvs) obj).j());
                                        }

                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    if (z11) {
                                        list.clear();
                                        list.addAll(e);
                                    }
                                    ArrayList arrayList2 = (ArrayList) Collection.EL.stream(gynVar14.b).filter(new Predicate() { // from class: gyf
                                        public final /* synthetic */ Predicate and(Predicate predicate) {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$and(this, predicate);
                                            }
                                            return Predicate$CC.$default$and(this, predicate);
                                        }

                                        public final /* synthetic */ Predicate negate() {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$negate(this);
                                            }
                                            return Predicate$CC.$default$negate(this);
                                        }

                                        public final /* synthetic */ Predicate or(Predicate predicate) {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$or(this, predicate);
                                            }
                                            return Predicate$CC.$default$or(this, predicate);
                                        }

                                        @Override // java.util.function.Predicate
                                        public final boolean test(Object obj) {
                                            if (r1 != 0) {
                                                if (gyl.a((gvs) obj) >= 0.3d) {
                                                    return true;
                                                }
                                                return false;
                                            } else if (gyl.a((gvs) obj) < 0.3d) {
                                                return true;
                                            } else {
                                                return false;
                                            }
                                        }
                                    }).sorted(new gyc(4)).collect(Collectors.toCollection(new Supplier() { // from class: gyg
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return new ArrayList();
                                        }
                                    }));
                                    ArrayList arrayList3 = (ArrayList) Collection.EL.stream(gynVar14.b).filter(new Predicate() { // from class: gyf
                                        public final /* synthetic */ Predicate and(Predicate predicate) {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$and(this, predicate);
                                            }
                                            return Predicate$CC.$default$and(this, predicate);
                                        }

                                        public final /* synthetic */ Predicate negate() {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$negate(this);
                                            }
                                            return Predicate$CC.$default$negate(this);
                                        }

                                        public final /* synthetic */ Predicate or(Predicate predicate) {
                                            if (r1 != 0) {
                                                return Predicate$CC.$default$or(this, predicate);
                                            }
                                            return Predicate$CC.$default$or(this, predicate);
                                        }

                                        @Override // java.util.function.Predicate
                                        public final boolean test(Object obj) {
                                            if (r1 != 0) {
                                                if (gyl.a((gvs) obj) >= 0.3d) {
                                                    return true;
                                                }
                                                return false;
                                            } else if (gyl.a((gvs) obj) < 0.3d) {
                                                return true;
                                            } else {
                                                return false;
                                            }
                                        }
                                    }).sorted(new gyc(1)).collect(Collectors.toCollection(new Supplier() { // from class: gyg
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return new ArrayList();
                                        }
                                    }));
                                    gyn gynVar16 = gynVar;
                                    lgq d = gyl.d(arrayList2, arrayList3, gynVar16.b);
                                    if (!z12) {
                                        gyn gynVar17 = gynVar2;
                                        lgq d2 = gyl.d(arrayList2, arrayList3, gynVar17.b);
                                        gyn gynVar18 = new gyn(d2, bqqVar.a().k());
                                        if (!gynVar18.a(gynVar17)) {
                                            dyt dytVar2 = gyo.b;
                                            gyo gyoVar = new gyo(gynVar18);
                                            bqqVar2 = bqqVar;
                                            bqqVar2.e(dytVar2, gyoVar);
                                            lgqVar2 = e;
                                            gynVar4 = gynVar15;
                                            gynVar5 = gynVar16;
                                            str4 = str3;
                                            z13 = z8;
                                            gvt gvtVar = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(((bqx) bqjVar).b), z13, false, str4), d2, z11, false);
                                            bqqVar2.e(gvt.b, gvtVar);
                                            bqqVar2.d(gvt.b, gvtVar);
                                            lgq j = lgq.j(list);
                                            if (z13) {
                                                List list2 = (List) Collection.EL.stream(d).map(new Function() { // from class: gxo
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                                        if (r1 != 0) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj) {
                                                        if (r1 != 0) {
                                                            gvs gvsVar5 = (gvs) obj;
                                                            lph lphVar4 = gxr.a;
                                                            ilw ilwVar = new ilw();
                                                            ilwVar.g(gvsVar5.c.c);
                                                            ilwVar.h(gvsVar5.a.c);
                                                            return ilwVar.f();
                                                        }
                                                        return ((gyo) obj).f;
                                                    }

                                                    public final /* synthetic */ Function compose(Function function) {
                                                        if (r1 != 0) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).distinct().collect(Collectors.toCollection(new Supplier() { // from class: gxp
                                                    @Override // java.util.function.Supplier
                                                    public final Object get() {
                                                        return new ArrayList();
                                                    }
                                                }));
                                                if (list2.size() <= 2 && Collection.EL.stream(list2).filter(new Predicate() { // from class: gxn
                                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                                        int i22 = r1;
                                                        if (i22 != 0) {
                                                            if (i22 != 1) {
                                                                return Predicate$CC.$default$and(this, predicate);
                                                            }
                                                            return Predicate$CC.$default$and(this, predicate);
                                                        }
                                                        return Predicate$CC.$default$and(this, predicate);
                                                    }

                                                    public final /* synthetic */ Predicate negate() {
                                                        int i22 = r1;
                                                        if (i22 != 0) {
                                                            if (i22 != 1) {
                                                                return Predicate$CC.$default$negate(this);
                                                            }
                                                            return Predicate$CC.$default$negate(this);
                                                        }
                                                        return Predicate$CC.$default$negate(this);
                                                    }

                                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                                        int i22 = r1;
                                                        if (i22 != 0) {
                                                            if (i22 != 1) {
                                                                return Predicate$CC.$default$or(this, predicate);
                                                            }
                                                            return Predicate$CC.$default$or(this, predicate);
                                                        }
                                                        return Predicate$CC.$default$or(this, predicate);
                                                    }

                                                    @Override // java.util.function.Predicate
                                                    public final boolean test(Object obj) {
                                                        int i22 = r1;
                                                        boolean z212 = false;
                                                        if (i22 != 0) {
                                                            if (i22 != 1) {
                                                                lph lphVar4 = gxr.a;
                                                                int i32 = ((gvs) obj).i;
                                                                if (i32 == 1) {
                                                                    z212 = true;
                                                                }
                                                                if (i32 != 0) {
                                                                    return z212;
                                                                }
                                                                throw null;
                                                            }
                                                            gwz gwzVar = (gwz) obj;
                                                            lph lphVar22 = gxr.a;
                                                            return gwzVar.a.equals(gwzVar.b);
                                                        }
                                                        lph lphVar32 = gxr.a;
                                                        int i42 = ((gvs) obj).i;
                                                        if (i42 == 2) {
                                                            z212 = true;
                                                        }
                                                        if (i42 != 0) {
                                                            return z212;
                                                        }
                                                        throw null;
                                                    }
                                                }).count() == 1) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                gxb gxbVar = new gxb();
                                                gxbVar.b(z15);
                                                if (z15 && list2.size() == 1) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                gxbVar.c(z16);
                                                gxc a2 = gxbVar.a();
                                                boolean z25 = a2.a;
                                                z14 = !z25;
                                                if (!z25) {
                                                    ((lpe) lphVar3.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 348, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor]  In a Group Conversation");
                                                }
                                                if (a2.b) {
                                                    z13 = false;
                                                }
                                            } else {
                                                z14 = false;
                                            }
                                            bqqVar2.e(gyo.a, new gyo(gynVar14));
                                            bqqVar2.e(gyo.c, new gyo(new gyn(lgq.j(j), gynVar4.c)));
                                            bqx bqxVar = (bqx) bqjVar;
                                            bqqVar2.d(gvt.a, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar.b), z13, z14, str4), lgqVar2, z11, z12));
                                            bqqVar2.e(gyo.e, new gyo(new gyn(d, gynVar5.c)));
                                            gvt gvtVar2 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar.b), z13, z14, str4), d, z11, z12);
                                            bqqVar2.e(gvt.e, gvtVar2);
                                            bqqVar2.d(gvt.e, gvtVar2);
                                            gvt gvtVar3 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar.b), z13, z14, str4), j, z11, z12);
                                            bqqVar2.e(gvt.c, gvtVar3);
                                            bqqVar2.d(gvt.c, gvtVar3);
                                            ((lpe) lphVar3.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str, 131, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Successfully processed MessageTurns");
                                        }
                                    }
                                    bqqVar2 = bqqVar;
                                    lgqVar2 = e;
                                    gynVar4 = gynVar15;
                                    gynVar5 = gynVar16;
                                    str4 = str3;
                                    z13 = z8;
                                    lgq j2 = lgq.j(list);
                                    if (z13) {
                                    }
                                    bqqVar2.e(gyo.a, new gyo(gynVar14));
                                    bqqVar2.e(gyo.c, new gyo(new gyn(lgq.j(j2), gynVar4.c)));
                                    bqx bqxVar2 = (bqx) bqjVar;
                                    bqqVar2.d(gvt.a, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar2.b), z13, z14, str4), lgqVar2, z11, z12));
                                    bqqVar2.e(gyo.e, new gyo(new gyn(d, gynVar5.c)));
                                    gvt gvtVar22 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar2.b), z13, z14, str4), d, z11, z12);
                                    bqqVar2.e(gvt.e, gvtVar22);
                                    bqqVar2.d(gvt.e, gvtVar22);
                                    gvt gvtVar32 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar2.b), z13, z14, str4), j2, z11, z12);
                                    bqqVar2.e(gvt.c, gvtVar32);
                                    bqqVar2.d(gvt.c, gvtVar32);
                                    ((lpe) lphVar3.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str, 131, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Successfully processed MessageTurns");
                                }
                                z9 = false;
                                z10 = true;
                                gyq gyqVar2 = new gyq(z10, z9);
                                z11 = gyqVar2.a;
                                z12 = gyqVar2.b;
                                lph lphVar32 = a;
                                ((lpe) lphVar32.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 284, "MessageAggregatorSupervisor.java")).J("[MessageAggregatorSupervisor] isScroll %s, hasNewMessage %s", z12, z11);
                                Collection.EL.forEach(e, new Consumer() { // from class: gxq
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        ((lpe) gxr.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", "processAllMessageTurns", 286, "MessageAggregatorSupervisor.java")).v("%s", ((gvs) obj).j());
                                    }

                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                if (z11) {
                                }
                                ArrayList arrayList22 = (ArrayList) Collection.EL.stream(gynVar14.b).filter(new Predicate() { // from class: gyf
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$and(this, predicate);
                                        }
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    public final /* synthetic */ Predicate negate() {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$negate(this);
                                        }
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$or(this, predicate);
                                        }
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        if (r1 != 0) {
                                            if (gyl.a((gvs) obj) >= 0.3d) {
                                                return true;
                                            }
                                            return false;
                                        } else if (gyl.a((gvs) obj) < 0.3d) {
                                            return true;
                                        } else {
                                            return false;
                                        }
                                    }
                                }).sorted(new gyc(4)).collect(Collectors.toCollection(new Supplier() { // from class: gyg
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new ArrayList();
                                    }
                                }));
                                ArrayList arrayList32 = (ArrayList) Collection.EL.stream(gynVar14.b).filter(new Predicate() { // from class: gyf
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$and(this, predicate);
                                        }
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    public final /* synthetic */ Predicate negate() {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$negate(this);
                                        }
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        if (r1 != 0) {
                                            return Predicate$CC.$default$or(this, predicate);
                                        }
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        if (r1 != 0) {
                                            if (gyl.a((gvs) obj) >= 0.3d) {
                                                return true;
                                            }
                                            return false;
                                        } else if (gyl.a((gvs) obj) < 0.3d) {
                                            return true;
                                        } else {
                                            return false;
                                        }
                                    }
                                }).sorted(new gyc(1)).collect(Collectors.toCollection(new Supplier() { // from class: gyg
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new ArrayList();
                                    }
                                }));
                                gyn gynVar162 = gynVar;
                                lgq d3 = gyl.d(arrayList22, arrayList32, gynVar162.b);
                                if (!z12) {
                                }
                                bqqVar2 = bqqVar;
                                lgqVar2 = e;
                                gynVar4 = gynVar15;
                                gynVar5 = gynVar162;
                                str4 = str3;
                                z13 = z8;
                                lgq j22 = lgq.j(list);
                                if (z13) {
                                }
                                bqqVar2.e(gyo.a, new gyo(gynVar14));
                                bqqVar2.e(gyo.c, new gyo(new gyn(lgq.j(j22), gynVar4.c)));
                                bqx bqxVar22 = (bqx) bqjVar;
                                bqqVar2.d(gvt.a, new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar22.b), z13, z14, str4), lgqVar2, z11, z12));
                                bqqVar2.e(gyo.e, new gyo(new gyn(d3, gynVar5.c)));
                                gvt gvtVar222 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar22.b), z13, z14, str4), d3, z11, z12);
                                bqqVar2.e(gvt.e, gvtVar222);
                                bqqVar2.d(gvt.e, gvtVar222);
                                gvt gvtVar322 = new gvt(gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar22.b), z13, z14, str4), j22, z11, z12);
                                bqqVar2.e(gvt.c, gvtVar322);
                                bqqVar2.d(gvt.c, gvtVar322);
                                ((lpe) lphVar32.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str, 131, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] Successfully processed MessageTurns");
                            }
                        } else {
                            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 261, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] MessageTurns should never be empty.");
                        }
                    } else {
                        lgqVar = lgqVar4;
                        str2 = "processAllMessageTurns";
                        gynVar = gynVar10;
                    }
                } else {
                    lgqVar = lgqVar4;
                    str2 = "processAllMessageTurns";
                    gynVar = gynVar10;
                    str3 = str6;
                }
                z8 = z5;
                gynVar2 = gynVar8;
                gynVar3 = gynVar9;
                e = gyl.e(lgqVar, gynVar7.b, bqqVar, z6, z3, z7);
                if (e == null) {
                }
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageAggregatorSupervisor", str2, 261, "MessageAggregatorSupervisor.java")).s("[MessageAggregatorSupervisor] MessageTurns should never be empty.");
            }
        }
        Trace.endSection();
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
