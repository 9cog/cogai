package defpackage;
/* compiled from: PG */
/* renamed from: dzl  reason: default package */
/* loaded from: classes.dex */
public final class dzl extends Exception {
    public final int a;

    public dzl(String str, int i) {
        super(str);
        this.a = i;
    }

    public dzl(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
