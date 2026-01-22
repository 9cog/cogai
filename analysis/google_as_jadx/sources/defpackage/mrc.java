package defpackage;
/* compiled from: PG */
/* renamed from: mrc  reason: default package */
/* loaded from: classes.dex */
public final class mrc {
    public static final /* synthetic */ int a = 0;

    static {
        mns createBuilder = mqg.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((mqg) mnzVar).b = -62135596800L;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((mqg) createBuilder.b).c = 0;
        mqg mqgVar = (mqg) createBuilder.m();
        mns createBuilder2 = mqg.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        ((mqg) mnzVar2).b = 253402300799L;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        ((mqg) createBuilder2.b).c = 999999999;
        mqg mqgVar2 = (mqg) createBuilder2.m();
        mns createBuilder3 = mqg.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mnz mnzVar3 = createBuilder3.b;
        ((mqg) mnzVar3).b = 0L;
        if (!mnzVar3.isMutable()) {
            createBuilder3.o();
        }
        ((mqg) createBuilder3.b).c = 0;
        mqg mqgVar3 = (mqg) createBuilder3.m();
        new mrb();
        g("now");
        g("getEpochSecond");
        g("getNano");
    }

    public static long a(mqg mqgVar) {
        e(mqgVar);
        return mgb.ag(mgb.ah(mqgVar.b, 1000L), mqgVar.c / 1000000);
    }

    public static mqg b(long j) {
        return d(j / 1000, (int) ((j % 1000) * 1000000));
    }

    public static mqg c(long j) {
        return d(j / 1000000000, (int) (j % 1000000000));
    }

    static mqg d(long j, int i) {
        if (f(j)) {
            if (i <= -1000000000 || i >= 1000000000) {
                j = mgb.ag(j, i / 1000000000);
                i %= 1000000000;
            }
            if (i < 0) {
                i += 1000000000;
                j = mgb.ai(j, 1L);
            }
            mns createBuilder = mqg.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            ((mqg) mnzVar).b = j;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            ((mqg) createBuilder.b).c = i;
            mqg mqgVar = (mqg) createBuilder.m();
            e(mqgVar);
            return mqgVar;
        }
        throw new IllegalArgumentException(hgz.X("Timestamp is not valid. Input seconds is too large. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. ", Long.valueOf(j)));
    }

    public static void e(mqg mqgVar) {
        long j = mqgVar.b;
        boolean f = f(j);
        int i = mqgVar.c;
        if (f && i >= 0 && i < 1000000000) {
            return;
        }
        throw new IllegalArgumentException(hgz.X("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(j), Integer.valueOf(i)));
    }

    private static boolean f(long j) {
        if (j >= -62135596800L && j <= 253402300799L) {
            return true;
        }
        return false;
    }

    private static void g(String str) {
        try {
            Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
        }
    }
}
