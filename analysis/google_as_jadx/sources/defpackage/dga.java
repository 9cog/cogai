package defpackage;

import android.media.AudioFormat;
import android.media.AudioRecord;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: dga  reason: default package */
/* loaded from: classes.dex */
final class dga implements Callable {
    private final dfy a;
    private final List b;
    private final dcg c;

    public dga(dfy dfyVar, List list, dcg dcgVar) {
        this.a = dfyVar;
        this.b = list;
        this.c = dcgVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        int i;
        int i2;
        char c;
        int i3;
        cib cibVar = new cib();
        try {
            ((lpe) ((lpe) dgb.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable", "runInternal", 128, "VoiceCallAudioTeeImpl.java")).s("run(): Tee read loop starting");
            byte[] bArr = new byte[2048];
            dfy dfyVar = this.a;
            for (int i4 = 0; i4 < 3; i4++) {
                ((lpe) ((lpe) dfy.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder", "start", 56, "VoiceCallAudioRecorder.java")).t("start(): Trying to start recording. Retry # %d", i4);
                AudioFormat audioFormat = dfy.b;
                int sampleRate = audioFormat.getSampleRate();
                int channelCount = audioFormat.getChannelCount();
                if (channelCount != 1) {
                    if (channelCount == 2) {
                        i = 12;
                    } else {
                        throw new IllegalArgumentException(a.ak(channelCount, "Unsupported number of channels: "));
                    }
                } else {
                    i = 16;
                }
                int minBufferSize = AudioRecord.getMinBufferSize(sampleRate, i, audioFormat.getEncoding());
                int sampleRate2 = audioFormat.getSampleRate();
                int encoding = audioFormat.getEncoding();
                if (encoding != 2) {
                    if (encoding == 3) {
                        i2 = 1;
                    } else {
                        throw new IllegalArgumentException(a.ak(encoding, "Unsupported audio encoding: "));
                    }
                } else {
                    i2 = 2;
                }
                AudioRecord build = new AudioRecord.Builder().setAudioFormat(audioFormat).setAudioSource(dfyVar.c).setBufferSizeInBytes(Math.max(minBufferSize, sampleRate2 * i2 * audioFormat.getChannelCount())).build();
                try {
                    build.startRecording();
                } catch (IllegalStateException e) {
                    c = 2048;
                    ((lpe) ((lpe) ((lpe) dfy.a.e()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder", "start", 'A', "VoiceCallAudioRecorder.java")).s("start(): Unable to start recording!");
                }
                if (build.getRecordingState() == 3) {
                    ((lpe) dfy.a.l().j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder", "start", 71, "VoiceCallAudioRecorder.java")).s("start(): Audio recording has been successfully started!");
                    dfyVar.d = build;
                    if (!this.a.a()) {
                        lpe lpeVar = (lpe) ((lpe) dgb.a.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable", "runInternal", 134, "VoiceCallAudioTeeImpl.java");
                        AudioRecord audioRecord = this.a.d;
                        if (audioRecord != null) {
                            i3 = audioRecord.getRecordingState();
                        } else {
                            i3 = -1;
                        }
                        lpeVar.t("run(): Failed to initialize audio recorder: %d", i3);
                    }
                    boolean z = false;
                    while (!Thread.interrupted() && this.a.a()) {
                        AudioRecord audioRecord2 = this.a.d;
                        hgz.at(audioRecord2);
                        int read = audioRecord2.read(bArr, 0, 2048, 0);
                        if (read != 0) {
                            if (!z) {
                                for (int i5 = 0; i5 < read; i5++) {
                                    if (bArr[i5] != 0) {
                                        this.c.a();
                                    }
                                }
                            }
                            try {
                                lnr listIterator = ((lgq) this.b).listIterator();
                                while (listIterator.hasNext()) {
                                    try {
                                        ((OutputStream) listIterator.next()).write(bArr, 0, read);
                                    } catch (IOException e2) {
                                        e = e2;
                                        IOException iOException = e;
                                        if (!"Pipe closed".equals(iOException.getMessage())) {
                                            ((lpe) ((lpe) ((lpe) dgb.a.g()).i(iOException)).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable", "runInternal", (char) 166, "VoiceCallAudioTeeImpl.java")).s("run(): IO error writing to pipe");
                                        } else {
                                            ((lpe) ((lpe) dgb.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable", "runInternal", 164, "VoiceCallAudioTeeImpl.java")).s("run(): Pipe closed");
                                        }
                                        z = true;
                                    }
                                }
                            } catch (IOException e3) {
                                e = e3;
                            }
                            z = true;
                        }
                    }
                    dfy dfyVar2 = this.a;
                    AudioRecord audioRecord3 = dfyVar2.d;
                    if (audioRecord3 != null) {
                        ((lpe) ((lpe) dfy.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioRecorder", "stop", 88, "VoiceCallAudioRecorder.java")).t("stop(): Releasing audio record. State: %d.", audioRecord3.getRecordingState());
                        if (audioRecord3.getRecordingState() == 3) {
                            audioRecord3.stop();
                        }
                        audioRecord3.release();
                        dfyVar2.d = null;
                    }
                    ((lpe) ((lpe) dgb.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$TeeCallable", "runInternal", 172, "VoiceCallAudioTeeImpl.java")).v("run(): Tee read loop finished. Interrupted: %s.", Boolean.valueOf(Thread.interrupted()));
                    cibVar.close();
                    return null;
                }
                c = 2048;
                build.release();
            }
            throw new dcj("Could not start recording on voice downlink!");
        } catch (Throwable th) {
            try {
                cibVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
