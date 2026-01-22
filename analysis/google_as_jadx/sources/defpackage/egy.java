package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: egy  reason: default package */
/* loaded from: classes.dex */
public final class egy {
    final /* synthetic */ egz a;
    public final mns b;
    private final kzz c;
    private final Long d;

    public egy(egz egzVar, msg msgVar, Long l) {
        this.a = egzVar;
        this.c = kzz.b(egzVar.c);
        mns createBuilder = bgr.a.createBuilder();
        this.b = createBuilder;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgr bgrVar = (bgr) mnzVar;
        bgrVar.c = msgVar.X;
        bgrVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bgr bgrVar2 = (bgr) createBuilder.b;
        bgrVar2.b |= 4;
        bgrVar2.e = 1;
        this.d = l;
    }

    public final void a() {
        f(7);
    }

    public final void b() {
        f(6);
    }

    public final void c() {
        f(3);
    }

    public final void d() {
        f(4);
    }

    public final void e() {
        f(2);
    }

    public final void f(int i) {
        long a;
        mns mnsVar = this.b;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        bgr bgrVar = (bgr) mnsVar.b;
        bgr bgrVar2 = bgr.a;
        bgrVar.d = i - 1;
        bgrVar.b |= 2;
        Long l = this.d;
        if (l != null) {
            a = l.longValue();
        } else {
            a = this.c.a(TimeUnit.MILLISECONDS);
        }
        egq egqVar = this.a.e;
        long a2 = egqVar.a(egqVar.b(a));
        mns mnsVar2 = this.b;
        if (!mnsVar2.b.isMutable()) {
            mnsVar2.o();
        }
        bgr bgrVar3 = (bgr) mnsVar2.b;
        bgrVar3.b |= 8;
        bgrVar3.f = a2;
        this.a.d.execute(new Runnable() { // from class: egx
            @Override // java.lang.Runnable
            public final void run() {
                egy egyVar = egy.this;
                try {
                    egyVar.a.b.u((bgr) egyVar.b.m());
                } catch (Throwable th) {
                    ((lpe) ((lpe) ((lpe) ((lpe) egz.a.g()).i(th)).g(10, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/common/logging/OperationLogger$StartedOperation", "writeAtom", 190, "OperationLogger.java")).s("Uncaught exception when logging to statsd");
                }
            }
        });
    }

    public final String toString() {
        String str;
        msg b = msg.b(((bgr) this.b.b).c);
        if (b == null) {
            b = msg.OPERATION_UNKNOWN;
        }
        String name = b.name();
        kzz kzzVar = this.c;
        bgr bgrVar = (bgr) this.b.b;
        int D = dor.D(bgrVar.d);
        if (D != 0) {
            switch (D) {
                case 1:
                    break;
                case 2:
                    str = "STATUS_SUCCEEDED";
                    break;
                case 3:
                    str = "STATUS_FAILED";
                    break;
                case 4:
                    str = "FAILED_VALIDATION";
                    break;
                case Barcode.PRODUCT /* 5 */:
                    str = "FAILED_DEPENDENCY";
                    break;
                case Barcode.SMS /* 6 */:
                    str = "FAILED_INTERNAL";
                    break;
                case Barcode.TEXT /* 7 */:
                    str = "DUPLICATE";
                    break;
                default:
                    str = "TIMEOUT";
                    break;
            }
            return String.format("StartedOperation{OpType=%s, Elapsed=%s, LastStatus=%s, LastCount=%s}", name, kzzVar, str, Integer.valueOf(bgrVar.e));
        }
        str = "STATUS_UNKNOWN";
        return String.format("StartedOperation{OpType=%s, Elapsed=%s, LastStatus=%s, LastCount=%s}", name, kzzVar, str, Integer.valueOf(bgrVar.e));
    }
}
