package defpackage;
/* compiled from: PG */
/* renamed from: mec  reason: default package */
/* loaded from: classes.dex */
final class mec extends mdo {
    private final Throwable a;

    public mec() {
        throw null;
    }

    @Override // defpackage.mdk
    public final /* synthetic */ mdl a(mdl mdlVar) {
        nqj nqjVar = new nqj();
        nqjVar.b = this.a;
        nqjVar.c("Unexpected ServerToClientErrorEvent in state %s", ((mdp) mdlVar).c());
        nqjVar.c = lwf.SERVER_STREAM_UNEXPECTED_ERROR;
        throw new mel(nqjVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mec) {
            return this.a.equals(((mec) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "ServerToClientErrorEvent{throwable=" + obj + "}";
    }

    public mec(Throwable th) {
        this.a = th;
    }
}
