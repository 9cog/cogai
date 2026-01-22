package m8;

import i8.q1;
import kotlin.jvm.internal.l;
import n8.d0;
import q7.g;
import y7.p;
/* loaded from: classes.dex */
public final class k {

    /* loaded from: classes.dex */
    static final class a extends l implements p<Integer, g.b, Integer> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ i<?> f11813e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i<?> iVar) {
            super(2);
            this.f11813e = iVar;
        }

        public final Integer a(int i10, g.b bVar) {
            g.c<?> key = bVar.getKey();
            g.b b10 = this.f11813e.f11806f.b(key);
            if (key != q1.f9756b) {
                return Integer.valueOf(bVar != b10 ? Integer.MIN_VALUE : i10 + 1);
            }
            q1 q1Var = (q1) b10;
            kotlin.jvm.internal.k.c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            q1 b11 = k.b((q1) bVar, q1Var);
            if (b11 == q1Var) {
                if (q1Var != null) {
                    i10++;
                }
                return Integer.valueOf(i10);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b11 + ", expected child of " + q1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    public static final void a(i<?> iVar, q7.g gVar) {
        if (((Number) gVar.u(0, new a(iVar))).intValue() == iVar.f11807g) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + iVar.f11806f + ",\n\t\tbut emission happened in " + gVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final q1 b(q1 q1Var, q1 q1Var2) {
        while (q1Var != null) {
            if (q1Var == q1Var2 || !(q1Var instanceof d0)) {
                return q1Var;
            }
            q1Var = q1Var.getParent();
        }
        return null;
    }
}
