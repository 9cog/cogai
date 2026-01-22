package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.service.quicksettings.TileService;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import j$.time.Instant;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: cox  reason: default package */
/* loaded from: classes.dex */
public abstract class cox implements cot {
    protected static final lph a = flc.a;
    protected final Context e;
    protected final cnt f;
    private final mar h;
    private final long i;
    private boolean k;
    public final Set b = hie.u();
    public final Set c = hie.u();
    protected final AtomicBoolean d = new AtomicBoolean(true);
    protected man g = null;
    private long j = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public cox(Context context, cji cjiVar, cnt cntVar, mar marVar) {
        this.e = context;
        this.f = cntVar;
        this.h = marVar;
        this.i = cjiVar.d();
    }

    private final synchronized void r() {
        AtomicBoolean atomicBoolean = this.d;
        Set<cos> set = this.b;
        boolean andSet = atomicBoolean.getAndSet(true);
        for (cos cosVar : set) {
            cosVar.a(andSet);
        }
        try {
            Context context = this.e;
            TileService.requestListeningState(context, new ComponentName(context, "com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService"));
        } catch (IllegalArgumentException | NullPointerException | SecurityException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/manager/common/CaptionsManagerBaseImpl", "updateCaptionsTileService", (char) 213, "CaptionsManagerBaseImpl.java")).s("Exception when calling TileService.requestListeningState API");
        }
    }

    @Override // defpackage.cot
    public void a(cos cosVar) {
        throw null;
    }

    @Override // defpackage.cot
    public void b() {
        throw null;
    }

    @Override // defpackage.cot
    public final void c(cos cosVar) {
        this.b.remove(cosVar);
    }

    @Override // defpackage.cot
    public final synchronized void g(boolean z, String str) {
        q(z, str);
    }

    @Override // defpackage.cot
    public final synchronized void h(String str) {
        i(str, true);
    }

    @Override // defpackage.cot
    public final synchronized void j() {
        k("The promo chip view was clicked", true);
    }

    @Override // defpackage.cot
    public final synchronized void l() {
        i("User tapped close on notification", true);
        for (pac pacVar : this.c) {
            ((cyh) ((CaptionsForegroundService) pacVar.a).q).j = 3;
        }
    }

    @Override // defpackage.cot
    public final void m(pac pacVar) {
        this.c.add(pacVar);
    }

    @Override // defpackage.cot
    public final void n(pac pacVar) {
        this.c.remove(pacVar);
    }

    public final synchronized void o() {
        long epochMilli = Instant.now().toEpochMilli();
        long j = epochMilli - this.j;
        if (e()) {
            man manVar = this.g;
            if (manVar == null) {
                this.j = epochMilli;
                r();
                return;
            }
            this.k = false;
            manVar.cancel(false);
            this.g = null;
            return;
        }
        long j2 = this.i;
        if (j2 > 0 && j < j2) {
            this.g = this.h.d(new Runnable() { // from class: cow
                @Override // java.lang.Runnable
                public final void run() {
                    cox.this.p();
                }
            }, j2 - j, TimeUnit.MILLISECONDS);
            this.k = true;
            return;
        }
        r();
    }

    public final synchronized void p() {
        if (!this.k) {
            return;
        }
        r();
        this.g = null;
        this.k = false;
    }

    public final synchronized void q(boolean z, String str) {
        if (z) {
            k(str, true);
        } else {
            i(str, true);
        }
    }
}
