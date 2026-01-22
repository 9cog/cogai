package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dce  reason: default package */
/* loaded from: classes.dex */
public final class dce implements dca {
    public static final lph a = flc.a;
    public final PowerManager b;
    private final Context d;
    private final mar e;
    private final cji f;
    private volatile man l;
    private pac m;
    private final BroadcastReceiver g = new dcc(this);
    private final BroadcastReceiver h = new dcd(this);
    private boolean i = false;
    private volatile boolean j = false;
    public volatile chv c = null;
    private volatile chv k = null;

    public dce(Context context, mar marVar, cji cjiVar) {
        this.d = context;
        this.e = marVar;
        this.f = cjiVar;
        this.b = (PowerManager) context.getSystemService(PowerManager.class);
    }

    private final void f() {
        man manVar = this.l;
        if (manVar != null) {
            manVar.cancel(false);
        }
        this.l = null;
    }

    private final void g() {
        int m;
        man manVar = this.l;
        if (manVar != null && !manVar.isCancelled()) {
            return;
        }
        if (this.k == chv.AUDIO_SOURCE_MEDIA) {
            m = this.f.c();
        } else {
            m = this.f.m();
        }
        this.l = this.e.d(new Runnable() { // from class: dcb
            @Override // java.lang.Runnable
            public final void run() {
                dce.this.e();
            }
        }, m, TimeUnit.MILLISECONDS);
    }

    @Override // defpackage.dca
    public final void a() {
        if (this.i) {
            f();
            try {
                this.d.unregisterReceiver(this.g);
                this.d.unregisterReceiver(this.h);
            } catch (IllegalArgumentException unused) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "destroy", 156, "CaptionsTeardownImpl.java")).s("destroy(): Receiver wasn't registered");
            }
            this.i = false;
            this.k = null;
        }
    }

    @Override // defpackage.dca
    public final void b(chv chvVar) {
        if (!this.i) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setActiveSource", 124, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::setActiveSource(): Teardown module is not initialized!");
            return;
        }
        this.c = chvVar;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setActiveSource", 131, "CaptionsTeardownImpl.java")).v("CaptionsTeardown::setActiveSource(): New source: %s is reported", chvVar);
        if (chvVar != null) {
            this.k = chvVar;
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setActiveSource", 136, "CaptionsTeardownImpl.java")).v("CaptionsTeardown::setActiveSource(): New source: %s is reported - cancelling timeout.", chvVar);
            f();
        } else if (!this.j) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setActiveSource", 141, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::setActiveSource(): There is no active source and captions are not visible - setting the timeout");
            g();
        }
    }

    @Override // defpackage.dca
    public final void c(boolean z) {
        if (!this.i) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setIsCaptionsVisible", 98, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::setIsCaptionsVisible(): Teardown module is not initialized!");
            return;
        }
        this.j = z;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setIsCaptionsVisible", 105, "CaptionsTeardownImpl.java")).v("CaptionsTeardown::setIsCaptionsVisible(): New visibility: %s is reported", Boolean.valueOf(z));
        if (z) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setIsCaptionsVisible", 110, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::setIsCaptionsVisible(): Captions now visible");
            f();
        } else if (this.c == null) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "setIsCaptionsVisible", 113, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::setIsCaptionsVisible(): Captions are not visible and there is no active audio stream; setting timeout");
            g();
        }
    }

    @Override // defpackage.dca
    public final void d(pac pacVar) {
        if (this.i) {
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "initialize", 86, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::initialize(): CaptionsTeardown is initialized");
        this.m = pacVar;
        this.d.registerReceiver(this.g, new IntentFilter("android.intent.action.SCREEN_OFF"));
        this.d.registerReceiver(this.h, new IntentFilter("android.intent.action.DOCK_EVENT"));
        this.i = true;
    }

    public final void e() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "closeCaptions", 215, "CaptionsTeardownImpl.java")).s("CaptionsTeardown::done(): CaptionsTeardown is closing Captions process...");
        ((CaptionsForegroundService) this.m.a).d();
    }
}
