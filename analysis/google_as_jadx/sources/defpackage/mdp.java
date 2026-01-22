package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mdp  reason: default package */
/* loaded from: classes.dex */
public abstract class mdp implements mdl {
    kzz a;
    final /* synthetic */ mei b;

    public mdp(mei meiVar) {
        this.b = meiVar;
    }

    @Override // defpackage.mdl
    public /* bridge */ /* synthetic */ mdl a() {
        throw null;
    }

    @Override // defpackage.mdl
    public final void d() {
        kzz kzzVar = this.a;
        mns createBuilder = lwk.a.createBuilder();
        mns createBuilder2 = lwe.a.createBuilder();
        mns createBuilder3 = lwd.a.createBuilder();
        lwb e = e();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        lwd lwdVar = (lwd) createBuilder3.b;
        lwdVar.c = e.k;
        lwdVar.b |= 1;
        long a = kzzVar.a(TimeUnit.MILLISECONDS);
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        lwd lwdVar2 = (lwd) createBuilder3.b;
        lwdVar2.b |= 2;
        lwdVar2.d = a;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwe lweVar = (lwe) createBuilder2.b;
        lwd lwdVar3 = (lwd) createBuilder3.m();
        lwdVar3.getClass();
        lweVar.c = lwdVar3;
        lweVar.b = 2;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mei meiVar = this.b;
        lwk lwkVar = (lwk) createBuilder.b;
        lwe lweVar2 = (lwe) createBuilder2.m();
        lweVar2.getClass();
        lwkVar.d = lweVar2;
        lwkVar.c = 8;
        meiVar.h(createBuilder);
        this.b.e();
    }

    public abstract lwb e();

    @Override // defpackage.mdl
    /* renamed from: f */
    public mdp b(Throwable th) {
        mel melVar;
        Object[] objArr = {th, c()};
        iht ihtVar = this.b.j;
        ihtVar.g(Level.INFO, ihtVar.a, th, "PirDownloadTask: Exception %s in state %s", objArr);
        if (th instanceof mel) {
            melVar = (mel) th;
        } else {
            nqj nqjVar = new nqj();
            nqjVar.b = th;
            nqjVar.a = "Internal error.";
            nqjVar.c = lwf.INTERNAL_ERROR;
            melVar = new mel(nqjVar);
        }
        mei meiVar = this.b;
        mns createBuilder = lwk.a.createBuilder();
        mns createBuilder2 = lwi.a.createBuilder();
        mns createBuilder3 = lwg.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        lwf lwfVar = melVar.a;
        mnz mnzVar = createBuilder3.b;
        lwg lwgVar = (lwg) mnzVar;
        lwgVar.d = lwfVar.x;
        lwgVar.b |= 2;
        lwb e = e();
        if (!mnzVar.isMutable()) {
            createBuilder3.o();
        }
        lwg lwgVar2 = (lwg) createBuilder3.b;
        lwgVar2.c = e.k;
        lwgVar2.b |= 1;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwi lwiVar = (lwi) createBuilder2.b;
        lwg lwgVar3 = (lwg) createBuilder3.m();
        lwgVar3.getClass();
        lwiVar.c = lwgVar3;
        lwiVar.b = 2;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwk lwkVar = (lwk) createBuilder.b;
        lwi lwiVar2 = (lwi) createBuilder2.m();
        lwiVar2.getClass();
        lwkVar.d = lwiVar2;
        lwkVar.c = 7;
        meiVar.h(createBuilder);
        return new mdy(this.b, melVar);
    }

    public mdp g(mgk mgkVar) {
        nqj nqjVar = new nqj();
        nqjVar.c("Unexpected GetChunksResponse message in state %s", c());
        nqjVar.c = lwf.UNEXPECTED_GET_CHUNKS_RESPONSE;
        throw new mel(nqjVar);
    }

    public mdp h(mgq mgqVar) {
        nqj nqjVar = new nqj();
        nqjVar.c("Unexpected SelectDatabaseResponse message in state %s", c());
        nqjVar.c = lwf.UNEXPECTED_SELECT_DATABASE_RESPONSE;
        throw new mel(nqjVar);
    }

    public mdp i(mgt mgtVar) {
        nqj nqjVar = new nqj();
        nqjVar.c("Unexpected SelectFileResponse message in state %s", c());
        nqjVar.c = lwf.UNEXPECTED_SELECT_FILE_RESPONSE;
        throw new mel(nqjVar);
    }

    public final void j() {
        this.b.j.b("PirDownloadTask: Entering state %s", c());
        mns createBuilder = lwk.a.createBuilder();
        mns createBuilder2 = lwe.a.createBuilder();
        mns createBuilder3 = lwc.a.createBuilder();
        lwb e = e();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        lwc lwcVar = (lwc) createBuilder3.b;
        lwcVar.c = e.k;
        lwcVar.b |= 1;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwe lweVar = (lwe) createBuilder2.b;
        lwc lwcVar2 = (lwc) createBuilder3.m();
        lwcVar2.getClass();
        lweVar.c = lwcVar2;
        lweVar.b = 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mei meiVar = this.b;
        lwk lwkVar = (lwk) createBuilder.b;
        lwe lweVar2 = (lwe) createBuilder2.m();
        lweVar2.getClass();
        lwkVar.d = lweVar2;
        lwkVar.c = 8;
        meiVar.h(createBuilder);
        this.a = kzz.b(this.b.b);
        this.b.e();
    }

    public mdp k() {
        nqj nqjVar = new nqj();
        nqjVar.c("Unexpected Run Event in state %s", c());
        nqjVar.c = lwf.UNEXPECTED_RUN_EVENT;
        throw new mel(nqjVar);
    }
}
