package r8;

import n8.h0;
import n8.k0;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final int f15189a;

    /* renamed from: b  reason: collision with root package name */
    private static final h0 f15190b;

    /* renamed from: c  reason: collision with root package name */
    private static final h0 f15191c;

    /* renamed from: d  reason: collision with root package name */
    private static final h0 f15192d;

    /* renamed from: e  reason: collision with root package name */
    private static final h0 f15193e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f15194f;

    static {
        int e10;
        int e11;
        e10 = k0.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        f15189a = e10;
        f15190b = new h0("PERMIT");
        f15191c = new h0("TAKEN");
        f15192d = new h0("BROKEN");
        f15193e = new h0("CANCELLED");
        e11 = k0.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
        f15194f = e11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f h(long j10, f fVar) {
        return new f(j10, fVar, 0);
    }
}
