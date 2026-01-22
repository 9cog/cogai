package defpackage;

import j$.time.Duration;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cvx  reason: default package */
/* loaded from: classes.dex */
public final class cvx {
    public static final lph a = flc.a;
    public static final Duration b = Duration.ofSeconds(1);
    public final AtomicReference i;
    public Duration h = Duration.ZERO;
    public final Object j = new Object();
    public long k = 0;
    public long l = 0;
    public mzz c = mzz.a;
    public cdo d = cdo.d();
    public final List e = new ArrayList();
    public final Map f = new HashMap();
    public final List g = new ArrayList();

    public cvx(cvw cvwVar) {
        this.i = new AtomicReference(cvwVar);
    }

    public static boolean c(ced cedVar) {
        return d(cedVar, ((Integer) cedVar.k.orElse(1)).intValue());
    }

    public static boolean d(ced cedVar, int i) {
        if (((Integer) cedVar.f.orElse(1)).intValue() <= i) {
            return true;
        }
        if (!((Boolean) cedVar.i.orElse(false)).booleanValue() && cedVar.b >= 0.9f) {
            return true;
        }
        return false;
    }

    public static final void h(List list, final Duration duration) {
        Collection.EL.removeIf(list, new Predicate() { // from class: cvt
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
                ced cedVar = (ced) obj;
                Optional optional = cedVar.c;
                lph lphVar = cvx.a;
                if (((Duration) optional.get()).compareTo(Duration.this) <= 0) {
                    ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "removeExpiredSoundRecognitionSuggestions", 652, "TimelineFuser.java")).v("removeExpiredSoundRecognitionSuggestions(): exipred suggestion %s removed", cedVar.a);
                    return true;
                }
                return false;
            }
        });
    }

    public final float a() {
        return ((cvw) this.i.get()).d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(List list, ced cedVar, int i, Set set) {
        boolean z;
        String str;
        boolean z2 = false;
        if (!list.isEmpty()) {
            chz chzVar = cedVar.a;
            cht chtVar = (cht) hgz.v(list);
            if (chtVar.a.equals(chzVar) && chtVar.b == i) {
                z = true;
                chz chzVar2 = cedVar.a;
                if (!z || ((Integer) cedVar.k.orElse(1)).intValue() > 1) {
                    z2 = true;
                }
                cht chtVar2 = new cht(chzVar2, i, z2);
                if (!z) {
                    list.set(list.size() - 1, chtVar2);
                } else if (set.contains(cedVar.a)) {
                    ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "updateVocalBurstPositions", 583, "TimelineFuser.java")).K("[EC-DEBUG]: calculateOverlappingVocalBurstPositions(): skip displayed vb: [%d-%d] %s", Long.valueOf(((Duration) cedVar.c.get()).toMillis()), Long.valueOf(((Duration) cedVar.d.get()).toMillis()), cedVar.a);
                    return;
                } else {
                    list.add(chtVar2);
                    set.add(cedVar.a);
                }
                lpe lpeVar = (lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "updateVocalBurstPositions", 594, "TimelineFuser.java");
                if (true == z) {
                    str = "add";
                } else {
                    str = "merge";
                }
                lpeVar.M("[EC-DEBUG]: calculateOverlappingVocalBurstPositions(): %s vb in position %d : [%d-%d] %s", str, Integer.valueOf(i), Long.valueOf(((Duration) cedVar.c.get()).toMillis()), Long.valueOf(((Duration) cedVar.d.get()).toMillis()), cedVar.a);
                if (this.h.compareTo((Duration) cedVar.c.get()) >= 0) {
                    this.h = (Duration) cedVar.c.get();
                    return;
                }
                return;
            }
        }
        z = false;
        chz chzVar22 = cedVar.a;
        if (!z) {
        }
        z2 = true;
        cht chtVar22 = new cht(chzVar22, i, z2);
        if (!z) {
        }
        lpe lpeVar2 = (lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "updateVocalBurstPositions", 594, "TimelineFuser.java");
        if (true == z) {
        }
        lpeVar2.M("[EC-DEBUG]: calculateOverlappingVocalBurstPositions(): %s vb in position %d : [%d-%d] %s", str, Integer.valueOf(i), Long.valueOf(((Duration) cedVar.c.get()).toMillis()), Long.valueOf(((Duration) cedVar.d.get()).toMillis()), cedVar.a);
        if (this.h.compareTo((Duration) cedVar.c.get()) >= 0) {
        }
    }

    public final boolean e() {
        return ((cvw) this.i.get()).b;
    }

    public final boolean f() {
        return ((cvw) this.i.get()).c;
    }

    public final boolean g() {
        return ((cvw) this.i.get()).a;
    }
}
