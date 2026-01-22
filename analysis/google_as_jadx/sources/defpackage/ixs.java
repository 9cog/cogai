package defpackage;

import j$.util.Optional;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ixs  reason: default package */
/* loaded from: classes.dex */
public final class ixs {
    public static final lob a = lob.m("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl");
    public final ixj b;
    public ixt c;
    public Optional d = Optional.empty();
    private boolean e;

    public ixs(maq maqVar) {
        this.b = new ixj(maqVar);
    }

    private final void g() {
        if (d()) {
            return;
        }
        throw new ixq("UplinkAudioPlaybackManager isn't running");
    }

    private final synchronized boolean h() {
        return this.d.isPresent();
    }

    public final synchronized man a(byte[] bArr) {
        return e(bArr);
    }

    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object, man] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, man] */
    public final synchronized man b(maq maqVar) {
        if (h()) {
            ((lnz) ((lnz) a.h()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "shutdown", 69, "UplinkAudioPlaybackManagerImpl.java")).s("Shutdown called but UplinkAudioPlaybackManagerImpl is already shutting down");
            return this.d.get();
        } else if (!this.e) {
            ((lnz) ((lnz) a.h()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "shutdown", 75, "UplinkAudioPlaybackManagerImpl.java")).s("Shutdown called but UplinkAudioPlaybackManagerImpl isn't running");
            return mgb.I(null);
        } else {
            this.e = false;
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "shutdown", 79, "UplinkAudioPlaybackManagerImpl.java")).s("shutdown(): Shutting down uplink audio playback manager");
            Optional of = Optional.of(maqVar.b(new Callable() { // from class: ixr
                /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, man] */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ixs ixsVar = ixs.this;
                    Optional a2 = ixsVar.b.a();
                    ixm ixmVar = (ixm) ixsVar.c;
                    if (!ixmVar.b.get()) {
                        ((lnz) ((lnz) ixm.a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "cancelCurrentPlayback", 162, "AudioTrackUplinkAudioPlayer.java")).s("cancelCurrentPlayback() - playback is not active");
                    } else if (ixmVar.c.getAndSet(true)) {
                        ((lnz) ((lnz) ixm.a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "cancelCurrentPlayback", 167, "AudioTrackUplinkAudioPlayer.java")).s("cancelCurrentPlayback() - playback was already cancelling");
                    } else {
                        ((lnz) ((lnz) ixm.a.d()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/AudioTrackUplinkAudioPlayer", "cancelCurrentPlayback", 171, "AudioTrackUplinkAudioPlayer.java")).s("Cancelling playback");
                    }
                    if (a2.isPresent()) {
                        try {
                            a2.get().get(2000L, TimeUnit.MILLISECONDS);
                        } catch (Exception e) {
                            ((lnz) ((lnz) ((lnz) ixs.a.h()).i(e)).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "shutdown", 93, "UplinkAudioPlaybackManagerImpl.java")).s("Error occurred while waiting on playback future to complete");
                        }
                    }
                    synchronized (ixsVar) {
                        ixsVar.d = Optional.empty();
                    }
                    ((lnz) ((lnz) ixs.a.f()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "shutdown", 100, "UplinkAudioPlaybackManagerImpl.java")).s("shutdown(): completed");
                    return null;
                }
            }));
            this.d = of;
            return of.get();
        }
    }

    public final synchronized void c(ixb ixbVar) {
        if (!h()) {
            if (this.e) {
                ((lnz) ((lnz) a.h()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "start", 50, "UplinkAudioPlaybackManagerImpl.java")).s("start() called but UplinkAudioPlaybackManagerImpl is already running");
                return;
            }
            this.e = true;
            this.c = new ixm(ixbVar);
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "start", 57, "UplinkAudioPlaybackManagerImpl.java")).s("start(): starting uplink audio playback manager");
            return;
        }
        throw new ixq("start() called but UplinkAudioPlaybackManagerImpl is currently shutting down");
    }

    public final synchronized boolean d() {
        if (this.e) {
            if (!h()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized man e(byte[] bArr) {
        g();
        ((lnz) ((lnz) a.e()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "playAudioMessage", 141, "UplinkAudioPlaybackManagerImpl.java")).s("playAudioMessage(): Queueing audio message for uplink playback");
        return this.b.d(new ixp(this.c, null, bArr, null, null, -1));
    }

    public final synchronized man f(File file, nzn nznVar, ixj ixjVar) {
        g();
        ((lnz) ((lnz) a.e()).j("com/google/android/libraries/micore/telephony/common/uplinkaudioplayback/UplinkAudioPlaybackManagerImpl", "playAudioMessage", 124, "UplinkAudioPlaybackManagerImpl.java")).s("playAudioMessage(): Queueing audio message for uplink playback");
        return this.b.d(new ixp(this.c, file, null, nznVar, ixjVar, 5));
    }
}
