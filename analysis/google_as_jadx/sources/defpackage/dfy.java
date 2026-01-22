package defpackage;

import android.media.AudioFormat;
import android.media.AudioRecord;
/* compiled from: PG */
/* renamed from: dfy  reason: default package */
/* loaded from: classes.dex */
final class dfy {
    public static final lph a = flc.a;
    public static final AudioFormat b = new AudioFormat.Builder().setEncoding(2).setChannelMask(16).setSampleRate(16000).build();
    public final int c;
    AudioRecord d;

    public dfy(int i) {
        this.c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        AudioRecord audioRecord = this.d;
        if (audioRecord == null || audioRecord.getRecordingState() != 3) {
            return false;
        }
        return true;
    }
}
