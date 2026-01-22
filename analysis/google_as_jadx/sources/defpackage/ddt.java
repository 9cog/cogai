package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.telecom.TelecomManager;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ddt  reason: default package */
/* loaded from: classes.dex */
public final class ddt implements cfc, ddp {
    public static final lph b = flc.a;
    public static final chv c = chv.AUDIO_SOURCE_VOICE_CALL;
    public final TelecomManager d;
    public cfa e;
    private final maq g;
    private final AudioManager h;
    private volatile boolean i = false;
    public volatile int f = 7;

    public ddt(Context context, maq maqVar) {
        this.g = maqVar;
        this.h = (AudioManager) context.getSystemService(AudioManager.class);
        this.d = (TelecomManager) context.getSystemService(TelecomManager.class);
    }

    @Override // defpackage.ddp
    public final void a(int i) {
        lgq lgqVar = a;
        Integer valueOf = Integer.valueOf(i);
        hgz.ab(lgqVar.contains(valueOf), String.format(Locale.US, "The state [%d] is not supported!", valueOf));
        if (i == this.f) {
            ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "onNewCallState", 103, "LocalInCallServiceSourceObserver.java")).t("LocalInCallServiceSourceObserver.onNewCallState(): The state [%d] hasn't changed - skipping the event.", this.f);
            return;
        }
        final int i2 = this.f;
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "onNewCallState", 111, "LocalInCallServiceSourceObserver.java")).A("LocalInCallServiceSourceObserver.setCurrentCallState(): New call state is set to: %d. Started: %s", i, this.i);
        this.f = i;
        if (this.i) {
            this.g.execute(new Runnable() { // from class: dds
                @Override // java.lang.Runnable
                public final void run() {
                    ddt ddtVar = ddt.this;
                    int i3 = ddtVar.f;
                    int i4 = i2;
                    ((lpe) ((lpe) ddt.b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "onNewCallState", 121, "LocalInCallServiceSourceObserver.java")).x("LocalInCallServiceSourceObserver.onNewCallState(): New state: %d. Current state: %d.", i3, i4);
                    int i5 = ddtVar.f;
                    if (i5 != 4) {
                        if (i5 != 7) {
                            ((lpe) ((lpe) ddt.b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "onNewCallState", 140, "LocalInCallServiceSourceObserver.java")).t("LocalInCallServiceSourceObserver.onNewCallState(): Call state: %d is not handled.", ddtVar.f);
                            return;
                        } else if (i4 == 4) {
                            ddtVar.e.e();
                            return;
                        } else {
                            return;
                        }
                    }
                    ddtVar.e.b(Optional.ofNullable(ddtVar.d.getDefaultDialerPackage()), ddtVar.d(), ddt.c, 0);
                }
            });
        }
    }

    public final int d() {
        return this.h.getStreamVolume(0);
    }

    @Override // defpackage.cfc
    public final void f() {
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "destroy", 75, "LocalInCallServiceSourceObserver.java")).v("LocalInCallServiceSourceObserver.destroy(): Stop listening to call events. Started: %s", Boolean.valueOf(this.i));
        this.i = false;
    }

    @Override // defpackage.cfc
    public final void g(cfa cfaVar) {
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver", "start", 52, "LocalInCallServiceSourceObserver.java")).s("LocalInCallServiceSourceObserver.start(): Start listening to call events");
        this.e = cfaVar;
        if (h()) {
            cfaVar.b(Optional.empty(), d(), c, 0);
        }
        this.i = true;
    }

    @Override // defpackage.cfc
    public final boolean h() {
        if (this.f == 4) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ddp
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.ddp
    public final /* synthetic */ void c() {
    }
}
