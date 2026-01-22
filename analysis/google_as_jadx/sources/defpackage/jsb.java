package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import j$.util.concurrent.ConcurrentLinkedQueue;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: jsb  reason: default package */
/* loaded from: classes.dex */
public final class jsb {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/beeps/AudioPlayer");
    public final Context b;
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final AtomicBoolean d = new AtomicBoolean(false);
    private final maq e;

    public jsb(Context context, mar marVar) {
        this.b = context;
        this.e = marVar;
    }

    public final void a(int i) {
        this.c.add(Integer.valueOf(i));
        b();
    }

    public final void b() {
        if (!this.c.isEmpty() && this.d.compareAndSet(false, true)) {
            this.e.a(kwy.d(new Runnable() { // from class: jrz
                @Override // java.lang.Runnable
                public final void run() {
                    mmy r;
                    mmy p;
                    jsb jsbVar = jsb.this;
                    int intValue = ((Integer) jsbVar.c.poll()).intValue();
                    try {
                        FileInputStream createInputStream = jsbVar.b.getResources().openRawResourceFd(intValue).createInputStream();
                        mmy mmyVar = mmy.b;
                        ArrayList arrayList = new ArrayList();
                        int i = 256;
                        while (true) {
                            byte[] bArr = new byte[i];
                            int i2 = 0;
                            while (i2 < i) {
                                int read = createInputStream.read(bArr, i2, i - i2);
                                if (read == -1) {
                                    break;
                                }
                                i2 += read;
                            }
                            if (i2 == 0) {
                                r = null;
                            } else {
                                r = mmy.r(bArr, 0, i2);
                            }
                            if (r == null) {
                                break;
                            }
                            arrayList.add(r);
                            i = Math.min(i + i, 8192);
                        }
                        int size = arrayList.size();
                        if (size == 0) {
                            p = mmy.b;
                        } else {
                            p = mmy.p(arrayList.iterator(), size);
                        }
                        byte[] v = p.v();
                        if (createInputStream != null) {
                            createInputStream.close();
                        }
                        AudioFormat build = new AudioFormat.Builder().setChannelMask(4).setEncoding(2).setSampleRate(16000).build();
                        AudioAttributes build2 = new AudioAttributes.Builder().setContentType(2).setUsage(10).build();
                        int length = v.length;
                        AudioTrack audioTrack = new AudioTrack(build2, build, length, 1, 0);
                        audioTrack.write(v, 0, length);
                        audioTrack.setNotificationMarkerPosition(audioTrack.getBufferSizeInFrames());
                        audioTrack.setPlaybackPositionUpdateListener(new jsa(jsbVar, audioTrack));
                        ((lnz) ((lnz) jsb.a.f()).j("com/google/android/libraries/speech/transcription/beeps/AudioPlayer", "playBlocking", 114, "AudioPlayer.java")).E("Playing beep %s (size %d bytes)", jsbVar.b.getResources().getResourceName(intValue), length);
                        audioTrack.play();
                    } catch (IOException e) {
                        ((lnz) ((lnz) ((lnz) jsb.a.g()).i(e)).j("com/google/android/libraries/speech/transcription/beeps/AudioPlayer", "playBlocking", 119, "AudioPlayer.java")).s("Could not play beep");
                    }
                }
            }));
        }
    }
}
