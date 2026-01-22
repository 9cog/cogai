package defpackage;
/* compiled from: PG */
/* renamed from: kcs  reason: default package */
/* loaded from: classes.dex */
public final class kcs {
    public final long a;

    public kcs(long j) {
        this.a = j;
    }

    public final mnj a() {
        long nanoTime = System.nanoTime() - this.a;
        mns createBuilder = mnj.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((mnj) mnzVar).b = nanoTime / 1000000000;
        long j = nanoTime % 1000000000;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((mnj) createBuilder.b).c = (int) j;
        return (mnj) createBuilder.m();
    }

    public final mqg b() {
        mns createBuilder = mqg.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        long j = this.a;
        mnz mnzVar = createBuilder.b;
        ((mqg) mnzVar).b = j / 1000000000;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((mqg) createBuilder.b).c = (int) (j % 1000000000);
        return (mqg) createBuilder.m();
    }

    public kcs() {
        this.a = System.nanoTime();
    }
}
