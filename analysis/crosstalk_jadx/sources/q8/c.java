package q8;

import kotlin.jvm.internal.l;
import n8.h0;
import o7.r;
import y7.q;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final q<Object, Object, Object, Object> f14077a = a.f14083e;

    /* renamed from: b  reason: collision with root package name */
    private static final h0 f14078b = new h0("STATE_REG");

    /* renamed from: c  reason: collision with root package name */
    private static final h0 f14079c = new h0("STATE_COMPLETED");

    /* renamed from: d  reason: collision with root package name */
    private static final h0 f14080d = new h0("STATE_CANCELLED");

    /* renamed from: e  reason: collision with root package name */
    private static final h0 f14081e = new h0("NO_RESULT");

    /* renamed from: f  reason: collision with root package name */
    private static final h0 f14082f = new h0("PARAM_CLAUSE_0");

    /* loaded from: classes.dex */
    static final class a extends l implements q {

        /* renamed from: e  reason: collision with root package name */
        public static final a f14083e = new a();

        a() {
            super(3);
        }

        @Override // y7.q
        /* renamed from: a */
        public final Void b(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return d.ALREADY_SELECTED;
                    }
                    throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
                }
                return d.CANCELLED;
            }
            return d.REREGISTER;
        }
        return d.SUCCESSFUL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(i8.l<? super r> lVar, y7.l<? super Throwable, r> lVar2) {
        Object d10 = lVar.d(r.f12379a, null, lVar2);
        if (d10 == null) {
            return false;
        }
        lVar.k(d10);
        return true;
    }
}
