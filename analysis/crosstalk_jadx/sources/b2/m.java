package b2;

import java.util.Objects;
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final n[] f5516a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5517b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5518c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5519d;

    public m(String str, n[] nVarArr) {
        this.f5517b = str;
        this.f5518c = null;
        this.f5516a = nVarArr;
        this.f5519d = 0;
    }

    public m(byte[] bArr, n[] nVarArr) {
        Objects.requireNonNull(bArr);
        this.f5518c = bArr;
        this.f5517b = null;
        this.f5516a = nVarArr;
        this.f5519d = 1;
    }

    private void a(int i10) {
        if (i10 == this.f5519d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + f(this.f5519d) + " expected, but got " + f(i10));
    }

    private String f(int i10) {
        return i10 != 0 ? i10 != 1 ? "Unknown" : "ArrayBuffer" : "String";
    }

    public byte[] b() {
        a(1);
        Objects.requireNonNull(this.f5518c);
        return this.f5518c;
    }

    public String c() {
        a(0);
        return this.f5517b;
    }

    public n[] d() {
        return this.f5516a;
    }

    public int e() {
        return this.f5519d;
    }
}
