package defpackage;
/* compiled from: PG */
/* renamed from: med  reason: default package */
/* loaded from: classes.dex */
final class med extends mdo {
    @Override // defpackage.mdk
    public final /* synthetic */ mdl a(mdl mdlVar) {
        nqj nqjVar = new nqj();
        nqjVar.c("Unexpected ServerToClientHalfCloseEvent in state %s", ((mdp) mdlVar).c());
        nqjVar.c = lwf.SERVER_STREAM_UNEXPECTED_HALF_CLOSE;
        throw new mel(nqjVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this || (obj instanceof med)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 1;
    }

    public final String toString() {
        return "ServerToClientHalfCloseEvent{}";
    }
}
