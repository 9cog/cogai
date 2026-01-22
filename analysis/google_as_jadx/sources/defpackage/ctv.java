package defpackage;

import android.util.Pair;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: ctv  reason: default package */
/* loaded from: classes.dex */
final class ctv implements maa {
    final /* synthetic */ boolean a;
    final /* synthetic */ cre b;
    final /* synthetic */ boolean c;
    final /* synthetic */ boolean d;
    final /* synthetic */ ctx e;

    public ctv(ctx ctxVar, boolean z, cre creVar, boolean z2, boolean z3) {
        this.a = z;
        this.b = creVar;
        this.c = z2;
        this.d = z3;
        this.e = ctxVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) ctx.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl$1", "onFailure", (char) 152, "CaptionsDownloadTriggerImpl.java")).s("maybeDownloadModelAndUpdateComponents(): download failed, could not resolve mandatory languages.");
        this.e.d(3, this.a, this.b, this.c);
        ctx ctxVar = this.e;
        ctxVar.c(th, ctxVar.b.b());
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        man e;
        Pair pair = (Pair) obj;
        final Set set = (Set) pair.first;
        final Set set2 = (Set) pair.second;
        lph lphVar = ctx.a;
        Set set3 = (Set) Collection.EL.stream(set).filter(new Predicate() { // from class: ctt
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
                lph lphVar2 = ctx.a;
                if (!set2.contains((Locale) obj2)) {
                    return true;
                }
                return false;
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: ctu
            @Override // java.util.function.Supplier
            public final Object get() {
                return new HashSet();
            }
        }));
        boolean isEmpty = set3.isEmpty();
        if (isEmpty) {
            this.e.d(1, this.a, this.b, this.c);
        } else {
            ((lpe) ((lpe) ctx.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl$1", "onSuccess", 125, "CaptionsDownloadTriggerImpl.java")).v("maybeDownloadModelAndUpdateComponents(): model set %s is available to download.", set3);
            ctx ctxVar = this.e;
            ctxVar.g.ifPresent(new cts(set3, 2));
        }
        final ctx ctxVar2 = this.e;
        cre creVar = this.b;
        boolean z = this.d;
        boolean z2 = this.a;
        boolean z3 = this.c;
        if (!isEmpty) {
            ctxVar2.b.l();
        }
        if (z) {
            e = lys.h(maf.q(ctxVar2.e.g()), new lzc() { // from class: ctp
                @Override // defpackage.lzc
                public final man a(Object obj2) {
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(set);
                    hashSet.addAll((Set) obj2);
                    return ctx.this.e.i(hashSet);
                }
            }, ctxVar2.d);
        } else {
            e = ctxVar2.e.e(set, creVar);
        }
        if (!isEmpty) {
            mgb.Q(e, new ctw(ctxVar2, creVar, z2, z3, set), ctxVar2.d);
        }
    }
}
