package defpackage;

import java.util.ArrayDeque;
/* compiled from: PG */
/* renamed from: orq  reason: default package */
/* loaded from: classes.dex */
public final class orq {
    private static final StackTraceElement a;
    private static final String b;
    private static final String c;

    static {
        Object j;
        Object j2;
        Exception exc = new Exception();
        String simpleName = a.class.getSimpleName();
        ogo.d(simpleName, "getSimpleName(...)");
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        String valueOf = String.valueOf(simpleName);
        a = new StackTraceElement("_COROUTINE.".concat(valueOf), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            j = Class.forName("oev").getCanonicalName();
        } catch (Throwable th) {
            j = obr.j(th);
        }
        if (ocd.a(j) != null) {
            j = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) j;
        try {
            j2 = Class.forName("orq").getCanonicalName();
        } catch (Throwable th2) {
            j2 = obr.j(th2);
        }
        if (ocd.a(j2) != null) {
            j2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Throwable a(Throwable th, oey oeyVar) {
        ocb ocbVar;
        Throwable a2;
        Throwable cause = th.getCause();
        int i = 0;
        if (cause != null) {
            if (ogo.i(cause.getClass(), th.getClass())) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (d(stackTrace[i2])) {
                            ocbVar = new ocb(cause, stackTrace);
                            break;
                        }
                        i2++;
                    } else {
                        ocbVar = new ocb(th, new StackTraceElement[0]);
                        break;
                    }
                }
                Object obj = ocbVar.b;
                Throwable th2 = (Throwable) ocbVar.a;
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj;
                a2 = orb.a(th2);
                if (a2 != null) {
                    return th;
                }
                ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque();
                oeyVar.bI();
                do {
                    if (true != (oeyVar instanceof oey)) {
                        oeyVar = null;
                    }
                    if (oeyVar == null) {
                        break;
                    }
                    oeyVar = oeyVar.d();
                } while (oeyVar != null);
                if (arrayDeque.isEmpty()) {
                    return th;
                }
                if (th2 != th) {
                    int length2 = stackTraceElementArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length2) {
                            if (d(stackTraceElementArr[i3])) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    int i4 = i3 + 1;
                    int length3 = stackTraceElementArr.length - 1;
                    if (i4 <= length3) {
                        while (true) {
                            StackTraceElement stackTraceElement = stackTraceElementArr[length3];
                            StackTraceElement stackTraceElement2 = (StackTraceElement) arrayDeque.getLast();
                            if (stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && ogo.i(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && ogo.i(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && ogo.i(stackTraceElement.getClassName(), stackTraceElement2.getClassName())) {
                                arrayDeque.removeLast();
                            }
                            arrayDeque.addFirst(stackTraceElementArr[length3]);
                            if (length3 == i4) {
                                break;
                            }
                            length3--;
                        }
                    }
                }
                arrayDeque.addFirst(a);
                StackTraceElement[] stackTrace2 = th2.getStackTrace();
                int e = e(stackTrace2, b);
                if (e == -1) {
                    a2.setStackTrace((StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]));
                } else {
                    StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[arrayDeque.size() + e];
                    for (int i5 = 0; i5 < e; i5++) {
                        stackTraceElementArr2[i5] = stackTrace2[i5];
                    }
                    for (StackTraceElement stackTraceElement3 : arrayDeque) {
                        stackTraceElementArr2[i + e] = stackTraceElement3;
                        i++;
                    }
                    a2.setStackTrace(stackTraceElementArr2);
                }
                return a2;
            }
        }
        ocbVar = new ocb(th, new StackTraceElement[0]);
        Object obj2 = ocbVar.b;
        Throwable th22 = (Throwable) ocbVar.a;
        StackTraceElement[] stackTraceElementArr3 = (StackTraceElement[]) obj2;
        a2 = orb.a(th22);
        if (a2 != null) {
        }
    }

    public static final Throwable b(Throwable th) {
        Throwable a2;
        int i;
        StackTraceElement stackTraceElement;
        if (okk.b && (a2 = orb.a(th)) != null) {
            StackTraceElement[] stackTrace = a2.getStackTrace();
            int length = stackTrace.length;
            int i2 = length - 1;
            if (i2 >= 0) {
                while (true) {
                    int i3 = i2 - 1;
                    if (ogo.i(c, stackTrace[i2].getClassName())) {
                        break;
                    } else if (i3 < 0) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            i2 = -1;
            int e = e(stackTrace, b);
            if (e == -1) {
                i = 0;
            } else {
                i = length - e;
            }
            int i4 = (length - i2) - i;
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                if (i5 == 0) {
                    stackTraceElement = a;
                } else {
                    stackTraceElement = stackTrace[((i2 + 1) + i5) - 1];
                }
                stackTraceElementArr[i5] = stackTraceElement;
            }
            a2.setStackTrace(stackTraceElementArr);
            return a2;
        }
        return th;
    }

    public static final Throwable c(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            if (ogo.i(cause.getClass(), th.getClass())) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (d(stackTraceElement)) {
                        return cause;
                    }
                }
            }
        }
        return th;
    }

    public static final boolean d(StackTraceElement stackTraceElement) {
        return ogy.Q(stackTraceElement.getClassName(), "_COROUTINE");
    }

    private static final int e(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (ogo.i(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }
}
