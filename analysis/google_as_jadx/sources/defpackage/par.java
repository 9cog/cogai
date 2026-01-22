package defpackage;

import android.animation.ValueAnimator;
import j$.util.DesugarCollections;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.tensorflow.lite.InterpreterFactoryImpl;
import org.tensorflow.lite.TensorFlowLite;
/* compiled from: PG */
/* renamed from: par  reason: default package */
/* loaded from: classes.dex */
public final class par {
    public final Object a;
    public final Object b;

    public par(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    private static String r(oyj oyjVar) {
        long j = oyjVar.b;
        if (j <= 64) {
            return oyjVar.r().d();
        }
        return oyjVar.s((int) Math.min(j, 64L)).d().concat("...");
    }

    public final boolean a() {
        return ((Logger) this.b).isLoggable((Level) this.a);
    }

    public final void b(int i, int i2, oyj oyjVar, int i3, boolean z) {
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            String r = r(oyjVar);
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logData", h + " DATA: streamId=" + i2 + " endStream=" + z + " length=" + i3 + " bytes=" + r);
        }
    }

    public final void c(int i, int i2, nzw nzwVar, oym oymVar) {
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            String valueOf = String.valueOf(nzwVar);
            int b = oymVar.b();
            oyj oyjVar = new oyj();
            oyjVar.E(oymVar);
            String r = r(oyjVar);
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logGoAway", h + " GO_AWAY: lastStreamId=" + i2 + " errorCode=" + valueOf + " length=" + b + " bytes=" + r);
        }
    }

    public final void d(int i, long j) {
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logPing", h + " PING: ack=false bytes=" + j);
        }
    }

    public final void e(int i, int i2, nzw nzwVar) {
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            String valueOf = String.valueOf(nzwVar);
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logRstStream", h + " RST_STREAM: streamId=" + i2 + " errorCode=" + valueOf);
        }
    }

    public final void f(int i, int i2, long j) {
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logWindowsUpdate", h + " WINDOW_UPDATE: streamId=" + i2 + " windowSizeIncrement=" + j);
        }
    }

    public final void g(int i, out outVar) {
        nyv[] values;
        if (a()) {
            Object obj = this.b;
            Object obj2 = this.a;
            String h = nxl.h(i);
            EnumMap enumMap = new EnumMap(nyv.class);
            for (nyv nyvVar : nyv.values()) {
                int i2 = nyvVar.g;
                if (outVar.e(i2)) {
                    enumMap.put((EnumMap) nyvVar, (nyv) Integer.valueOf(outVar.c(i2)));
                }
            }
            Logger logger = (Logger) obj;
            logger.logp((Level) obj2, "io.grpc.okhttp.OkHttpFrameLogger", "logSettings", h + " SETTINGS: ack=false settings=" + enumMap.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.ScheduledFuture, java.lang.Object] */
    public final void h() {
        ((nkk) this.b).b = true;
        this.a.cancel(false);
    }

    public final boolean i() {
        nkk nkkVar = (nkk) this.b;
        if (!nkkVar.c && !nkkVar.b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    public final void j(njc njcVar) {
        this.a.add(njcVar);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final acg k(acg acgVar) {
        ogl.X(acgVar);
        return new ncy(this.a, acgVar, (bpd) this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.concurrent.ScheduledExecutorService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final nfx l(njk njkVar) {
        nng nngVar = new nng();
        boolean z = true;
        nngVar.c = true;
        ntm ntmVar = nngVar.a;
        SocketAddress socketAddress = ntmVar.l;
        if (socketAddress != null) {
            z = false;
        }
        hgz.aq(z, "directServerAddress is set (%s), which forbids the use of NameResolverFactory", socketAddress);
        if (njkVar != null) {
            njm njmVar = new njm();
            njmVar.e(njkVar);
            ntmVar.i = njmVar;
        } else {
            ntmVar.i = njm.b();
        }
        ?? r6 = this.b;
        a.x(r6, "scheduledExecutorService");
        nngVar.b = r6;
        nngVar.a.c(this.b);
        nngVar.a.d(this.a);
        return nngVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r2.d != r8) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
        r2.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        r1 = defpackage.a.s(r2.b, defpackage.kxm.NEW, defpackage.kxm.ENQUEUED);
        r2.a.d(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        if (r1 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        ((java.util.concurrent.atomic.AtomicInteger) r7.a).addAndGet(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r2.d != r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
        r2.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006a, code lost:
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0070, code lost:
        r2.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0072, code lost:
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Thread thread) {
        kxn kxnVar;
        int i;
        while (true) {
            try {
                synchronized (this.b) {
                    try {
                        kxnVar = (kxn) ((ArrayDeque) this.b).peek();
                        if (kxnVar == null) {
                            return;
                        }
                        try {
                            boolean z = true;
                            if (kxnVar.b.get() != kxm.EARLY_COMPLETED) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            if (o(i)) {
                                kxnVar.d = thread;
                                if (kxnVar != ((ArrayDeque) this.b).poll()) {
                                    z = false;
                                }
                                hgz.am(z);
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        kxnVar = null;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                th = th3;
                kxnVar = null;
            }
        }
    }

    public final void n(int i, kxo kxoVar) {
        ((AtomicInteger) this.a).addAndGet(i);
        Thread currentThread = Thread.currentThread();
        if (kxoVar.d == currentThread) {
            return;
        }
        m(currentThread);
    }

    public final boolean o(int i) {
        int i2;
        if (i == 0) {
            return true;
        }
        do {
            i2 = ((AtomicInteger) this.a).get();
            if (i2 <= 0) {
                break;
            }
        } while (!((AtomicInteger) this.a).compareAndSet(i2, i2 - 1));
        if (i2 > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kwl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [obt, java.lang.Object] */
    public final kvz p(String str) {
        final kwl kvxVar;
        Object a = this.b.a();
        nvp e = kvr.e();
        final ?? r1 = e.c;
        if (r1 != 0 && r1 != kwa.a) {
            kvxVar = r1.l(str, (kwg) a, e);
        } else {
            kvxVar = new kvx(str, kvx.a, (kwg) a, e);
        }
        kvr.d(kvxVar);
        if (r1 == kvxVar.a()) {
            return kvxVar;
        }
        return new kvz() { // from class: kvy
            @Override // defpackage.kwm, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                kwl.this.close();
                kvr.d(r1);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.animation.Animator$AnimatorListener, java.lang.Object] */
    public final void q(ValueAnimator valueAnimator) {
        kjt kjtVar = new kjt((byte[]) null);
        valueAnimator.addListener(this.a);
        ((ArrayList) this.b).add(kjtVar);
    }

    public par(Object obj, Object obj2, byte[] bArr) {
        this.b = obj;
        this.a = obj2;
    }

    public par(Map map, bpd bpdVar) {
        this.a = map;
        this.b = bpdVar;
    }

    public par(nkf nkfVar, Object obj) {
        a.x(nkfVar, "status");
        this.b = nkfVar;
        this.a = obj;
    }

    public par(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.b = new ArrayList();
        this.a = new kky();
    }

    public par(final obt obtVar, Set set) {
        this.a = kwg.c(set);
        this.b = new obt() { // from class: kwn
            @Override // defpackage.obt, defpackage.obs
            public final Object a() {
                return kwg.d(kwg.c((Set) ((nee) obtVar).a), (kwg) par.this.a);
            }
        };
    }

    public par(njz njzVar, Map map) {
        this.b = njzVar;
        this.a = DesugarCollections.unmodifiableMap(new HashMap(map));
    }

    public par(byte[] bArr, byte[] bArr2) {
        this.b = new ArrayDeque();
        hgz.ab(true, "maxPermits must be > 0");
        hgz.ab(true, "maxQueueSize must be > 0");
        this.a = new AtomicInteger(1);
    }

    public par(String str) {
        this.a = new ArrayList();
        this.b = str;
    }

    public par(nkk nkkVar, ScheduledFuture scheduledFuture) {
        this.b = nkkVar;
        a.x(scheduledFuture, "future");
        this.a = scheduledFuture;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Set, java.lang.Object] */
    public par(Set set) {
        this.b = set;
        this.a = new boolean[256];
        for (int i = 0; i < 256; i++) {
            ((boolean[]) this.a)[i] = this.b.contains(Integer.valueOf(i));
        }
    }

    public par(lgy lgyVar) {
        int i = nky.a;
        this.a = new nkx();
        this.b = lgyVar;
    }

    public par(nil nilVar) {
        a.x(nilVar, "registry");
        this.a = nilVar;
        this.b = "pick_first";
    }

    public par(URI uri, njk njkVar) {
        a.x(uri, "targetUri");
        this.a = uri;
        this.b = njkVar;
    }

    public par(Level level, Class cls) {
        Logger logger = Logger.getLogger(cls.getName());
        a.x(level, "level");
        this.a = level;
        a.x(logger, "logger");
        this.b = logger;
    }

    public par(okn[] oknVarArr) {
        this.b = oknVarArr;
        this.a = new oja(oknVarArr.length, ojd.a);
    }

    public par() {
        Object obj;
        Object obj2 = null;
        try {
            Constructor<?> declaredConstructor = Class.forName("org.tensorflow.lite.InterpreterFactoryImpl").getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            obj = (InterpreterFactoryImpl) declaredConstructor.newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            e = e;
        }
        try {
            if (obj != null) {
                TensorFlowLite.a.logp(Level.INFO, "org.tensorflow.lite.TensorFlowLite$PossiblyAvailableRuntime", "<init>", String.format("Found %s TF Lite runtime client in %s", "application", "org.tensorflow.lite"));
            } else {
                TensorFlowLite.a.logp(Level.WARNING, "org.tensorflow.lite.TensorFlowLite$PossiblyAvailableRuntime", "<init>", String.format("Failed to construct TF Lite runtime client from %s", "org.tensorflow.lite"));
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e2) {
            e = e2;
            obj2 = obj;
            TensorFlowLite.a.logp(Level.INFO, "org.tensorflow.lite.TensorFlowLite$PossiblyAvailableRuntime", "<init>", String.format("Didn't find %s TF Lite runtime client in %s", "application", "org.tensorflow.lite"));
            Object obj3 = e;
            obj = obj2;
            obj2 = obj3;
            this.a = obj2;
            this.b = obj;
        }
        this.a = obj2;
        this.b = obj;
    }
}
