package q7;

import kotlin.jvm.internal.k;
import o7.k;
import o7.r;
import y7.p;
/* loaded from: classes.dex */
public final class f {
    public static final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r9, d<? super T> completion) {
        d a10;
        d b10;
        k.e(pVar, "<this>");
        k.e(completion, "completion");
        a10 = r7.c.a(pVar, r9, completion);
        b10 = r7.c.b(a10);
        k.a aVar = o7.k.f12370e;
        b10.resumeWith(o7.k.a(r.f12379a));
    }
}
