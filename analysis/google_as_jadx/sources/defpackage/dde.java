package defpackage;

import android.provider.Settings;
import j$.util.Optional;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: dde  reason: default package */
/* loaded from: classes.dex */
final class dde implements cfa {
    final /* synthetic */ ddf a;

    public dde(ddf ddfVar) {
        this.a = ddfVar;
    }

    @Override // defpackage.cfa
    public final void b(Optional optional, int i, chv chvVar, int i2) {
        man manVar;
        dim dimVar = new dim(null, null);
        dimVar.e(i2);
        dimVar.d(chvVar);
        dimVar.f(i);
        dimVar.g(optional);
        cfd c = dimVar.c();
        if (!this.a.h.J() && chv.a(chvVar)) {
            throw new UnsupportedOperationException("If calls support is disabled then only 'MEDIA' source is supported!");
        }
        cpp cppVar = (cpp) this.a.f.d();
        if (chv.a(chvVar) && (cppVar.f == cps.DISABLED || this.a.c(cppVar.j, optional) == cpn.CHOSE_DO_NOT_CAPTION_CALL)) {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$4", "onNewStreamStart", 650, "CaptionsTriggerImpl.java")).v("onNewStreamStart(): User disabled captions for audio source '%s', ignoring", chvVar);
        } else if (optional.isPresent() && this.a.h.x().contains(optional.get())) {
            ((lpe) ddf.a.l().j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$4", "onNewStreamStart", 658, "CaptionsTriggerImpl.java")).v("onNewStreamStart(): package %s is part of the non-captionable packages, CaptionsForegroundService is not started", optional);
        } else {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$4", "onNewStreamStart", 665, "CaptionsTriggerImpl.java")).v("onNewStreamStart(): Moved into the stream start state - starting CaptionsForegroundService. Audio source: %s", chvVar);
            ddf ddfVar = this.a;
            if (!ddfVar.i.c() && Settings.canDrawOverlays(ddfVar.c) && ddfVar.g()) {
                manVar = ddfVar.i.f(3);
            } else {
                manVar = mai.a;
            }
            mgb.Q(manVar, new ddd(ddfVar, c), ddfVar.n);
            dwy.e(new dda(this.a, 1));
        }
    }

    @Override // defpackage.cfa
    public final void c(Set set) {
        this.a.g.c();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.a.k.x((String) it.next());
        }
    }

    @Override // defpackage.cfa
    public final void d() {
        ddi ddiVar = this.a.o;
        ddiVar.c.execute(new ddh(ddiVar, 0));
    }

    @Override // defpackage.cfa
    public final void e() {
        ddi ddiVar = this.a.o;
        ddiVar.c.execute(new ddh(ddiVar, 2));
    }
}
