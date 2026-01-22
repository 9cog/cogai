package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mdr  reason: default package */
/* loaded from: classes.dex */
public final class mdr extends mdo {
    @Override // defpackage.mdk
    public final /* synthetic */ mdl a(mdl mdlVar) {
        nqj nqjVar = new nqj();
        nqjVar.a = "Download task was cancelled.";
        nqjVar.c = lwf.CANCELLED;
        throw new mel(nqjVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this || (obj instanceof mdr)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 1;
    }

    public final String toString() {
        return "CancelEvent{}";
    }
}
