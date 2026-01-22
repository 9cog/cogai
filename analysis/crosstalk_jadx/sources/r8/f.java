package r8;

import java.util.concurrent.atomic.AtomicReferenceArray;
import n8.e0;
import n8.h0;
import q7.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f extends e0<f> {

    /* renamed from: i  reason: collision with root package name */
    private final AtomicReferenceArray f15195i;

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
        int i11;
        i11 = e.f15194f;
        this.f15195i = new AtomicReferenceArray(i11);
    }

    @Override // n8.e0
    public int n() {
        int i10;
        i10 = e.f15194f;
        return i10;
    }

    @Override // n8.e0
    public void o(int i10, Throwable th, g gVar) {
        h0 h0Var;
        h0Var = e.f15193e;
        r().set(i10, h0Var);
        p();
    }

    public final AtomicReferenceArray r() {
        return this.f15195i;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f12117g + ", hashCode=" + hashCode() + ']';
    }
}
