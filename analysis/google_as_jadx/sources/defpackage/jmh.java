package defpackage;

import j$.util.Collection;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: jmh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmh implements Callable {
    public final /* synthetic */ man a;
    public final /* synthetic */ man b;
    public final /* synthetic */ man c;
    private final /* synthetic */ int d;

    public /* synthetic */ jmh(man manVar, man manVar2, man manVar3, int i) {
        this.d = i;
        this.a = manVar;
        this.b = manVar2;
        this.c = manVar3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                man manVar = this.c;
                man manVar2 = this.b;
                man manVar3 = this.a;
                lph lphVar = jmn.a;
                int i2 = lgq.d;
                lgl lglVar = new lgl();
                lglVar.i((lgq) mgb.P(manVar3));
                lglVar.i((lgq) mgb.P(manVar2));
                lglVar.i((lgq) mgb.P(manVar));
                return lglVar.f();
            }
            ((lpe) ((lpe) jmn.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/defaultmanager/DefaultLanguagePackManagerImpl", "calculateRolledBackPacks", 268, "DefaultLanguagePackManagerImpl.java")).s("#calculateRolledBackPacks");
            int i3 = lgq.d;
            lgl lglVar2 = new lgl();
            lglVar2.i((lgq) mgb.P(this.a));
            lglVar2.i((lgq) mgb.P(this.b));
            return (lgq) Collection.EL.stream(lglVar2.f()).filter(new jmm((lgq) mgb.P(this.c), 1)).collect(led.a);
        }
        man manVar4 = this.c;
        man manVar5 = this.b;
        man manVar6 = this.a;
        lph lphVar2 = jmn.a;
        lhx lhxVar = new lhx();
        lhxVar.i((Iterable) mgb.P(manVar6));
        lhxVar.i((Iterable) mgb.P(manVar5));
        lhxVar.i((Iterable) mgb.P(manVar4));
        return lhxVar.f().w();
    }
}
