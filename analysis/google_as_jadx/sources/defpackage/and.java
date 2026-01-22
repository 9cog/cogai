package defpackage;
/* compiled from: PG */
/* renamed from: and  reason: default package */
/* loaded from: classes.dex */
public final class and extends anf {
    public final int a;

    public and(int i) {
        super(a.ak(i, "dimension in pixel:"));
        this.a = i;
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException("Pixel value must be a positive integer.");
    }
}
