package defpackage;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaMetadataRetriever;
import j$.time.Duration;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: ixm  reason: default package */
/* loaded from: classes.dex */
final class ixm extends ixt {
    public static final lob a = lob.m("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer");
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicBoolean c = new AtomicBoolean();
    private final ixb d;

    public ixm(ixb ixbVar) {
        this.d = ixbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e4  */
    @Override // defpackage.ixt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(byte[] bArr, final nzn nznVar, ixj ixjVar, int i) {
        boolean z;
        Throwable th;
        int i2;
        boolean z2;
        boolean z3;
        if (!this.b.getAndSet(true)) {
            if (nznVar != null && ixjVar == null) {
                throw new IllegalArgumentException("listener provided without eventsTaskSubmitter");
            }
            ((lnz) ((lnz) a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "playAudioToUplink", 49, "AudioTrackUplinkAudioPlayer.java")).s("Starting to play audio data to uplink");
            try {
                try {
                    ixo ixoVar = new ixo(bArr);
                    try {
                        int i3 = ixoVar.b;
                        int i4 = 2;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                i2 = 12;
                            } else {
                                throw new ixq("Uplink audio playback supports only stereo format");
                            }
                        } else {
                            i2 = 4;
                        }
                        AudioFormat build = new AudioFormat.Builder().setSampleRate(ixoVar.a).setChannelMask(i2).setEncoding(2).build();
                        int minBufferSize = AudioTrack.getMinBufferSize(build.getSampleRate(), build.getChannelMask(), build.getEncoding());
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(new ixn(bArr));
                            final int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
                            int encoding = build.getEncoding();
                            if (encoding != 2) {
                                if (encoding == 3) {
                                    i4 = 1;
                                } else {
                                    throw new IllegalArgumentException("Unsupported encoding: " + build.getEncoding());
                                }
                            }
                            int ceil = (int) Math.ceil((((i4 * parseInt) * build.getChannelCount()) * build.getSampleRate()) / 1000.0d);
                            try {
                                ixa a2 = this.d.a(build);
                                a2.c();
                                if (a2.a() == 3) {
                                    if (nznVar != null) {
                                        ixjVar.c(new Runnable() { // from class: ixk
                                            /* JADX WARN: Type inference failed for: r0v13, types: [dhg, java.lang.Object] */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (r3 != 0) {
                                                    int i5 = parseInt;
                                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackStarted", 230, "UplinkPlayerImpl.java")).t("UplinkPlayerImpl::onPlaybackStarted(): started with duration %dms", i5);
                                                    nzn nznVar2 = nznVar;
                                                    nznVar2.c.a();
                                                    nqj nqjVar = new nqj(null, null, null, null);
                                                    nqjVar.c = nznVar2.a;
                                                    nqjVar.m(0);
                                                    nqjVar.b = Optional.of(Duration.ofMillis(i5));
                                                    ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                                    return;
                                                }
                                                int i6 = parseInt;
                                                ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackProgress", 263, "UplinkPlayerImpl.java")).t("UplinkPlayerImpl::onPlaybackProgress(): progress %s%%", i6);
                                                nqj nqjVar2 = new nqj(null, null, null, null);
                                                nzn nznVar3 = nznVar;
                                                nqjVar2.c = nznVar3.a;
                                                nqjVar2.m(Integer.valueOf(i6));
                                                ((dfr) ((pac) nznVar3.b).a).F(nqjVar2.l());
                                            }
                                        });
                                    }
                                    int i5 = 0;
                                    int i6 = 0;
                                    try {
                                        while (this.b.get() && !this.c.get()) {
                                            byte[] bArr2 = new byte[minBufferSize];
                                            int read = ixoVar.read(bArr2);
                                            if (read > 0) {
                                                int i7 = 0;
                                                while (i7 < read) {
                                                    i7 += a2.f(bArr2, i7, read);
                                                    if (i7 <= 0) {
                                                        a2.d();
                                                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "playAudioToUplink", 93, "AudioTrackUplinkAudioPlayer.java")).t("AudioTrack.write failed with error %d", i7);
                                                        throw new ixq(a.ak(i7, "Write failed with error: "));
                                                    }
                                                }
                                                a2.b();
                                                i5 += i7;
                                                if (nznVar != null && i > 0) {
                                                    final int i8 = (int) ((i5 / ceil) * 100.0f);
                                                    if (i8 - i6 >= i) {
                                                        ixjVar.c(new Runnable() { // from class: ixk
                                                            /* JADX WARN: Type inference failed for: r0v13, types: [dhg, java.lang.Object] */
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                if (r3 != 0) {
                                                                    int i52 = i8;
                                                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackStarted", 230, "UplinkPlayerImpl.java")).t("UplinkPlayerImpl::onPlaybackStarted(): started with duration %dms", i52);
                                                                    nzn nznVar2 = nznVar;
                                                                    nznVar2.c.a();
                                                                    nqj nqjVar = new nqj(null, null, null, null);
                                                                    nqjVar.c = nznVar2.a;
                                                                    nqjVar.m(0);
                                                                    nqjVar.b = Optional.of(Duration.ofMillis(i52));
                                                                    ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                                                    return;
                                                                }
                                                                int i62 = i8;
                                                                ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackProgress", 263, "UplinkPlayerImpl.java")).t("UplinkPlayerImpl::onPlaybackProgress(): progress %s%%", i62);
                                                                nqj nqjVar2 = new nqj(null, null, null, null);
                                                                nzn nznVar3 = nznVar;
                                                                nqjVar2.c = nznVar3.a;
                                                                nqjVar2.m(Integer.valueOf(i62));
                                                                ((dfr) ((pac) nznVar3.b).a).F(nqjVar2.l());
                                                            }
                                                        });
                                                        i6 = i8;
                                                    }
                                                }
                                            } else if (read == -1) {
                                                z2 = true;
                                                a2.e();
                                                a2.d();
                                                ((lnz) ((lnz) a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "playAudioToUplink", 131, "AudioTrackUplinkAudioPlayer.java")).v("playback completion status: %s", Boolean.valueOf(z2));
                                                ixoVar.close();
                                                if (nznVar != null) {
                                                    if (z2) {
                                                        ixjVar.c(new Runnable() { // from class: ixl
                                                            /* JADX WARN: Type inference failed for: r0v15, types: [dhg, java.lang.Object] */
                                                            /* JADX WARN: Type inference failed for: r0v6, types: [dhg, java.lang.Object] */
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                if (r2 != 0) {
                                                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackFinished", 244, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackFinished(): triggering playback finished.");
                                                                    nzn nznVar2 = nznVar;
                                                                    nznVar2.c.b();
                                                                    nqj nqjVar = new nqj(null, null, null, null);
                                                                    nqjVar.c = nznVar2.a;
                                                                    nqjVar.m(100);
                                                                    ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                                                    return;
                                                                }
                                                                ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackInterrupted", 253, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackInterrupted(): triggering playback interrupted.");
                                                                nzn nznVar3 = nznVar;
                                                                nznVar3.c.b();
                                                                nqj nqjVar2 = new nqj(null, null, null, null);
                                                                nqjVar2.c = nznVar3.a;
                                                                nqjVar2.m(0);
                                                                nqjVar2.l();
                                                                ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$TypingMessageUplinkListener", "onPlaybackInterrupted", 661, "CallSessionImpl.java")).s("playback interrupted");
                                                            }
                                                        });
                                                    } else {
                                                        z3 = false;
                                                        ixjVar.c(new Runnable() { // from class: ixl
                                                            /* JADX WARN: Type inference failed for: r0v15, types: [dhg, java.lang.Object] */
                                                            /* JADX WARN: Type inference failed for: r0v6, types: [dhg, java.lang.Object] */
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                if (r2 != 0) {
                                                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackFinished", 244, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackFinished(): triggering playback finished.");
                                                                    nzn nznVar2 = nznVar;
                                                                    nznVar2.c.b();
                                                                    nqj nqjVar = new nqj(null, null, null, null);
                                                                    nqjVar.c = nznVar2.a;
                                                                    nqjVar.m(100);
                                                                    ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                                                    return;
                                                                }
                                                                ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackInterrupted", 253, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackInterrupted(): triggering playback interrupted.");
                                                                nzn nznVar3 = nznVar;
                                                                nznVar3.c.b();
                                                                nqj nqjVar2 = new nqj(null, null, null, null);
                                                                nqjVar2.c = nznVar3.a;
                                                                nqjVar2.m(0);
                                                                nqjVar2.l();
                                                                ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$TypingMessageUplinkListener", "onPlaybackInterrupted", 661, "CallSessionImpl.java")).s("playback interrupted");
                                                            }
                                                        });
                                                        this.c.set(z3);
                                                        this.b.set(z3);
                                                        return z2;
                                                    }
                                                }
                                                z3 = false;
                                                this.c.set(z3);
                                                this.b.set(z3);
                                                return z2;
                                            } else {
                                                throw new ixq(a.ak(read, "Error occurred while decoding audio data: "));
                                            }
                                        }
                                        a2.e();
                                        a2.d();
                                        ((lnz) ((lnz) a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "playAudioToUplink", 131, "AudioTrackUplinkAudioPlayer.java")).v("playback completion status: %s", Boolean.valueOf(z2));
                                        ixoVar.close();
                                        if (nznVar != null) {
                                        }
                                        z3 = false;
                                        this.c.set(z3);
                                        this.b.set(z3);
                                        return z2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        ixoVar.close();
                                        throw th;
                                    }
                                    z2 = false;
                                } else {
                                    a2.d();
                                    throw new ixq("Failed to start playing on audio track");
                                }
                            } catch (iwz e) {
                                throw new ixq(e);
                            }
                        } catch (Exception e2) {
                            throw new ixq(e2, null);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (nznVar != null && ixjVar != null) {
                        if (0 == 0) {
                            ixjVar.c(new Runnable() { // from class: ixl
                                /* JADX WARN: Type inference failed for: r0v15, types: [dhg, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r0v6, types: [dhg, java.lang.Object] */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (r2 != 0) {
                                        ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackFinished", 244, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackFinished(): triggering playback finished.");
                                        nzn nznVar2 = nznVar;
                                        nznVar2.c.b();
                                        nqj nqjVar = new nqj(null, null, null, null);
                                        nqjVar.c = nznVar2.a;
                                        nqjVar.m(100);
                                        ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                        return;
                                    }
                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackInterrupted", 253, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackInterrupted(): triggering playback interrupted.");
                                    nzn nznVar3 = nznVar;
                                    nznVar3.c.b();
                                    nqj nqjVar2 = new nqj(null, null, null, null);
                                    nqjVar2.c = nznVar3.a;
                                    nqjVar2.m(0);
                                    nqjVar2.l();
                                    ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$TypingMessageUplinkListener", "onPlaybackInterrupted", 661, "CallSessionImpl.java")).s("playback interrupted");
                                }
                            });
                        } else {
                            z = false;
                            ixjVar.c(new Runnable() { // from class: ixl
                                /* JADX WARN: Type inference failed for: r0v15, types: [dhg, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r0v6, types: [dhg, java.lang.Object] */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (r2 != 0) {
                                        ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackFinished", 244, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackFinished(): triggering playback finished.");
                                        nzn nznVar2 = nznVar;
                                        nznVar2.c.b();
                                        nqj nqjVar = new nqj(null, null, null, null);
                                        nqjVar.c = nznVar2.a;
                                        nqjVar.m(100);
                                        ((dfr) ((pac) nznVar2.b).a).F(nqjVar.l());
                                        return;
                                    }
                                    ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl$TelephonyPlaybackProgressListener", "onPlaybackInterrupted", 253, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::onPlaybackInterrupted(): triggering playback interrupted.");
                                    nzn nznVar3 = nznVar;
                                    nznVar3.c.b();
                                    nqj nqjVar2 = new nqj(null, null, null, null);
                                    nqjVar2.c = nznVar3.a;
                                    nqjVar2.m(0);
                                    nqjVar2.l();
                                    ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$TypingMessageUplinkListener", "onPlaybackInterrupted", 661, "CallSessionImpl.java")).s("playback interrupted");
                                }
                            });
                            this.c.set(z);
                            this.b.set(z);
                            throw th;
                        }
                    }
                    z = false;
                    this.c.set(z);
                    this.b.set(z);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                if (nznVar != null) {
                    if (0 == 0) {
                    }
                }
                z = false;
                this.c.set(z);
                this.b.set(z);
                throw th;
            }
        } else {
            throw new ixq("Audio playback already in progress");
        }
    }
}
