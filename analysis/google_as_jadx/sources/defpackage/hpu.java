package defpackage;
/* compiled from: PG */
/* renamed from: hpu  reason: default package */
/* loaded from: classes.dex */
public final class hpu implements maa {
    final /* synthetic */ hpv a;

    public hpu(hpv hpvVar) {
        this.a = hpvVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) hpv.a.f()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher$1", "onFailure", 127, "SodaAudioPusher.java")).v("Failed with: %s", th.getMessage());
        this.a.f.n(th);
        this.a.a();
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r2 = (Void) obj;
        this.a.f.d(null);
        this.a.a();
    }
}
