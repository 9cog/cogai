package defpackage;

import android.os.UserManager;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.util.Collection;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ehn  reason: default package */
/* loaded from: classes.dex */
public final class ehn implements ehd {
    public static final lph a = fmc.a;
    static final ZoneId b = lxv.a;
    public final Map c;
    public final Map d;
    public final ehf e;
    private final Executor f;
    private final hdy g;
    private final UserManager h;
    private LocalDate i;

    public ehn(ehf ehfVar, hdy hdyVar, Executor executor, UserManager userManager) {
        LocalDate c;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.c = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.d = concurrentHashMap2;
        this.e = ehfVar;
        this.g = hdyVar;
        this.f = executor;
        this.h = userManager;
        synchronized (this) {
            c = Instant.now().atZone(b).c();
            this.i = c;
        }
        concurrentHashMap.put(c, hie.u());
        concurrentHashMap2.put(this.i, hie.u());
    }

    private final synchronized void d(final LocalDate localDate) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.c.keySet());
        hashSet.addAll(this.d.keySet());
        Collection.EL.removeIf(hashSet, new Predicate() { // from class: ehk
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
                lph lphVar = ehn.a;
                return ((LocalDate) obj).isBefore(LocalDate.this);
            }
        });
        Collection.EL.stream(hashSet).forEach(new Consumer() { // from class: ehl
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ehn ehnVar = ehn.this;
                LocalDate localDate2 = (LocalDate) obj;
                ehnVar.c.remove(localDate2);
                ehnVar.d.remove(localDate2);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    private final boolean e() {
        if (((egu) this.g.f()).b && this.h.isSystemUser()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ehd
    public final void a(final ehc ehcVar, final boolean z) {
        if (!e()) {
            return;
        }
        this.f.execute(new Runnable() { // from class: ehm
            @Override // java.lang.Runnable
            public final void run() {
                ehn ehnVar = ehn.this;
                LocalDate c = ehnVar.c();
                if (z) {
                    ehc ehcVar2 = ehcVar;
                    if (ehnVar.d.get(c) == null || ((Set) ehnVar.d.get(c)).add(ehcVar2)) {
                        ehnVar.e.b(ehcVar2, c);
                        ((lpe) ((lpe) ehn.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/impl/ActiveUsersLoggerImpl", "logFeatureEnablementValue", 98, "ActiveUsersLoggerImpl.java")).v("Successfully logged feature enablement for %s.", ehcVar2);
                    }
                }
            }
        });
    }

    @Override // defpackage.ehd
    public final void b(final ehc ehcVar) {
        if (!e()) {
            return;
        }
        this.f.execute(new Runnable() { // from class: ehj
            @Override // java.lang.Runnable
            public final void run() {
                ehn ehnVar = ehn.this;
                Map map = ehnVar.c;
                LocalDate c = ehnVar.c();
                Object obj = map.get(c);
                ehc ehcVar2 = ehcVar;
                if (obj != null && !((Set) ehnVar.c.get(c)).add(ehcVar2)) {
                    return;
                }
                ehnVar.e.c(ehcVar2, c);
                ((lpe) ((lpe) ehn.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/impl/ActiveUsersLoggerImpl", "logFeatureUsed", 80, "ActiveUsersLoggerImpl.java")).v("Successfully logged feature usage for %s.", ehcVar2);
            }
        });
    }

    public final synchronized LocalDate c() {
        LocalDate c;
        c = Instant.now().atZone(b).c();
        if (c.isAfter(this.i)) {
            d(this.i);
            this.i = c;
            this.c.put(c, hie.u());
            this.d.put(c, hie.u());
        }
        return c;
    }
}
