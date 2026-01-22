package defpackage;

import android.media.AudioTrack;
/* compiled from: PG */
/* renamed from: iwv  reason: default package */
/* loaded from: classes.dex */
public final class iwv implements ixa {
    public final AudioTrack a;

    public iwv(AudioTrack audioTrack) {
        this.a = audioTrack;
    }

    @Override // defpackage.ixa
    public final int a() {
        return this.a.getPlayState();
    }

    @Override // defpackage.ixa
    public final void b() {
        this.a.flush();
    }

    @Override // defpackage.ixa
    public final void c() {
        this.a.play();
    }

    @Override // defpackage.ixa
    public final void d() {
        this.a.release();
    }

    @Override // defpackage.ixa
    public final void e() {
        this.a.stop();
    }

    @Override // defpackage.ixa
    public final int f(byte[] bArr, int i, int i2) {
        return this.a.write(bArr, i, i2, 0);
    }
}
