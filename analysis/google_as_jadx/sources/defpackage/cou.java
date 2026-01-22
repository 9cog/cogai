package defpackage;

import android.view.accessibility.CaptioningManager;
/* compiled from: PG */
/* renamed from: cou  reason: default package */
/* loaded from: classes.dex */
final class cou extends CaptioningManager.CaptioningChangeListener {
    final /* synthetic */ cov a;

    public cou(cov covVar) {
        this.a = covVar;
    }

    public final void onSystemAudioCaptioningChanged(boolean z) {
        this.a.o();
    }
}
