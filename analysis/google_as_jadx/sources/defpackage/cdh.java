package defpackage;

import android.media.AudioManager;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cdh  reason: default package */
/* loaded from: classes.dex */
public final class cdh extends AudioManager.AudioPlaybackCallback {
    final /* synthetic */ cdi a;

    public cdh(cdi cdiVar) {
        this.a = cdiVar;
    }

    @Override // android.media.AudioManager.AudioPlaybackCallback
    public final void onPlaybackConfigChanged(List list) {
        ((lpe) cdi.a.l().j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$3", "onPlaybackConfigChanged", 252, "ActivationManagerImpl.java")).v("onPlaybackConfigChanged(), configs: %s", list);
        if (this.a.d.F() && !this.a.b.isSystemAudioCaptioningEnabled()) {
            mgb.Q(this.a.d(), new cdg(this, list), lzj.a);
        }
    }
}
