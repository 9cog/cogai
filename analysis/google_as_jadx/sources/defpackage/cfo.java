package defpackage;

import android.media.AudioManager;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cfo  reason: default package */
/* loaded from: classes.dex */
public final class cfo extends AudioManager.AudioPlaybackCallback {
    final /* synthetic */ cfv a;

    public cfo(cfv cfvVar) {
        this.a = cfvVar;
    }

    @Override // android.media.AudioManager.AudioPlaybackCallback
    public final void onPlaybackConfigChanged(final List list) {
        ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$2", "onPlaybackConfigChanged", 132, "AudioPlaybackSourceObserverImpl.java")).s("onPlaybackConfigChanged() - posting call to handlePlaybackConfigChanged");
        this.a.j.execute(new Runnable() { // from class: cfn
            @Override // java.lang.Runnable
            public final void run() {
                cfo cfoVar = cfo.this;
                if (cfoVar.a.i) {
                    ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$2", "onPlaybackConfigChanged", 140, "AudioPlaybackSourceObserverImpl.java")).s("onPlaybackConfigChanged() - playback config changed already scheduled");
                    return;
                }
                cfoVar.a.b(list, true);
            }
        });
    }
}
