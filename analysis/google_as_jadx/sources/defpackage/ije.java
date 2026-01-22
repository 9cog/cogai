package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ije  reason: default package */
/* loaded from: classes.dex */
public final class ije {
    public Object a;
    public lgh b;
    public Object c;
    private boolean d;
    private byte e;

    public final ijf a() {
        Object obj = this.a;
        if (obj != null) {
            this.b = ((lgl) obj).f();
        } else if (this.b == null) {
            int i = lgq.d;
            this.b = lmc.a;
        }
        if (this.e == 1) {
            return new ihv((lgq) this.b, this.d, (byte[]) this.c);
        }
        throw new IllegalStateException("Missing required properties: isLastBatch");
    }

    public final void b(iny inyVar) {
        if (this.a == null) {
            int i = lgq.d;
            this.a = new lgl();
        }
        ((lgl) this.a).h(inyVar);
    }

    public final void c(boolean z) {
        this.d = z;
        this.e = (byte) 1;
    }

    public final bpj d() {
        bpj e = e();
        lgh lghVar = e.b;
        if (lghVar == null) {
            lghVar = lmi.a;
        }
        lgh lghVar2 = e.c;
        if (lghVar2 == null) {
            lghVar2 = lmi.a;
        }
        if (lghVar.isEmpty()) {
            Stream map = Collection.EL.stream(nfp.a).map(new Function() { // from class: bph
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((mfa) obj).name().toLowerCase(Locale.ENGLISH);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            Objects.requireNonNull(lghVar2);
            if (!map.anyMatch(new bpi(lghVar2, 0))) {
                return e;
            }
        }
        lhx lhxVar = new lhx();
        lhxVar.c("entity");
        lhxVar.i(lghVar);
        lhxVar.i(lghVar2);
        this.c = lhxVar.f();
        return e();
    }

    public final bpj e() {
        if (this.e == 1) {
            lgh lghVar = this.b;
            Object obj = this.c;
            return new bpj(lghVar, (lgh) obj, (lgh) this.a, this.d);
        }
        throw new IllegalStateException("Missing required properties: useHints");
    }

    public final void f(boolean z) {
        this.d = z;
        this.e = (byte) 1;
    }
}
