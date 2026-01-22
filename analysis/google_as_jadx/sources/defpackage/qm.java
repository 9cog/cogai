package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: qm  reason: default package */
/* loaded from: classes.dex */
public final class qm {
    static final qm a = new qm(null);
    volatile qm next;
    volatile Thread thread;

    public qm(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(qm qmVar) {
        qn.b.a(this, qmVar);
    }

    public qm() {
        qn.b.b(this, Thread.currentThread());
    }
}
