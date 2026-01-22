package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* renamed from: ogo  reason: default package */
/* loaded from: classes.dex */
public final class ogo {
    private ogo() {
    }

    public static final void A(onp onpVar, Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            if (th instanceof CancellationException) {
                cancellationException = (CancellationException) th;
            }
            if (cancellationException == null) {
                cancellationException = okl.g("Channel was consumed, consumer had failed", th);
            }
        }
        onpVar.s(cancellationException);
    }

    public static /* synthetic */ ond B(int i, int i2, int i3) {
        onk onkVar;
        if (1 == (i3 & 1)) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (i2 == 1) {
                            return new omz(i);
                        }
                        return new onk(i, i2);
                    }
                    return new omz(Integer.MAX_VALUE);
                } else if (i2 == 1) {
                    return new omz(0);
                } else {
                    onkVar = new onk(1, i2);
                }
            } else if (i2 == 1) {
                return new onk(1, 2);
            } else {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
        } else if (i2 == 1) {
            return new omz(onc.a);
        } else {
            onkVar = new onk(1, i2);
        }
        return onkVar;
    }

    public static /* synthetic */ String C(int i) {
        return "DROP_OLDEST";
    }

    public static final Object D(ofx ofxVar, oei oeiVar) {
        ome omeVar = new ome(oeiVar.e(), oeiVar);
        Object v = okl.v(omeVar, omeVar, ofxVar);
        if (v == oeq.a) {
            ogl.F(oeiVar);
        }
        return v;
    }

    private static void E(Throwable th) {
        j(th, ogo.class.getName());
    }

    public static int a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        return 0;
    }

    public static void b(Object obj) {
        if (obj == null) {
            f();
        }
    }

    public static void c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        E(nullPointerException);
        throw nullPointerException;
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        E(nullPointerException);
        throw nullPointerException;
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            g(str);
        }
    }

    public static void f() {
        NullPointerException nullPointerException = new NullPointerException();
        E(nullPointerException);
        throw nullPointerException;
    }

    public static void g(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = ogo.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str);
        E(nullPointerException);
        throw nullPointerException;
    }

    public static void h(String str) {
        ocm ocmVar = new ocm(a.am(str, "lateinit property ", " has not been initialized"));
        E(ocmVar);
        throw ocmVar;
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void j(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (true == str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static final String k(ogm ogmVar) {
        String type = ogmVar.getClass().getGenericInterfaces()[0].toString();
        if (type.startsWith("kotlin.jvm.functions.")) {
            return type.substring(21);
        }
        return type;
    }

    public static final boolean l(char c) {
        if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
            return false;
        }
        return true;
    }

    public static final int m(char c) {
        return Character.digit((int) c, 10);
    }

    public static boolean n(char c, char c2) {
        if (c == c2) {
            return true;
        }
        return false;
    }

    public static oib o(oib oibVar) {
        if (oibVar instanceof oht) {
            return oibVar;
        }
        return new oht(oibVar);
    }

    public static List p(oib oibVar) {
        Iterator a = oibVar.a();
        if (!a.hasNext()) {
            return odc.a;
        }
        Object next = a.next();
        if (!a.hasNext()) {
            return obr.P(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (a.hasNext()) {
            arrayList.add(a.next());
        }
        return arrayList;
    }

    public static /* synthetic */ String q(oib oibVar, CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        Iterator a = oibVar.a();
        int i = 0;
        while (a.hasNext()) {
            Object next = a.next();
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            ogy.j(sb, next, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        r5 = defpackage.okk.a;
        r5 = r0.d.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
        if ((r5 instanceof defpackage.oju) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        r5 = ((defpackage.oju) r5).d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        r0.c.b = 536870911;
        r0.d.c(defpackage.ojf.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
        return new kotlinx.coroutines.CancellableContinuationImpl(r5, 2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CancellableContinuationImpl r(oei oeiVar) {
        CancellableContinuationImpl cancellableContinuationImpl;
        if (!(oeiVar instanceof DispatchedContinuation)) {
            return new CancellableContinuationImpl(oeiVar, 1);
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) oeiVar;
        ojc ojcVar = dispatchedContinuation.f;
        while (true) {
            Object obj = ojcVar.a;
            if (obj == null) {
                dispatchedContinuation.f.c(oqx.b);
                cancellableContinuationImpl = null;
                break;
            } else if (obj instanceof CancellableContinuationImpl) {
                if (dispatchedContinuation.f.d(obj, oqx.b)) {
                    cancellableContinuationImpl = (CancellableContinuationImpl) obj;
                    break;
                }
            } else if (obj != oqx.b && !(obj instanceof Throwable)) {
                Objects.toString(obj);
                throw new IllegalStateException("Inconsistent state ".concat(obj.toString()));
            }
        }
    }

    public static final void s(CancellableContinuationImpl cancellableContinuationImpl, oku okuVar) {
        cancellableContinuationImpl.s(new okv(okuVar));
    }

    public static final Object u(oeo oeoVar, ofx ofxVar, oei oeiVar) {
        oeo a;
        Object b;
        oeo e = oeiVar.e();
        if (!okb.d(oeoVar)) {
            a = e.plus(oeoVar);
        } else {
            a = okb.a(e, oeoVar, false);
        }
        okl.l(a);
        if (a == e) {
            oro oroVar = new oro(a, oeiVar);
            b = okl.v(oroVar, oroVar, ofxVar);
        } else if (i(a.get(oek.b), e.get(oek.b))) {
            omk omkVar = new omk(a, oeiVar);
            oeo oeoVar2 = ((oje) omkVar).a;
            Object b2 = oru.b(oeoVar2, null);
            try {
                Object v = okl.v(omkVar, omkVar, ofxVar);
                oru.c(oeoVar2, b2);
                b = v;
            } catch (Throwable th) {
                oru.c(oeoVar2, b2);
                throw th;
            }
        } else {
            okq okqVar = new okq(a, oeiVar);
            okl.x(ofxVar, okqVar, okqVar);
            oja ojaVar = okqVar.b;
            while (true) {
                int i = ojaVar.b;
                if (i != 0) {
                    if (i == 2) {
                        b = olu.b(okqVar.B());
                        if (b instanceof ojv) {
                            throw ((ojv) b).b;
                        }
                    } else {
                        throw new IllegalStateException("Already suspended");
                    }
                } else if (okqVar.b.c(0, 1)) {
                    b = oeq.a;
                    break;
                }
            }
        }
        if (b == oeq.a) {
            ogl.F(oeiVar);
        }
        return b;
    }

    public static final Object v(oeo oeoVar, ofx ofxVar) {
        oky okyVar;
        oeo b;
        long j;
        ojv ojvVar;
        Thread currentThread = Thread.currentThread();
        oek oekVar = (oek) oeoVar.get(oek.b);
        if (oekVar == null) {
            ThreadLocal threadLocal = omh.a;
            okyVar = omh.a();
            b = okb.b(olf.a, oeoVar.plus(okyVar));
        } else {
            if (oekVar instanceof oky) {
                oky okyVar2 = (oky) oekVar;
            }
            ThreadLocal threadLocal2 = omh.a;
            okyVar = (oky) omh.a.get();
            b = okb.b(olf.a, oeoVar);
        }
        ojj ojjVar = new ojj(b, currentThread, okyVar);
        oki.a.a(ofxVar, ojjVar, ojjVar);
        oky okyVar3 = ojjVar.b;
        if (okyVar3 != null) {
            oky.t(okyVar3);
        }
        while (!Thread.interrupted()) {
            try {
                oky okyVar4 = ojjVar.b;
                if (okyVar4 != null) {
                    j = okyVar4.k();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (!ojjVar.bS()) {
                    LockSupport.parkNanos(ojjVar, j);
                } else {
                    oky okyVar5 = ojjVar.b;
                    if (okyVar5 != null) {
                        oky.s(okyVar5);
                    }
                    Object b2 = olu.b(ojjVar.B());
                    if (b2 instanceof ojv) {
                        ojvVar = (ojv) b2;
                    } else {
                        ojvVar = null;
                    }
                    if (ojvVar == null) {
                        return b2;
                    }
                    throw ojvVar.b;
                }
            } catch (Throwable th) {
                oky okyVar6 = ojjVar.b;
                if (okyVar6 != null) {
                    oky.s(okyVar6);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        ojjVar.L(interruptedException);
        throw interruptedException;
    }

    public static final void w(ooa ooaVar, okh okhVar) {
        ogl.s(okhVar, null, null, new ood(ooaVar, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ce, code lost:
        r5 = r10.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d4, code lost:
        if (r5 != defpackage.oeq.a) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d6, code lost:
        defpackage.ogl.F(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01da, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01dc, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dd, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e0, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e1, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e2, code lost:
        r10.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e5, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01e6, code lost:
        r10.d();
        r1.a = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
        r1.a = defpackage.onb.k;
        r9 = r1.c.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
        if (r9 != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
        throw defpackage.orq.b(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
        if (r11 != defpackage.onb.m) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
        r15 = r1.c;
        r14 = r(defpackage.ogl.I(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f4, code lost:
        r1.b = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f6, code lost:
        r12 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0100, code lost:
        r9 = r15.y(r10, r15, r18, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0106, code lost:
        if (r9 != defpackage.onb.l) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
        defpackage.omz.C(r1, r12, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010d, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0113, code lost:
        if (r9 != defpackage.onb.n) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011b, code lost:
        if (r18 >= r15.b()) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011d, code lost:
        r12.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0120, code lost:
        r5 = (defpackage.oqs) r15.e.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012a, code lost:
        if (r15.q() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012c, code lost:
        r5 = r1.b;
        b(r5);
        r1.b = null;
        r1.a = defpackage.onb.k;
        r9 = r1.c.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
        if (r9 != null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013f, code lost:
        r5.bN(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0149, code lost:
        if (defpackage.okk.b == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014d, code lost:
        if ((r5 instanceof defpackage.oey) == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014f, code lost:
        r9 = defpackage.orq.a(r9, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0153, code lost:
        r5.bN(defpackage.obr.j(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015b, code lost:
        r18 = r15.c.b();
        r9 = defpackage.onb.a;
        r11 = r18 / r9;
        r14 = (int) (r18 % r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016d, code lost:
        if (r5.b == r11) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016f, code lost:
        r9 = r15.z(r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0173, code lost:
        if (r9 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0175, code lost:
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0176, code lost:
        r9 = r15.y(r5, r14, r18, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0183, code lost:
        if (r9 != defpackage.onb.l) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0185, code lost:
        defpackage.omz.C(r1, r5, r14);
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018a, code lost:
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x018e, code lost:
        if (r9 != defpackage.onb.n) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0196, code lost:
        if (r18 >= r15.b()) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0198, code lost:
        r5.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019b, code lost:
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x019f, code lost:
        if (r9 == defpackage.onb.m) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a1, code lost:
        r5.d();
        r1.a = r9;
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ad, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01af, code lost:
        r10.C(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b3, code lost:
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bc, code lost:
        throw new java.lang.IllegalStateException("unexpected");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bd, code lost:
        r10 = r14;
        r12.d();
        r1.a = r9;
        r1.b = null;
        r7 = 1;
        r10.C(true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0204 A[Catch: all -> 0x0248, TryCatch #2 {all -> 0x0248, blocks: (B:116:0x01fc, B:118:0x0204, B:120:0x020a, B:122:0x0212, B:126:0x022d, B:127:0x0237, B:128:0x0238, B:129:0x023f), top: B:154:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0097 A[EDGE_INSN: B:163:0x0097->B:34:0x0097 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0033, B:26:0x006a, B:28:0x007d, B:112:0x01ee, B:31:0x0087, B:32:0x008f, B:34:0x0097, B:37:0x00a5, B:38:0x00a9, B:39:0x00aa, B:41:0x00be, B:44:0x00c5, B:46:0x00d6, B:48:0x00da, B:50:0x00e2, B:51:0x00e6, B:53:0x00ea, B:100:0x01ce, B:102:0x01d6, B:109:0x01e2, B:110:0x01e5, B:111:0x01e6, B:136:0x024c, B:137:0x0253, B:20:0x004c), top: B:155:0x0025 }] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r9v40, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0226 -> B:26:0x006a). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object x(oob oobVar, onp onpVar, boolean z, oei oeiVar) {
        ooc oocVar;
        ?? r4;
        Throwable th;
        onp onpVar2;
        boolean z2;
        omv v;
        boolean z3;
        boolean z4;
        ooc oocVar2;
        omv omvVar;
        oob oobVar2;
        oob oobVar3;
        omz omzVar;
        ?? r17;
        oob oobVar4 = oobVar;
        try {
            if (oeiVar instanceof ooc) {
                oocVar = (ooc) oeiVar;
                int i = oocVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oocVar.d = i - Integer.MIN_VALUE;
                    Object obj = oocVar.c;
                    oeq oeqVar = oeq.a;
                    r4 = oocVar.d;
                    int i2 = 1;
                    if (r4 == 0) {
                        if (r4 != 1) {
                            if (r4 == 2) {
                                z3 = oocVar.b;
                                omv omvVar2 = oocVar.f;
                                onpVar2 = oocVar.e;
                                ?? r9 = oocVar.a;
                                obr.k(obj);
                                v = omvVar2;
                                oobVar3 = r9;
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            boolean z5 = oocVar.b;
                            omv omvVar3 = oocVar.f;
                            onpVar2 = oocVar.e;
                            Object obj2 = oocVar.a;
                            obr.k(obj);
                            z4 = z5;
                            oocVar2 = oocVar;
                            omvVar = omvVar3;
                            oobVar2 = obj2;
                            try {
                                if (((Boolean) obj).booleanValue()) {
                                    Object obj3 = omvVar.a;
                                    if (obj3 != onb.o) {
                                        omvVar.a = onb.o;
                                        if (obj3 != onb.k) {
                                            oocVar2.a = oobVar2;
                                            oocVar2.e = (onn) onpVar2;
                                            oocVar2.f = omvVar;
                                            oocVar2.b = z4;
                                            oocVar2.d = 2;
                                            if (oobVar2.a(obj3, oocVar2) != oeqVar) {
                                                v = omvVar;
                                                oocVar = oocVar2;
                                                z3 = z4;
                                                oobVar3 = oobVar2;
                                            } else {
                                                return oeqVar;
                                            }
                                        } else {
                                            throw orq.b(omvVar.c.j());
                                        }
                                    } else {
                                        throw new IllegalStateException("`hasNext()` has not been invoked");
                                    }
                                } else {
                                    if (z4) {
                                        A(onpVar2, null);
                                    }
                                    return ocn.a;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = z4;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    if (z2) {
                                        A(onpVar2, th);
                                    }
                                    throw th3;
                                }
                            }
                        }
                    } else {
                        obr.k(obj);
                        if (!(oobVar4 instanceof opi)) {
                            try {
                                v = ((one) onpVar).b.v();
                                onpVar2 = onpVar;
                                z3 = z;
                                oobVar3 = oobVar4;
                            } catch (Throwable th4) {
                                th = th4;
                                onpVar2 = onpVar;
                                r4 = z;
                                th = th;
                                z2 = r4;
                                throw th;
                            }
                        } else {
                            Throwable th5 = ((opi) oobVar4).a;
                            throw null;
                        }
                    }
                    oocVar.a = oobVar3;
                    oocVar.e = (onn) onpVar2;
                    oocVar.f = v;
                    oocVar.b = z3;
                    oocVar.d = i2;
                    if (v.a != onb.o || v.a == onb.k) {
                        omzVar = v.c;
                        oqs oqsVar = (oqs) omzVar.e.a;
                        while (true) {
                            r17 = 0;
                            if (!omzVar.q()) {
                                break;
                            }
                            long b = omzVar.c.b();
                            long j = onb.a;
                            long j2 = b / j;
                            int i3 = (int) (b % j);
                            if (oqsVar.b != j2) {
                                oqs z6 = omzVar.z(j2, oqsVar);
                                if (z6 != null) {
                                    oqsVar = z6;
                                } else {
                                    continue;
                                }
                            }
                            Object y = omzVar.y(oqsVar, i3, b, null);
                            if (y != onb.l) {
                                if (y != onb.n) {
                                    break;
                                } else if (b < omzVar.b()) {
                                    oqsVar.d();
                                }
                            } else {
                                throw new IllegalStateException("unreachable");
                            }
                        }
                    }
                    r17 = i2;
                    Object a = Boolean.valueOf((boolean) r17);
                    if (a == oeqVar) {
                        return oeqVar;
                    }
                    ooc oocVar3 = oocVar;
                    omvVar = v;
                    obj = a;
                    z4 = z3;
                    oocVar2 = oocVar3;
                    oobVar2 = oobVar3;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (r4 == 0) {
            }
            oocVar.a = oobVar3;
            oocVar.e = (onn) onpVar2;
            oocVar.f = v;
            oocVar.b = z3;
            oocVar.d = i2;
            if (v.a != onb.o) {
            }
            omzVar = v.c;
            oqs oqsVar2 = (oqs) omzVar.e.a;
            while (true) {
                r17 = 0;
                if (!omzVar.q()) {
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        oocVar = new ooc(oeiVar);
        Object obj4 = oocVar.c;
        oeq oeqVar2 = oeq.a;
        r4 = oocVar.d;
        int i22 = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Type inference failed for: r5v0, types: [ofi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [ofi] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object z(onn onnVar, ofi ofiVar, oei oeiVar) {
        onl onlVar;
        int i;
        try {
            if (oeiVar instanceof onl) {
                onlVar = (onl) oeiVar;
                int i2 = onlVar.c;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    onlVar.c = i2 - Integer.MIN_VALUE;
                    Object obj = onlVar.b;
                    oeq oeqVar = oeq.a;
                    i = onlVar.c;
                    if (i == 0) {
                        if (i == 1) {
                            ofiVar = onlVar.a;
                            obr.k(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        obr.k(obj);
                        if (onlVar.e().get(olm.c) == onnVar) {
                            onlVar.a = ofiVar;
                            onlVar.c = 1;
                            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(onlVar), 1);
                            cancellableContinuationImpl.q();
                            onnVar.b.m(new onm(cancellableContinuationImpl));
                            Object a = cancellableContinuationImpl.a();
                            if (a == oeq.a) {
                                ogl.F(onlVar);
                            }
                            if (a == oeqVar) {
                                return oeqVar;
                            }
                        } else {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                        }
                    }
                    ofiVar.a();
                    return ocn.a;
                }
            }
            if (i == 0) {
            }
            ofiVar.a();
            return ocn.a;
        } catch (Throwable th) {
            ofiVar.a();
            throw th;
        }
        onlVar = new onl(oeiVar);
        Object obj2 = onlVar.b;
        oeq oeqVar2 = oeq.a;
        i = onlVar.c;
    }
}
