package defpackage;

import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: kwy  reason: default package */
/* loaded from: classes.dex */
public final class kwy {
    public static long a = Math.abs(new Random().nextInt()) << 30;
    public static final HashMap b = new HashMap();

    public static final kza a(kza kzaVar) {
        return new kwv(kvr.b(), kzaVar);
    }

    public static final lzb b(lzb lzbVar) {
        return new kws(kvr.b(), lzbVar);
    }

    public static final lzc c(lzc lzcVar) {
        return new kwt(kvr.b(), lzcVar);
    }

    public static final Runnable d(Runnable runnable) {
        return new kwx(new ogw(), kvr.b(), runnable);
    }

    public static final Callable e(Callable callable) {
        return new kwu(kvr.b(), callable);
    }
}
