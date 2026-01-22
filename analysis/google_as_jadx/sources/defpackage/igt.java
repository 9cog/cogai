package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: igt  reason: default package */
/* loaded from: classes.dex */
public final class igt implements igh {
    final /* synthetic */ kzi a;
    final /* synthetic */ Context b;

    public igt(kzi kziVar, Context context) {
        this.a = kziVar;
        this.b = context;
    }

    @Override // defpackage.igh
    public final void a(String str, int i) {
        if (i == 1) {
            hfc.n(this.b, (Class) this.a.b(), str);
        }
    }

    @Override // defpackage.igh
    public final void b(String str, int i) {
        if (i == 0) {
            hfc.o(this.b, (Class) this.a.b(), str);
        }
    }
}
