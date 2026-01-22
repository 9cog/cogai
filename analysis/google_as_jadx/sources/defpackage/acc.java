package defpackage;
/* compiled from: PG */
/* renamed from: acc  reason: default package */
/* loaded from: classes.dex */
public final class acc implements Runnable {
    private final aax a;
    private boolean b;
    private final aaz c;

    public acc(aaz aazVar, aax aaxVar) {
        ogo.e(aaxVar, "event");
        this.c = aazVar;
        this.a = aaxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b) {
            this.c.b(this.a);
            this.b = true;
        }
    }
}
