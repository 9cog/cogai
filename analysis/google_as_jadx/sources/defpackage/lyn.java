package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lyn  reason: default package */
/* loaded from: classes.dex */
public final class lyn {
    static final lyn a = new lyn(null);
    volatile lyn next;
    volatile Thread thread;

    public lyn(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(lyn lynVar) {
        lyo.j.c(this, lynVar);
    }

    public lyn() {
        lyo.j.d(this, Thread.currentThread());
    }
}
