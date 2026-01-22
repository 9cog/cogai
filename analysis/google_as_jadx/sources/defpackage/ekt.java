package defpackage;

import android.app.ActivityManager;
import android.os.Process;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ekt  reason: default package */
/* loaded from: classes.dex */
public final class ekt implements eke {
    public static final lph a = fly.a;
    public final ActivityManager b;
    public final Executor c;
    private final ekm d;
    private final lhz e;
    private final mar f;

    public ekt(ActivityManager activityManager, Set set, ekm ekmVar, Executor executor, mar marVar) {
        this.b = activityManager;
        this.c = executor;
        this.f = marVar;
        this.d = ekmVar;
        this.e = lhz.G(set);
    }

    private final mbc d(man manVar) {
        mbc mbcVar = new mbc();
        mgb.Q(mgb.O(manVar, 5L, TimeUnit.SECONDS, this.f), new ekr(this, mbcVar), this.c);
        return mbcVar;
    }

    private static boolean e(final ekd ekdVar, lhz lhzVar) {
        Stream stream = Collection.EL.stream(lhzVar);
        Objects.requireNonNull(ekdVar);
        return stream.anyMatch(new Predicate() { // from class: ekn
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
                return ekd.this.i(((Integer) obj).intValue());
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009c, code lost:
        if (r9 != 0) goto L25;
     */
    @Override // defpackage.eke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man a(int i, lhz lhzVar) {
        HashSet hashSet = new HashSet();
        lnq it = this.e.iterator();
        while (it.hasNext()) {
            ekd ekdVar = (ekd) it.next();
            if (e(ekdVar, lhzVar)) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "getClearAllDataFutures", 180, "ClearDataManagerImpl.java")).v("%s opted out of clearing data via checkbox", ekdVar.getClass().getCanonicalName());
            } else if (i == 0 || ekdVar.i(i)) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "getClearAllDataFutures", 186, "ClearDataManagerImpl.java")).z("Calling clearAllData(%d) on %s", i, ekdVar.getClass().getName());
                hashSet.add(ekdVar.d(i));
            }
        }
        man E = mgb.E(hashSet);
        final ekm ekmVar = this.d;
        if (i == 0) {
            if (!lhzVar.isEmpty()) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "getClearAllDataFutures", 197, "ClearDataManagerImpl.java")).v("Data cleared but %s opted out.  Restarting app.", lhzVar);
                E.c(new Runnable() { // from class: eko
                    @Override // java.lang.Runnable
                    public final void run() {
                        int myPid = Process.myPid();
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ekt.this.b.getRunningAppProcesses();
                        if (runningAppProcesses != null) {
                            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                if (runningAppProcessInfo.pid != myPid && runningAppProcessInfo.pkgList != null && Arrays.asList(runningAppProcessInfo.pkgList).contains("com.google.android.as")) {
                                    ((lpe) ((lpe) ekt.a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "killAiAiProcesses", 116, "ClearDataManagerImpl.java")).v("killAiAiProcesses(), kill [%s]", runningAppProcessInfo.processName);
                                    Process.killProcess(runningAppProcessInfo.pid);
                                }
                            }
                        }
                        Process.killProcess(myPid);
                    }
                }, this.c);
            }
            if (ekmVar != null) {
                E = lys.h(E, new lzc() { // from class: ekp
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        eks eksVar = new eks((List) obj);
                        mgb.Q(ekmVar.d(0), eksVar, ekt.this.c);
                        return eksVar.a;
                    }
                }, this.c);
            }
        }
        return d(E);
    }

    @Override // defpackage.eke
    public final man b(int i, lhz lhzVar, final long j, final long j2) {
        if (j <= j2) {
            HashSet hashSet = new HashSet();
            lnq it = this.e.iterator();
            while (it.hasNext()) {
                ekd ekdVar = (ekd) it.next();
                if (e(ekdVar, lhzVar)) {
                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "getClearDataBetweenFutures", 233, "ClearDataManagerImpl.java")).v("%s opted out of clearing data via checkbox", ekdVar.getClass().getCanonicalName());
                } else if (i == 0 || ekdVar.i(i)) {
                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "getClearDataBetweenFutures", 239, "ClearDataManagerImpl.java")).L("Calling clearDataBetween(%d, %d, %d) on %s", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), ekdVar.getClass().getName());
                    hashSet.add(ekdVar.e(i, j, j2));
                }
            }
            man E = mgb.E(hashSet);
            final ekm ekmVar = this.d;
            if (i == 0 && ekmVar != null && lhzVar.isEmpty()) {
                E = lys.h(E, new lzc() { // from class: ekq
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        eks eksVar = new eks((List) obj);
                        mgb.Q(ekmVar.e(0, j, j2), eksVar, ekt.this.c);
                        return eksVar.a;
                    }
                }, this.c);
            }
            return d(E);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Invalid window, start time (%d) is after end time (%d)", Long.valueOf(j), Long.valueOf(j2)));
    }

    public final void c(Throwable th) {
        if (th == null) {
            ((lpe) ((lpe) fkx.a.g()).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "maybeClearDataWithFramework", 323, "ClearDataManagerImpl.java")).v("Clearing data failed%s", ", falling back to framework data clear");
        } else {
            ((lpe) ((lpe) ((lpe) fkx.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/settings/impl/ClearDataManagerImpl", "maybeClearDataWithFramework", 325, "ClearDataManagerImpl.java")).v("Clearing data failed%s", ", falling back to framework data clear");
        }
        this.b.clearApplicationUserData();
    }
}
