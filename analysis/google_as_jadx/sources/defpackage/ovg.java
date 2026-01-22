package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ovg  reason: default package */
/* loaded from: classes.dex */
abstract class ovg implements ozi {
    public boolean a;
    final /* synthetic */ ovm b;
    private final oyp c;

    public ovg(ovm ovmVar) {
        this.b = ovmVar;
        this.c = new oyp(ovmVar.c.a());
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.c;
    }

    @Override // defpackage.ozi
    public long b(oyj oyjVar, long j) {
        try {
            return this.b.c.b(oyjVar, j);
        } catch (IOException e) {
            this.b.b.e();
            this.c();
            throw e;
        }
    }

    public final void c() {
        int i = this.b.e;
        if (i == 6) {
            return;
        }
        if (i == 5) {
            ovm.l(this.c);
            this.b.e = 6;
            return;
        }
        throw new IllegalStateException(a.ak(i, "state: "));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d() {
        this.a = true;
    }
}
