package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: ddw  reason: default package */
/* loaded from: classes.dex */
public final class ddw implements cfc {
    public static final lph a = flc.a;
    public static final chv b = chv.AUDIO_SOURCE_VOICE_CALL;
    public final maq c;
    public cfa d;
    private final Context f;
    private final AudioManager g;
    public volatile int e = 7;
    private final ddv h = new ddv(this);

    public ddw(Context context, maq maqVar) {
        this.f = context;
        this.c = maqVar;
        this.g = (AudioManager) context.getSystemService(AudioManager.class);
    }

    public final int a() {
        return this.g.getStreamVolume(0);
    }

    public final void b(int i) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver", "setCurrentCallState", 122, "RemoteInCallServiceSourceObserver.java")).t("RemoteInCallServiceSourceObserver.setCurrentCallState(): New call state is set to: %d", i);
        this.e = i;
    }

    @Override // defpackage.cfc
    public final void f() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver", "destroy", 94, "RemoteInCallServiceSourceObserver.java")).s("RemoteInCallServiceSourceObserver.destroy(): Stop listening to call events");
        this.e = 7;
        try {
            this.f.unregisterReceiver(this.h);
        } catch (RuntimeException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver", "destroy", 'e', "RemoteInCallServiceSourceObserver.java")).s("RemoteInCallServiceSourceObserver.destroy(): failed to unregisterReceiver");
        }
    }

    @Override // defpackage.cfc
    public final void g(cfa cfaVar) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver", "start", 59, "RemoteInCallServiceSourceObserver.java")).s("RemoteInCallServiceSourceObserver.start(): Start listening to call events");
        this.d = cfaVar;
        if (this.g.getMode() == 2) {
            this.e = 4;
            cfaVar.b(Optional.empty(), a(), b, 0);
        }
        tx.d(this.f, this.h, new IntentFilter("com.google.android.apps.miphone.aiai.captions.INCALL_SERVICE_CALL_STATE_ACTION"), 4);
    }

    @Override // defpackage.cfc
    public final boolean h() {
        if (this.e == 4 && this.g.getMode() == 2) {
            return true;
        }
        return false;
    }
}
