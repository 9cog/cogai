package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jmm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmm implements Predicate {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jmm(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Predicate$CC.$default$and(this, predicate);
            }
            return Predicate$CC.$default$and(this, predicate);
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Predicate$CC.$default$negate(this);
            }
            return Predicate$CC.$default$negate(this);
        }
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Predicate$CC.$default$or(this, predicate);
            }
            return Predicate$CC.$default$or(this, predicate);
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Collection, java.lang.Object] */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return ((lgq) this.a).contains((jkw) obj);
            }
            jkw jkwVar = (jkw) obj;
            ?? r5 = this.a;
            lph lphVar = jmn.a;
            boolean noneMatch = Collection.EL.stream(r5).noneMatch(new jmm(jkwVar, 0));
            if (noneMatch) {
                ((lpe) ((lpe) jmn.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "calculateRolledBackPacks", 288, "DefaultLanguagePackManagerImpl.java")).v("Rolling back previously requested pack that is no longer available: %s", jkwVar);
            }
            return noneMatch;
        }
        jkw jkwVar2 = (jkw) obj;
        lph lphVar2 = jmn.a;
        jkw jkwVar3 = (jkw) this.a;
        if (!jkwVar2.d(jkwVar3) || jkwVar2.h != jkwVar3.h) {
            return false;
        }
        return true;
    }
}
