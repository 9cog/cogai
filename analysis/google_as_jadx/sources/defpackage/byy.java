package defpackage;

import android.content.ClipData;
import android.text.TextUtils;
import android.util.Pair;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: byy  reason: default package */
/* loaded from: classes.dex */
public final class byy {
    public static final lph a = flb.a;
    private final Map b = new HashMap();
    private Optional c = Optional.of(Pair.create(0L, ""));
    private byt d;
    private ebz e;
    private pac f;

    public final synchronized bys a(boq boqVar, String str) {
        return (bys) this.b.get(Pair.create(boqVar, str));
    }

    public final synchronized bys b(boq boqVar, String str) {
        return (bys) Map.EL.computeIfAbsent(this.b, Pair.create(boqVar, str), new Function() { // from class: byu
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Pair pair = (Pair) obj;
                lph lphVar = byy.a;
                return new bys((boq) pair.first, (String) pair.second);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    public final synchronized bys c(boq boqVar, String str) {
        return (bys) this.b.remove(Pair.create(boqVar, str));
    }

    public final synchronized byt d() {
        if (this.d == null) {
            this.d = new byx(this);
        }
        return this.d;
    }

    public final synchronized ebz e() {
        if (this.e == null) {
            this.e = new ebz() { // from class: byw
                @Override // defpackage.ebz
                public final void a(ClipData clipData) {
                    if (clipData.getItemCount() > 0) {
                        CharSequence text = clipData.getItemAt(0).getText();
                        if (!TextUtils.isEmpty(text)) {
                            byy.this.h(clipData.getDescription().getTimestamp(), text.toString());
                        }
                    }
                }
            };
        }
        return this.e;
    }

    public final synchronized lgq f(boq boqVar) {
        if (this.b.isEmpty()) {
            int i = lgq.d;
            return lmc.a;
        }
        int i2 = lgq.d;
        lgl lglVar = new lgl();
        Iterator it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (boqVar.equals(((Pair) entry.getKey()).first)) {
                lglVar.h((bys) entry.getValue());
                it.remove();
            }
        }
        lgq f = lglVar.f();
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "removeInputSessions", 210, "InputSessionManager.java")).K("On activity pause for %s completing %d sessions with %d remaining.", boqVar, Integer.valueOf(((lmc) f).c), Integer.valueOf(this.b.size()));
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized String g(long j) {
        if (this.c.isPresent()) {
            if (j - ((Long) ((Pair) this.c.get()).first).longValue() <= 300000) {
                return (String) ((Pair) this.c.get()).second;
            }
            this.c = Optional.empty();
        }
        return "";
    }

    public final synchronized void h(long j, String str) {
        this.c = Optional.of(Pair.create(Long.valueOf(j), str));
    }

    public final synchronized void i(final eay eayVar) {
        if (!eayVar.a) {
            if (eayVar.b.isPresent()) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "clearData", 107, "InputSessionManager.java")).v("InputSessionManager clearByPackage %s", eayVar.b);
                Collection.EL.removeIf(this.b.entrySet(), new Predicate() { // from class: byv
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

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        if (r2 != 0) {
                            lph lphVar = byy.a;
                            return ((String) eayVar.b.get()).equals(((bys) ((Map.Entry) obj).getValue()).a.a);
                        }
                        Map.Entry entry = (Map.Entry) obj;
                        lph lphVar2 = byy.a;
                        long j = ((bys) entry.getValue()).h;
                        eay eayVar2 = eayVar;
                        if (eayVar2.b(j)) {
                            return true;
                        }
                        Iterator it = ((bys) entry.getValue()).c.iterator();
                        if (it.hasNext() && eayVar2.b(((Long) ((Pair) it.next()).first).longValue())) {
                            return true;
                        }
                        return false;
                    }
                });
                return;
            }
            Collection.EL.removeIf(this.b.entrySet(), new Predicate() { // from class: byv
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

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if (r2 != 0) {
                        lph lphVar = byy.a;
                        return ((String) eayVar.b.get()).equals(((bys) ((Map.Entry) obj).getValue()).a.a);
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    lph lphVar2 = byy.a;
                    long j = ((bys) entry.getValue()).h;
                    eay eayVar2 = eayVar;
                    if (eayVar2.b(j)) {
                        return true;
                    }
                    Iterator it = ((bys) entry.getValue()).c.iterator();
                    if (it.hasNext() && eayVar2.b(((Long) ((Pair) it.next()).first).longValue())) {
                        return true;
                    }
                    return false;
                }
            });
            return;
        }
        this.b.clear();
    }

    public final synchronized pac j() {
        return this.f;
    }

    public final synchronized void k(pac pacVar) {
        this.f = pacVar;
    }
}
