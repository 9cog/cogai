package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
/* compiled from: PG */
/* renamed from: hps  reason: default package */
/* loaded from: classes.dex */
public final class hps implements maa {
    private final /* synthetic */ int a;

    public hps(int i) {
        this.a = i;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.a != 0) {
            ((lnz) ((lnz) ((lnz) Soda.a.g()).i(th)).j("com/google/android/libraries/assistant/soda/Soda$1", "onFailure", 398, "Soda.java")).s("Error setting up data provider.");
        } else {
            ((lnz) ((lnz) ((lnz) Soda.a.g()).i(th)).j("com/google/android/libraries/assistant/soda/Soda$2", "onFailure", 1157, "Soda.java")).s("Error tearing down data provider.");
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        if (this.a != 0) {
            ((lnz) ((lnz) Soda.a.f()).j("com/google/android/libraries/assistant/soda/Soda$1", "onSuccess", 393, "Soda.java")).s("Successfully set up data provider.");
        } else {
            ((lnz) ((lnz) Soda.a.f()).j("com/google/android/libraries/assistant/soda/Soda$2", "onSuccess", 1152, "Soda.java")).s("Successfully tore down data provider.");
        }
    }
}
