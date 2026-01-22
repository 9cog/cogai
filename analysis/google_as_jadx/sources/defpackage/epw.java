package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: epw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class epw implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ epw(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return ((hhs) obj).d;
            }
            kba kbaVar = (kba) obj;
            lph lphVar = eqb.a;
            mns createBuilder = hhs.a.createBuilder();
            String str = kbaVar.a;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            hhs hhsVar = (hhs) mnzVar;
            hhsVar.b = 1 | hhsVar.b;
            hhsVar.c = str;
            String str2 = kbaVar.b;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            hhs hhsVar2 = (hhs) createBuilder.b;
            str2.getClass();
            moo mooVar = hhsVar2.d;
            if (!mooVar.c()) {
                hhsVar2.d = mnz.mutableCopy(mooVar);
            }
            hhsVar2.d.add(str2);
            return (hhs) createBuilder.m();
        }
        return ((hhs) obj).c;
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
