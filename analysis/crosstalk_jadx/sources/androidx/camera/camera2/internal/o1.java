package androidx.camera.camera2.internal;

import androidx.camera.core.impl.h0;
import androidx.lifecycle.LiveData;
import java.util.Objects;
import x.r;
/* loaded from: classes.dex */
class o1 {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.m0 f1955a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.r<x.r> f1956b;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1957a;

        static {
            int[] iArr = new int[h0.a.values().length];
            f1957a = iArr;
            try {
                iArr[h0.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1957a[h0.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1957a[h0.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1957a[h0.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1957a[h0.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1957a[h0.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1957a[h0.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1957a[h0.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o1(androidx.camera.core.impl.m0 m0Var) {
        this.f1955a = m0Var;
        androidx.lifecycle.r<x.r> rVar = new androidx.lifecycle.r<>();
        this.f1956b = rVar;
        rVar.l(x.r.a(r.b.CLOSED));
    }

    private x.r b() {
        return x.r.a(this.f1955a.c() ? r.b.OPENING : r.b.PENDING_OPEN);
    }

    public LiveData<x.r> a() {
        return this.f1956b;
    }

    public void c(h0.a aVar, r.a aVar2) {
        x.r b10;
        r.b bVar;
        switch (a.f1957a[aVar.ordinal()]) {
            case 1:
                b10 = b();
                break;
            case 2:
                bVar = r.b.OPENING;
                b10 = x.r.b(bVar, aVar2);
                break;
            case 3:
            case 4:
                bVar = r.b.OPEN;
                b10 = x.r.b(bVar, aVar2);
                break;
            case 5:
            case 6:
                bVar = r.b.CLOSING;
                b10 = x.r.b(bVar, aVar2);
                break;
            case 7:
            case 8:
                bVar = r.b.CLOSED;
                b10 = x.r.b(bVar, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        x.r0.a("CameraStateMachine", "New public camera state " + b10 + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f1956b.e(), b10)) {
            return;
        }
        x.r0.a("CameraStateMachine", "Publishing new public camera state " + b10);
        this.f1956b.l(b10);
    }
}
