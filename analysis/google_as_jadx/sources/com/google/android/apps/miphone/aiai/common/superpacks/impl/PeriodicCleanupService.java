package com.google.android.apps.miphone.aiai.common.superpacks.impl;

import android.app.job.JobParameters;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.PeriodicCleanupService;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
/* compiled from: PG */
/* loaded from: classes.dex */
public class PeriodicCleanupService extends epe {
    private static final lph c = fme.a;
    public nco a;
    public Executor b;

    @Override // android.app.job.JobService
    public final boolean onStartJob(final JobParameters jobParameters) {
        ((lpe) c.l().j("com/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService", "onStartJob", 33, "PeriodicCleanupService.java")).s("Starting a model clean-up job");
        Runnable runnable = new Runnable() { // from class: epg
            @Override // java.lang.Runnable
            public final void run() {
                man H;
                final PeriodicCleanupService periodicCleanupService = PeriodicCleanupService.this;
                ikf ikfVar = (ikf) periodicCleanupService.a.a();
                try {
                    Stream stream = Collection.EL.stream(ikfVar.f());
                    lgq lgqVar = eos.b;
                    int i = ((lmc) lgqVar).c;
                    for (int i2 = 0; i2 < i; i2++) {
                        final String str = (String) lgqVar.get(i2);
                        stream = stream.filter(new Predicate() { // from class: eov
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
                                    if (!((String) obj).startsWith(str)) {
                                        return true;
                                    }
                                    return false;
                                } else if (!((String) obj).equals(str)) {
                                    return true;
                                } else {
                                    return false;
                                }
                            }
                        });
                    }
                    lgq lgqVar2 = eos.a;
                    int i3 = ((lmc) lgqVar2).c;
                    for (int i4 = 0; i4 < i3; i4++) {
                        final String str2 = (String) lgqVar2.get(i4);
                        stream = stream.filter(new Predicate() { // from class: eov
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
                                    if (!((String) obj).startsWith(str2)) {
                                        return true;
                                    }
                                    return false;
                                } else if (!((String) obj).equals(str2)) {
                                    return true;
                                } else {
                                    return false;
                                }
                            }
                        });
                    }
                    List list = (List) stream.collect(led.a);
                    if (list.isEmpty()) {
                        ((lpe) ((lpe) fme.a.f()).j("com/google/android/apps/miphone/aiai/common/superpacks/SuperpacksUtil", "releaseAllExceptCurrentSuperpacks", 252, "SuperpacksUtil.java")).s("No superpacks to release, will no-op");
                        H = mgb.I(null);
                    } else {
                        ((lpe) ((lpe) fme.a.f()).j("com/google/android/apps/miphone/aiai/common/superpacks/SuperpacksUtil", "releaseAllExceptCurrentSuperpacks", 256, "SuperpacksUtil.java")).v("Releasing superpacks: %s", list);
                        H = ikfVar.c(list);
                    }
                } catch (IOException e) {
                    H = mgb.H(new IOException("Failed to get the list of all known superpacks", e));
                }
                final JobParameters jobParameters2 = jobParameters;
                mgb.T(H, ikfVar.f.b(new ijz(ikfVar, 0))).a(new Callable() { // from class: epf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        PeriodicCleanupService.this.jobFinished(jobParameters2, false);
                        return 0;
                    }
                }, periodicCleanupService.b);
            }
        };
        lph lphVar = dwy.a;
        dwy.c(runnable, dwq.a, "superpacks");
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
