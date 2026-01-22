package defpackage;
/* compiled from: PG */
/* renamed from: cdn  reason: default package */
/* loaded from: classes.dex */
public final class cdn extends Exception {
    public final int a;

    public cdn() {
        super("emotion session already in progress");
        this.a = 1;
    }

    public cdn(Throwable th) {
        super("Unexpected error", th);
        this.a = 5;
    }

    public cdn(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
