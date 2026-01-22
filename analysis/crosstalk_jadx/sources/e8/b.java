package e8;

import java.util.NoSuchElementException;
import p7.a0;
/* loaded from: classes.dex */
public final class b extends a0 {

    /* renamed from: e  reason: collision with root package name */
    private final int f8554e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8555f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8556g;

    /* renamed from: h  reason: collision with root package name */
    private int f8557h;

    public b(int i10, int i11, int i12) {
        this.f8554e = i12;
        this.f8555f = i11;
        boolean z9 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z9 = false;
        }
        this.f8556g = z9;
        this.f8557h = z9 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8556g;
    }

    @Override // p7.a0
    public int nextInt() {
        int i10 = this.f8557h;
        if (i10 != this.f8555f) {
            this.f8557h = this.f8554e + i10;
        } else if (!this.f8556g) {
            throw new NoSuchElementException();
        } else {
            this.f8556g = false;
        }
        return i10;
    }
}
