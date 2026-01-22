package defpackage;
/* compiled from: PG */
/* renamed from: mae  reason: default package */
/* loaded from: classes.dex */
public final class mae extends lyj implements Runnable {
    private man a;

    public mae(man manVar) {
        this.a = manVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        man manVar = this.a;
        if (manVar != null) {
            return bfn.c(manVar, "delegate=[", "]");
        }
        return null;
    }

    @Override // defpackage.lyo
    protected final void b() {
        this.a = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        man manVar = this.a;
        if (manVar != null) {
            p(manVar);
        }
    }
}
