package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: idc  reason: default package */
/* loaded from: classes.dex */
public final class idc implements ned {
    private final obt a;
    private final obt b;
    private final obt c;
    private final obt d;
    private final obt e;

    public idc(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5) {
        this.a = obtVar;
        this.b = obtVar2;
        this.c = obtVar3;
        this.d = obtVar4;
        this.e = obtVar5;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        ((icp) this.a).a();
        hfc hfcVar = (hfc) this.b.a();
        hgz hgzVar = (hgz) this.c.a();
        return new ibf((kas) this.d.a(), (Executor) this.e.a());
    }
}
