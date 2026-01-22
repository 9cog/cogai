package n8;

import i8.j2;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public final q7.g f12152a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f12153b;

    /* renamed from: c  reason: collision with root package name */
    private final j2<Object>[] f12154c;

    /* renamed from: d  reason: collision with root package name */
    private int f12155d;

    public p0(q7.g gVar, int i10) {
        this.f12152a = gVar;
        this.f12153b = new Object[i10];
        this.f12154c = new j2[i10];
    }

    public final void a(j2<?> j2Var, Object obj) {
        Object[] objArr = this.f12153b;
        int i10 = this.f12155d;
        objArr[i10] = obj;
        j2<Object>[] j2VarArr = this.f12154c;
        this.f12155d = i10 + 1;
        kotlin.jvm.internal.k.c(j2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        j2VarArr[i10] = j2Var;
    }

    public final void b(q7.g gVar) {
        int length = this.f12154c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            j2<Object> j2Var = this.f12154c[length];
            kotlin.jvm.internal.k.b(j2Var);
            j2Var.N(gVar, this.f12153b[length]);
            if (i10 < 0) {
                return;
            }
            length = i10;
        }
    }
}
