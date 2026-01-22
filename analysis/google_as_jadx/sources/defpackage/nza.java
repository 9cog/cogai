package defpackage;
/* compiled from: PG */
/* renamed from: nza  reason: default package */
/* loaded from: classes.dex */
public final class nza {
    public final oyj a;
    public int b;
    public int c;

    public nza(oyj oyjVar, int i) {
        this.a = oyjVar;
        this.b = i;
    }

    public final void a(byte[] bArr, int i, int i2) {
        this.a.G(bArr, i, i2);
        this.b -= i2;
        this.c += i2;
    }
}
