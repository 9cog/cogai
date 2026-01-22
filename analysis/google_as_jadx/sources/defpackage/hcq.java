package defpackage;

import android.text.TextUtils;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: hcq  reason: default package */
/* loaded from: classes.dex */
public final class hcq {
    public static final lph a = fmi.a;
    private final nzn b;

    public hcq(nzn nznVar) {
        this.b = nznVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection, java.lang.Object] */
    public final hcp a() {
        Set<brj> set;
        int i;
        HashSet hashSet;
        lgq lgqVar;
        int i2;
        hcp hcpVar;
        int i3;
        final nzn nznVar = this.b;
        if (!((hba) nznVar.b.f()).e) {
            set = nznVar.a;
        } else {
            final lhz lhzVar = (lhz) Collection.EL.stream(nznVar.c).filter(new Predicate() { // from class: hcs
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    if (r2 != 0) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, hdy] */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if (r2 != 0) {
                        return ((hbb) obj).c(((nzn) nznVar).b);
                    }
                    return ((lhz) nznVar).contains(((brj) obj).b());
                }
            }).flatMap(new Function() { // from class: hcr
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Collection.EL.stream(((hbb) obj).b());
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(led.b);
            set = (Set) Collection.EL.stream(nznVar.a).filter(new Predicate() { // from class: hcs
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    if (r2 != 0) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    if (r2 != 0) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, hdy] */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if (r2 != 0) {
                        return ((hbb) obj).c(((nzn) lhzVar).b);
                    }
                    return ((lhz) lhzVar).contains(((brj) obj).b());
                }
            }).collect(led.b);
        }
        int i4 = lgq.d;
        lgl lglVar = new lgl();
        for (brj brjVar : set) {
            lglVar.h(brjVar.a());
        }
        hcp hcpVar2 = new hcp(lglVar.f());
        hcpVar2.b();
        lpe lpeVar = (lpe) a.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory", "createAnnotatorProcessor", 43, "AnnotatorProcessorFactory.java");
        lgy lgyVar = hcpVar2.b;
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.println("\n\n");
        printWriter.println("--------");
        printWriter.println("\n\n");
        StringBuilder sb = new StringBuilder();
        HashSet hashSet2 = new HashSet();
        lgq x = lgq.x(lgyVar.keySet());
        int i5 = ((lmc) x).c;
        int i6 = 0;
        while (i6 < i5) {
            lgq lgqVar2 = (lgq) lgyVar.getOrDefault((String) x.get(i6), lmc.a);
            int size = lgqVar2.size();
            lgy lgyVar2 = lgyVar;
            int i7 = 0;
            while (true) {
                i = i6 + 1;
                if (i7 < size) {
                    lgq lgqVar3 = lgqVar2;
                    brg brgVar = (brg) lgqVar2.get(i7);
                    if (hashSet2.contains(brgVar)) {
                        hcpVar = hcpVar2;
                        hashSet = hashSet2;
                        lgqVar = x;
                        i2 = i5;
                    } else {
                        hashSet2.add(brgVar);
                        hashSet = hashSet2;
                        lgq lgqVar4 = brgVar.b.a;
                        lgqVar = x;
                        int size2 = lgqVar4.size();
                        i2 = i5;
                        int i8 = 0;
                        while (i8 < size2) {
                            lgq lgqVar5 = lgqVar4;
                            String str = ((dyt) lgqVar4.get(i8)).b;
                            printWriter.println(str);
                            int i9 = size2;
                            String name = brgVar.a.getClass().getName();
                            int i10 = i6;
                            String simpleName = brgVar.a.getClass().getSimpleName();
                            int i11 = size;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(simpleName);
                            hcp hcpVar3 = hcpVar2;
                            sb2.append(" [ id = \"googlegreen dark\" URL = \"http://cs/?q=");
                            sb2.append(name);
                            sb2.append("\" target = \"_parent\"]");
                            printWriter.println(sb2.toString());
                            sb.append(str);
                            sb.append(" -> ");
                            sb.append(simpleName);
                            sb.append("\n");
                            lgq lgqVar6 = brgVar.c.b;
                            int i12 = 0;
                            while (true) {
                                i3 = i8 + 1;
                                if (i12 < ((lmc) lgqVar6).c) {
                                    String str2 = ((dyt) lgqVar6.get(i12)).b;
                                    printWriter.println(str2);
                                    sb.append(simpleName);
                                    sb.append(" -> ");
                                    sb.append(str2);
                                    sb.append("\n");
                                    i12++;
                                }
                            }
                            size2 = i9;
                            lgqVar4 = lgqVar5;
                            i6 = i10;
                            size = i11;
                            hcpVar2 = hcpVar3;
                            i8 = i3;
                        }
                        hcpVar = hcpVar2;
                    }
                    i7++;
                    lgqVar2 = lgqVar3;
                    hashSet2 = hashSet;
                    x = lgqVar;
                    i5 = i2;
                    i6 = i6;
                    size = size;
                    hcpVar2 = hcpVar;
                }
            }
            lgyVar = lgyVar2;
            i6 = i;
        }
        hcp hcpVar4 = hcpVar2;
        printWriter.println("");
        printWriter.println(sb.toString());
        printWriter.println("\n");
        lpeVar.v("Annotator Graph:\n%s", stringWriter.toString());
        lph lphVar = a;
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory", "createAnnotatorProcessor", 46, "AnnotatorProcessorFactory.java")).v("Allowlisted packages: %s", TextUtils.join(",", lhz.G(hcpVar4.c.b)));
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory", "createAnnotatorProcessor", 49, "AnnotatorProcessorFactory.java")).v("Annotators: Keys = %s", TextUtils.join(",", hcpVar4.b.keySet()));
        return hcpVar4;
    }
}
