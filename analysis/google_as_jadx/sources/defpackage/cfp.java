package defpackage;
/* compiled from: PG */
/* renamed from: cfp  reason: default package */
/* loaded from: classes.dex */
final class cfp implements cey {
    final /* synthetic */ cfv a;

    public cfp(cfv cfvVar) {
        this.a = cfvVar;
    }

    @Override // defpackage.cey
    public final void a(lgq lgqVar) {
        ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$3", "onAudioRecordConfigChanged", 160, "AudioPlaybackSourceObserverImpl.java")).s("onAudioRecordConfigChanged() - posting call to handlePlaybackConfigChanged");
        this.a.j.execute(new cfl(this, 2));
    }
}
