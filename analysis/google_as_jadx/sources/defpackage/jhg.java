package defpackage;
/* compiled from: PG */
/* renamed from: jhg  reason: default package */
/* loaded from: classes.dex */
public final class jhg extends RuntimeException {
    public final int a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jhg(int i, String str, Throwable th) {
        super(r4, th);
        String valueOf;
        if (str != null) {
            valueOf = i + ": " + str;
        } else {
            valueOf = String.valueOf(i);
        }
        this.a = i;
    }
}
