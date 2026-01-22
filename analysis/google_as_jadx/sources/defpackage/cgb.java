package defpackage;

import android.media.AudioManager;
import java.util.List;
/* compiled from: PG */
/* renamed from: cgb  reason: default package */
/* loaded from: classes.dex */
final class cgb extends AudioManager.AudioRecordingCallback {
    final /* synthetic */ cgc a;

    public cgb(cgc cgcVar) {
        this.a = cgcVar;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        ((lpe) ((lpe) cgc.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl$1", "onRecordingConfigChanged", 60, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::onRecordingConfigChanged(): posting handleAudioRecordingCallback");
        this.a.b.execute(new cga(this, list, 0));
    }
}
