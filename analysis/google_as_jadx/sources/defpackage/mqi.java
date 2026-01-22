package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mqi  reason: default package */
/* loaded from: classes.dex */
public final class mqi {
    private static volatile int a = 100;

    public static mqj f(Object obj) {
        return ((mnz) obj).unknownFields;
    }

    public static void g(Object obj, mqj mqjVar) {
        ((mnz) obj).unknownFields = mqjVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(Object obj, mnd mndVar, int i) {
        int i2 = mndVar.a;
        int a2 = mqt.a(i2);
        int b = mqt.b(i2);
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b == 5) {
                                mqj mqjVar = (mqj) obj;
                                mqjVar.e(mqt.c(a2, 5), Integer.valueOf(mndVar.e()));
                                return true;
                            }
                            throw new moq();
                        }
                        return false;
                    }
                    mqj mqjVar2 = new mqj();
                    int c = mqt.c(a2, 4);
                    int i3 = i + 1;
                    if (i3 < a) {
                        while (mndVar.c() != Integer.MAX_VALUE && a(mqjVar2, mndVar, i3)) {
                        }
                        if (c == mndVar.a) {
                            mqjVar2.d();
                            ((mqj) obj).e(mqt.c(a2, 3), mqjVar2);
                            return true;
                        }
                        throw new mor("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new mor("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                c(obj, a2, mndVar.o());
                return true;
            }
            mqj mqjVar3 = (mqj) obj;
            mqjVar3.e(mqt.c(a2, 1), Long.valueOf(mndVar.j()));
            return true;
        }
        d(obj, a2, mndVar.k());
        return true;
    }

    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        mqj f = f(obj);
        if (f == mqj.a) {
            mqj mqjVar = new mqj();
            g(obj, mqjVar);
            return mqjVar;
        }
        return f;
    }

    public final /* bridge */ /* synthetic */ void c(Object obj, int i, mmy mmyVar) {
        ((mqj) obj).e(mqt.c(i, 2), mmyVar);
    }

    public final /* bridge */ /* synthetic */ void d(Object obj, int i, long j) {
        ((mqj) obj).e(mqt.c(i, 0), Long.valueOf(j));
    }

    public final void e(Object obj) {
        f(obj).d();
    }
}
