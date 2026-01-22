package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kxc  reason: default package */
/* loaded from: classes.dex */
public final class kxc extends lzy {
    private kxc(man manVar) {
        super(manVar);
    }

    public static kxc d(man manVar) {
        if (manVar instanceof kxc) {
            return (kxc) manVar;
        }
        return new kxc(manVar);
    }

    public final kxc a(Class cls, kza kzaVar, Executor executor) {
        return new kxc(knj.y(this.b, cls, kzaVar, executor));
    }

    public final kxc b(Class cls, lzc lzcVar, Executor executor) {
        return new kxc(knj.z(this.b, cls, lzcVar, executor));
    }

    public final kxc e(kza kzaVar, Executor executor) {
        return new kxc(knj.C(this.b, kzaVar, executor));
    }

    public final kxc f(lzc lzcVar, Executor executor) {
        return new kxc(knj.D(this.b, lzcVar, executor));
    }

    public final void g(maa maaVar, Executor executor) {
        knj.E(this.b, maaVar, executor);
    }
}
