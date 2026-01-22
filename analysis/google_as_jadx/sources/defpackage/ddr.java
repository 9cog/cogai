package defpackage;

import android.content.pm.PackageManager;
import j$.util.Optional;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ddr  reason: default package */
/* loaded from: classes.dex */
public final class ddr implements cfc, cfa, cey {
    public map c;
    private final mar f;
    private final cez g;
    private final cfc h;
    private final PackageManager i;
    private cfa k;
    private int o;
    private boolean q;
    private int r;
    private static final lph d = flc.a;
    private static final chv e = chv.AUDIO_SOURCE_VOICE_CALL;
    static final lgy a = lgy.j(3, new lmy("com.google.android.dialer"));
    public final Object b = new Object();
    private final Object j = new Object();
    private volatile boolean l = false;
    private volatile boolean m = false;
    private volatile boolean n = false;
    private Optional p = Optional.empty();

    public ddr(cfc cfcVar, mar marVar, cez cezVar, PackageManager packageManager, boolean z) {
        this.f = marVar;
        this.h = cfcVar;
        this.g = cezVar;
        this.i = packageManager;
        this.q = z;
    }

    private final void j(int i) {
        if (!this.q) {
            i();
            return;
        }
        synchronized (this.b) {
            if (this.c != null) {
                ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerOrScheduleOnStreamStart", 234, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerOrScheduleOnStreamStart() - future already scheduled");
                return;
            }
            ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerOrScheduleOnStreamStart", 239, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerOrScheduleOnStreamStart() - scheduling future");
            this.c = this.f.e(new Callable() { // from class: ddq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ddr ddrVar = ddr.this;
                    ddrVar.i();
                    synchronized (ddrVar.b) {
                        ddrVar.c = null;
                    }
                    return null;
                }
            }, i, TimeUnit.MILLISECONDS);
        }
    }

    private final void k() {
        synchronized (this.j) {
            if (!this.n) {
                ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerStreamStop", 282, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerStreamStop(): not in active state");
            } else if (this.m && !this.l) {
                ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerStreamStop", 288, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerStreamStop(): call is still connected");
            } else {
                this.n = false;
                this.k.e();
            }
        }
    }

    private final boolean l(lgq lgqVar) {
        int size = lgqVar.size();
        for (int i = 0; i < size; i++) {
            cex cexVar = (cex) lgqVar.get(i);
            lhz lhzVar = (lhz) a.get(Integer.valueOf(cexVar.a));
            if (lhzVar != null) {
                String[] packagesForUid = this.i.getPackagesForUid(cexVar.b);
                if (packagesForUid == null) {
                    ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "isOptOutPackageActive", 199, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.isOptOutPackageActive(): getPackagesForUid returned null");
                } else {
                    for (String str : packagesForUid) {
                        lph lphVar = d;
                        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "isOptOutPackageActive", 206, "InCallServiceSourceObserverDecorator.java")).v("InCallServiceSourceObserverDecorator.isOptOutPackageActive(): checking package: %s", str);
                        if (lhzVar.contains(str)) {
                            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "isOptOutPackageActive", 211, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.isOptOutPackageActive(): found relevant configs");
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "isOptOutPackageActive", 219, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.isOptOutPackageActive(): did not find any relevant configs");
        return false;
    }

    @Override // defpackage.cey
    public final void a(lgq lgqVar) {
        boolean z = this.l;
        this.l = l(lgqVar);
        lph lphVar = d;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "onAudioRecordConfigChanged", 118, "InCallServiceSourceObserverDecorator.java")).v("InCallServiceSourceObserverDecorator.onAudioRecordConfigChanged(): value of isOptOutPackageActive: %s", Boolean.valueOf(this.l));
        if (z == this.l) {
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "onAudioRecordConfigChanged", 124, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.onAudioRecordConfigChanged(): same value for isOptOutPackageActive");
        } else if (this.l) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "onAudioRecordConfigChanged", 131, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.onAudioRecordConfigChanged(): feature active, maybe triggering stop");
            k();
        } else if (this.m) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "onAudioRecordConfigChanged", 135, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.onAudioRecordConfigChanged(): feature inactive, maybe triggering start");
            j(1200);
        }
    }

    @Override // defpackage.cfa
    public final void b(Optional optional, int i, chv chvVar, int i2) {
        this.m = true;
        this.o = i;
        this.p = optional;
        this.r = i2;
        j(300);
    }

    @Override // defpackage.cfa
    public final void e() {
        this.m = false;
        synchronized (this.b) {
            map mapVar = this.c;
            if (mapVar != null) {
                mapVar.cancel(false);
                this.c = null;
            }
        }
        k();
    }

    @Override // defpackage.cfc
    public final void f() {
        ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "destroy", 100, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.destroy(): Stop listening to call events");
        synchronized (this.b) {
            map mapVar = this.c;
            if (mapVar != null) {
                mapVar.cancel(false);
                this.c = null;
            }
        }
        this.g.d(this);
        this.h.f();
    }

    @Override // defpackage.cfc
    public final void g(cfa cfaVar) {
        ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "start", 74, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.start(): Start listening to call events");
        this.n = false;
        this.m = false;
        this.k = cfaVar;
        this.l = l(this.g.a());
        this.g.c(this, this.f, true);
        boolean z = this.q;
        this.q = false;
        this.h.g(this);
        this.q = z;
    }

    @Override // defpackage.cfc
    public final boolean h() {
        return this.n;
    }

    public final void i() {
        synchronized (this.j) {
            if (this.n) {
                ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerOnNewStreamStart", 257, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerOnNewStreamStart(): already in active state");
                return;
            }
            if (this.m && !this.l) {
                this.n = true;
                ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerOnNewStreamStart", 272, "InCallServiceSourceObserverDecorator.java")).s("InCallServiceSourceObserverDecorator.maybeTriggerOnNewStreamStart(): triggering event");
                this.k.b(this.p, this.o, e, this.r);
                return;
            }
            ((lpe) ((lpe) d.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/InCallServiceSourceObserverDecorator", "maybeTriggerOnNewStreamStart", 264, "InCallServiceSourceObserverDecorator.java")).J("InCallServiceSourceObserverDecorator.maybeTriggerOnNewStreamStart(): not triggering event, active state: %s, feature state: %s", this.m, this.l);
        }
    }

    @Override // defpackage.cfa
    public final void d() {
    }

    @Override // defpackage.cfa
    public final void c(Set set) {
    }
}
