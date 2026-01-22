package defpackage;

import android.os.CountDownTimer;
/* compiled from: PG */
/* renamed from: kci  reason: default package */
/* loaded from: classes.dex */
final class kci extends CountDownTimer {
    final /* synthetic */ mvj a;
    final /* synthetic */ kcj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kci(kcj kcjVar, long j, mvj mvjVar) {
        super(j, 100L);
        this.a = mvjVar;
        this.b = kcjVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        kcj kcjVar = this.b;
        kcjVar.f.b(kcjVar.b(this.a));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
