package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.view.accessibility.CaptioningManager;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: cov  reason: default package */
/* loaded from: classes.dex */
public final class cov extends cox {
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private final CaptioningManager j;
    private final cpd k;

    public cov(Context context, cji cjiVar, cnt cntVar, CaptioningManager captioningManager, cpd cpdVar, mar marVar) {
        super(context, cjiVar, cntVar, marVar);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = captioningManager;
        this.k = cpdVar;
    }

    @Override // defpackage.cox, defpackage.cot
    public final void a(cos cosVar) {
        if (!this.i.getAndSet(true)) {
            this.j.addCaptioningChangeListener(new cou(this));
        }
        this.b.add(cosVar);
    }

    @Override // defpackage.cox, defpackage.cot
    public final void b() {
        String str;
        if (!this.h.getAndSet(true) && this.k.u()) {
            ((lpe) a.f()).s("initialize() first initialization in Android T, migrating volume control preference...");
            boolean d = cio.d(this.e, "com.google.android.apps.miphone.aiai.captions.CaptionsService");
            d(d, Optional.of("Migrating from legacy volume control."));
            if (d) {
                Context context = this.e;
                cio.a(context, this.f, true, Optional.of("Using new Android API instead of legacy service component."), new ComponentName(context, "com.google.android.apps.miphone.aiai.captions.CaptionsService"), false);
            }
            lpe lpeVar = (lpe) a.f();
            if (true != d) {
                str = "disabled";
            } else {
                str = "enabled";
            }
            lpeVar.v("migrateFromLegacyVolumeControl(): migrated volume control legacy preference '%s'.", str);
            this.k.B();
        }
    }

    @Override // defpackage.cot
    public final synchronized void d(boolean z, Optional optional) {
        String str;
        boolean f = f();
        if (true != z) {
            str = "disabled";
        } else {
            str = "enabled";
        }
        if (f == z) {
            ((lpe) a.f()).v("setVolumeControlEnabled(): volume control is already %s", str);
            return;
        }
        ((lpe) a.f()).G("setVolumeControlEnabled() changing volume control state to %s because: %s", str, optional.orElse("unknown"));
        this.j.setSystemAudioCaptioningUiEnabled(z);
    }

    @Override // defpackage.cot
    public final synchronized boolean e() {
        return this.j.isSystemAudioCaptioningEnabled();
    }

    @Override // defpackage.cot
    public final synchronized boolean f() {
        return this.j.isSystemAudioCaptioningUiEnabled();
    }

    @Override // defpackage.cot
    public final synchronized void i(String str, boolean z) {
        ((lpe) a.f()).v("turnCaptionsOff() turning off captions because: %s.", str);
        if (e()) {
            this.d.set(z);
            this.j.setSystemAudioCaptioningEnabled(false);
        }
    }

    @Override // defpackage.cot
    public final synchronized void k(String str, boolean z) {
        ((lpe) a.f()).v("turnCaptionsOn() turning on captions because: %s.", str);
        if (!e()) {
            this.d.set(z);
            this.j.setSystemAudioCaptioningEnabled(true);
        }
    }
}
