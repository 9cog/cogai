package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ihe  reason: default package */
/* loaded from: classes.dex */
public final class ihe extends lzy {
    private ihe(man manVar) {
        super(manVar);
    }

    public static ihe d(man manVar) {
        if (manVar instanceof ihe) {
            return (ihe) manVar;
        }
        return new ihe(manVar);
    }

    public final ihe a(Class cls, kza kzaVar, Executor executor) {
        return new ihe(knj.y(this.b, cls, kzaVar, executor));
    }

    public final ihe b(Class cls, lzc lzcVar, Executor executor) {
        return new ihe(knj.z(this.b, cls, lzcVar, executor));
    }

    public final ihe e(kza kzaVar, Executor executor) {
        return new ihe(knj.C(this.b, kzaVar, executor));
    }

    public final ihe f(lzc lzcVar, Executor executor) {
        return new ihe(knj.D(this.b, lzcVar, executor));
    }
}
