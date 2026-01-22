package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ich  reason: default package */
/* loaded from: classes.dex */
public final class ich implements ned {
    private final obt a;
    private final obt b;
    private final obt c;
    private final obt d;
    private final obt e;

    public ich(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5) {
        this.a = obtVar;
        this.b = obtVar2;
        this.c = obtVar3;
        this.d = obtVar4;
        this.e = obtVar5;
    }

    @Override // defpackage.obt, defpackage.obs
    /* renamed from: b */
    public final icg a() {
        Context a = ((icp) this.a).a();
        hfc hfcVar = (hfc) this.b.a();
        hgz hgzVar = (hgz) this.c.a();
        return new icg(a, (kzi) this.d.a(), (Executor) this.e.a());
    }
}
