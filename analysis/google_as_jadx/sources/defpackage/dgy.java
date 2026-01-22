package defpackage;

import android.speech.tts.Voice;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dgy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dgy implements Predicate {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dgy(Object obj, int i) {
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

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.lang.Object] */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                lph lphVar = dhe.a;
                return ((Voice) obj).getLocale().equals(clu.f((Locale) this.a));
            }
            lph lphVar2 = dhe.a;
            return ((Voice) this.a).getName().startsWith((String) obj);
        }
        Voice voice = (Voice) obj;
        lph lphVar3 = dhe.a;
        if (!voice.isNetworkConnectionRequired() && !Collection.EL.stream(this.a).anyMatch(new dgy(voice, 1))) {
            return true;
        }
        return false;
    }
}
