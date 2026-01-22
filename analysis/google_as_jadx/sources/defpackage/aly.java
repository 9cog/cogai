package defpackage;
/* compiled from: PG */
/* renamed from: aly  reason: default package */
/* loaded from: classes.dex */
public final class aly {
    public final int a;

    public aly() {
        int i = ame.a;
        this.a = ame.a();
    }

    public final void a(int i) {
        if (this.a >= i) {
            return;
        }
        throw new UnsupportedOperationException("This API requires extension version " + i + ", but the device is on " + this.a);
    }
}
