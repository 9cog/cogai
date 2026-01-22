package defpackage;
/* compiled from: PG */
/* renamed from: ixq  reason: default package */
/* loaded from: classes.dex */
public final class ixq extends Exception {
    public ixq(String str) {
        super(str);
    }

    public ixq(Throwable th, byte[] bArr) {
        super("Failed to retrieve audio duration from metadata", th);
    }

    public ixq(Throwable th) {
        super(th);
    }
}
