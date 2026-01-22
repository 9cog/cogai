package defpackage;
/* compiled from: PG */
/* renamed from: ceb  reason: default package */
/* loaded from: classes.dex */
public final class ceb extends Exception {
    public final int a;

    public ceb() {
        super("initializeRecognizer(): Session already in progress");
        this.a = 1;
    }

    public ceb(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
