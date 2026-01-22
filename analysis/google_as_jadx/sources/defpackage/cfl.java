package defpackage;
/* compiled from: PG */
/* renamed from: cfl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cfl implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cfl(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                cfp cfpVar = (cfp) this.a;
                if (cfpVar.a.i) {
                    ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$3", "onAudioRecordConfigChanged", 167, "AudioPlaybackSourceObserverImpl.java")).s("onAudioRecordConfigChanged() - playback config changed already scheduled");
                    return;
                }
                cfv cfvVar = cfpVar.a;
                cfvVar.b(cfvVar.d.getActivePlaybackConfigurations(), true);
                return;
            }
            ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "schedulePlaybackConfigChanged", 574, "AudioPlaybackSourceObserverImpl.java")).s("schedulePlaybackConfigChanged(): calling handlePlaybackConfigChanged");
            Object obj = this.a;
            cfv cfvVar2 = (cfv) obj;
            cfvVar2.b(cfvVar2.d.getActivePlaybackConfigurations(), false);
            cfvVar2.i = false;
            synchronized (cfvVar2.f) {
                ((cfv) obj).k = null;
            }
            return;
        }
        cfv cfvVar3 = (cfv) this.a;
        cfvVar3.b(cfvVar3.d.getActivePlaybackConfigurations(), false);
    }
}
