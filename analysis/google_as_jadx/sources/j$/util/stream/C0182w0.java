package j$.util.stream;

import java.util.function.Supplier;
/* renamed from: j$.util.stream.w0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0182w0 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0 b;

    public /* synthetic */ C0182w0(C0 c0, int i) {
        this.a = i;
        this.b = c0;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return new B0(this.b);
            default:
                return new B0(this.b);
        }
    }
}
