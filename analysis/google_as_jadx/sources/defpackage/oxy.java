package defpackage;

import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oxy  reason: default package */
/* loaded from: classes.dex */
public abstract class oxy extends otq {
    ozk c;
    long d;
    OutputStream e;
    boolean f;

    @Override // defpackage.otq
    public long a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(oyk oykVar, long j) {
        this.c = oykVar.a();
        this.d = j;
        this.e = new oxx(this, j, oykVar);
    }

    public otp d(otp otpVar) {
        return otpVar;
    }
}
