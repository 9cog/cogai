package k8;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import n8.h0;
import n8.k0;
import o7.r;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final i<Object> f11393a = new i<>(-1, null, null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f11394b;

    /* renamed from: c  reason: collision with root package name */
    private static final int f11395c;

    /* renamed from: d  reason: collision with root package name */
    public static final h0 f11396d;

    /* renamed from: e  reason: collision with root package name */
    private static final h0 f11397e;

    /* renamed from: f  reason: collision with root package name */
    private static final h0 f11398f;

    /* renamed from: g  reason: collision with root package name */
    private static final h0 f11399g;

    /* renamed from: h  reason: collision with root package name */
    private static final h0 f11400h;

    /* renamed from: i  reason: collision with root package name */
    private static final h0 f11401i;

    /* renamed from: j  reason: collision with root package name */
    private static final h0 f11402j;

    /* renamed from: k  reason: collision with root package name */
    private static final h0 f11403k;

    /* renamed from: l  reason: collision with root package name */
    private static final h0 f11404l;

    /* renamed from: m  reason: collision with root package name */
    private static final h0 f11405m;

    /* renamed from: n  reason: collision with root package name */
    private static final h0 f11406n;

    /* renamed from: o  reason: collision with root package name */
    private static final h0 f11407o;

    /* renamed from: p  reason: collision with root package name */
    private static final h0 f11408p;

    /* renamed from: q  reason: collision with root package name */
    private static final h0 f11409q;

    /* renamed from: r  reason: collision with root package name */
    private static final h0 f11410r;

    /* renamed from: s  reason: collision with root package name */
    private static final h0 f11411s;

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* loaded from: classes.dex */
    /* synthetic */ class a<E> extends kotlin.jvm.internal.j implements y7.p<Long, i<E>, i<E>> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f11412e = new a();

        a() {
            super(2, c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final i<E> d(long j10, i<E> iVar) {
            return c.x(j10, iVar);
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Object invoke(Long l10, Object obj) {
            return d(l10.longValue(), (i) obj);
        }
    }

    static {
        int e10;
        int e11;
        e10 = k0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        f11394b = e10;
        e11 = k0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", ModuleDescriptor.MODULE_VERSION, 0, 0, 12, null);
        f11395c = e11;
        f11396d = new h0("BUFFERED");
        f11397e = new h0("SHOULD_BUFFER");
        f11398f = new h0("S_RESUMING_BY_RCV");
        f11399g = new h0("RESUMING_BY_EB");
        f11400h = new h0("POISONED");
        f11401i = new h0("DONE_RCV");
        f11402j = new h0("INTERRUPTED_SEND");
        f11403k = new h0("INTERRUPTED_RCV");
        f11404l = new h0("CHANNEL_CLOSED");
        f11405m = new h0("SUSPEND");
        f11406n = new h0("SUSPEND_NO_WAITER");
        f11407o = new h0("FAILED");
        f11408p = new h0("NO_RECEIVE_RESULT");
        f11409q = new h0("CLOSE_HANDLER_CLOSED");
        f11410r = new h0("CLOSE_HANDLER_INVOKED");
        f11411s = new h0("NO_CLOSE_CAUSE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 != 0) {
            if (i10 != Integer.MAX_VALUE) {
                return i10;
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean B(i8.l<? super T> lVar, T t9, y7.l<? super Throwable, r> lVar2) {
        Object d10 = lVar.d(t9, null, lVar2);
        if (d10 != null) {
            lVar.k(d10);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean C(i8.l lVar, Object obj, y7.l lVar2, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar2 = null;
        }
        return B(lVar, obj, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z9) {
        return (z9 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (i10 << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> i<E> x(long j10, i<E> iVar) {
        return new i<>(j10, iVar, iVar.u(), 0);
    }

    public static final <E> f8.e<i<E>> y() {
        return a.f11412e;
    }

    public static final h0 z() {
        return f11404l;
    }
}
