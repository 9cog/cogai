package defpackage;

import android.content.ComponentName;
import android.os.Trace;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: bxv  reason: default package */
/* loaded from: classes.dex */
public final class bxv {
    public bxu a;
    private final boe b;
    private final int c;
    private final lhz d;
    private bqi e;

    public bxv(boe boeVar, int i, lhz lhzVar) {
        ogo.e(boeVar, "autofillServiceProxy");
        ogo.e(lhzVar, "targetPackages");
        this.b = boeVar;
        this.c = i;
        this.d = lhzVar;
    }

    public final synchronized void a() {
        this.a = null;
        this.e = null;
    }

    public final synchronized void b(bqi bqiVar) {
        bxu bxuVar;
        bxu bxuVar2 = this.a;
        if (bxuVar2 != null) {
            bxuVar = bxuVar2.a(bqiVar);
        } else {
            bxuVar = null;
        }
        this.a = bxuVar;
        this.e = bqiVar;
    }

    public final synchronized void c(fww fwwVar) {
        Optional empty;
        String str;
        ogo.e(fwwVar, "conversation");
        Trace.endAsyncSection("autofill onConversationTurn", (int) fwwVar.i.toEpochMilli());
        if (fwwVar.h == fvv.g) {
            a();
            return;
        }
        int i = this.c;
        Iterator it = fwwVar.g.iterator();
        while (true) {
            if (it.hasNext()) {
                fvj fvjVar = (fvj) it.next();
                if (fvjVar instanceof fvg) {
                    lgq lgqVar = (lgq) Collection.EL.stream(fwwVar.c).filter(new Predicate() { // from class: bxs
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
                            fxj fxjVar = (fxj) obj;
                            if (fxjVar.c != null && fxjVar.b != null) {
                                return true;
                            }
                            return false;
                        }
                    }).map(new bxr(3)).collect(Collectors.collectingAndThen(Collectors.toCollection(new Supplier() { // from class: bxt
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    }), new bxr(4)));
                    if (i < lgqVar.size() && i > 0) {
                        lgqVar = lgqVar.subList(lgqVar.size() - i, lgqVar.size());
                    }
                    dgg dggVar = new dgg(null, null, null);
                    dggVar.k(((fvg) fvjVar).b);
                    dggVar.j(fwwVar.i);
                    dggVar.m(lgqVar);
                    dggVar.n((String) Collection.EL.stream(lgqVar).map(new bxr(0)).collect(Collectors.joining("\n")));
                    List list = fwwVar.c;
                    if (list != null && !list.isEmpty()) {
                        str = ((fxj) fwwVar.c.get(0)).a;
                        dggVar.l(str);
                        empty = Optional.of(dggVar.i());
                    }
                    str = "";
                    dggVar.l(str);
                    empty = Optional.of(dggVar.i());
                }
            } else {
                empty = Optional.empty();
                break;
            }
        }
        ogo.d(empty, "fromConversationFragment(...)");
        bxu bxuVar = (bxu) ogy.e(empty);
        if (bxuVar != null && this.d.contains(bxuVar.b.getPackageName())) {
            bxu bxuVar2 = this.a;
            if (bxuVar2 != null) {
                if (bxuVar2.c.isPresent() && bxuVar.b(bxuVar2).booleanValue()) {
                    bxuVar = bxuVar.a((bqi) bxuVar2.c.get());
                }
                bqi bqiVar = this.e;
                if (bqiVar != null && bxuVar.b(bxuVar2).booleanValue()) {
                    boolean T = hie.T(bxuVar.d, bxuVar2.d);
                    Boolean.valueOf(T).getClass();
                    if (!T) {
                        boe boeVar = this.b;
                        ComponentName componentName = bxuVar2.b;
                        ogo.d(componentName, "componentName(...)");
                        boeVar.b(componentName, bqiVar);
                    }
                }
            }
            this.a = bxuVar;
        }
    }
}
