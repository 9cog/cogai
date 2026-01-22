package defpackage;

import android.media.AudioManager;
import java.util.List;
/* compiled from: PG */
/* renamed from: dnz  reason: default package */
/* loaded from: classes.dex */
final class dnz extends AudioManager.AudioRecordingCallback {
    final /* synthetic */ dod a;

    public dnz(dod dodVar) {
        this.a = dodVar;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        this.a.v(list);
    }
}
