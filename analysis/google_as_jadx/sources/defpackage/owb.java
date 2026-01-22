package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owb  reason: default package */
/* loaded from: classes.dex */
public final class owb implements ofi {
    final /* synthetic */ owj a;
    private final owm b;

    public owb(owj owjVar, owm owmVar) {
        this.a = owjVar;
        this.b = owmVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        ovo ovoVar = ovo.c;
        ovo ovoVar2 = ovo.c;
        try {
            try {
            } catch (IOException e) {
                ovo ovoVar3 = ovo.b;
                this.a.c(ovoVar3, ovoVar3, e);
            }
            if (this.b.a(true, this)) {
                do {
                } while (this.b.a(false, this));
                this.a.c(ovo.a, ovo.i, null);
                oty.q(this.b);
                return ocn.a;
            }
            throw new IOException("Required SETTINGS preface not received");
        } catch (Throwable th) {
            this.a.c(ovoVar, ovoVar2, null);
            oty.q(this.b);
            throw th;
        }
    }
}
