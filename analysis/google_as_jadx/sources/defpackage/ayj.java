package defpackage;
/* compiled from: PG */
/* renamed from: ayj  reason: default package */
/* loaded from: classes.dex */
public final class ayj implements Runnable {
    private final ayk a;
    private final awe b;

    public ayj(ayk aykVar, awe aweVar) {
        this.a = aykVar;
        this.b = aweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.c) {
            if (((ayj) this.a.a.remove(this.b)) != null) {
                ayi ayiVar = (ayi) this.a.b.remove(this.b);
                if (ayiVar != null) {
                    ayiVar.b(this.b);
                }
            } else {
                apt.b();
                String.format("Timer with %s is already marked as complete.", this.b);
            }
        }
    }
}
