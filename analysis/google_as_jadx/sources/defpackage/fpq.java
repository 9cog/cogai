package defpackage;
/* compiled from: PG */
/* renamed from: fpq  reason: default package */
/* loaded from: classes.dex */
public final class fpq extends fpy {
    private volatile transient String f;

    public fpq(int i, int i2, boolean z, int i3) {
        super(i, i2, z, i3);
    }

    @Override // defpackage.fpy
    public final String toString() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    int i = this.b;
                    int i2 = this.c;
                    boolean z = this.d;
                    int i3 = this.e;
                    this.f = "TextSpan{beginChar=" + i + ", endChar=" + i2 + ", isSmartSelection=" + z + ", suggestedPresentationMode=" + i3 + "}";
                    if (this.f == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.f;
    }
}
