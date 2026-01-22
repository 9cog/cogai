package j1;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected int f10817a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f10818b;

    /* renamed from: c  reason: collision with root package name */
    private int f10819c;

    /* renamed from: d  reason: collision with root package name */
    private int f10820d;

    /* renamed from: e  reason: collision with root package name */
    d f10821e = d.a();

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(int i10) {
        return i10 + this.f10818b.getInt(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b(int i10) {
        if (i10 < this.f10820d) {
            return this.f10818b.getShort(this.f10819c + i10);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i10, ByteBuffer byteBuffer) {
        short s9;
        this.f10818b = byteBuffer;
        if (byteBuffer != null) {
            this.f10817a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f10819c = i11;
            s9 = this.f10818b.getShort(i11);
        } else {
            s9 = 0;
            this.f10817a = 0;
            this.f10819c = 0;
        }
        this.f10820d = s9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d(int i10) {
        int i11 = i10 + this.f10817a;
        return i11 + this.f10818b.getInt(i11) + 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(int i10) {
        int i11 = i10 + this.f10817a;
        return this.f10818b.getInt(i11 + this.f10818b.getInt(i11));
    }
}
