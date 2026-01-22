package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.concurrent.Callable;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jpi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jpi implements lzc {
    public final /* synthetic */ jpm a;
    private final /* synthetic */ int b;

    public /* synthetic */ jpi(jpm jpmVar, int i) {
        this.b = i;
        this.a = jpmVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                final lgq lgqVar = (lgq) obj;
                Stream stream = Collection.EL.stream(lgqVar);
                jpm jpmVar = this.a;
                final joh johVar = jpmVar.h;
                Objects.requireNonNull(johVar);
                Stream map = stream.map(new Function() { // from class: jpf
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return joh.this.a((jkw) obj2);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i2 = lgq.d;
                return knj.K((Iterable) map.collect(led.a)).m(new Callable() { // from class: jpg
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        lph lphVar = jpm.a;
                        return lgq.this;
                    }
                }, jpmVar.g);
            }
            Void r5 = (Void) obj;
            jpm jpmVar2 = this.a;
            jpmVar2.e.a(jjc.r);
            ((lpe) ((lpe) jop.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "getPendingLanguagePacks", 83, "MddLanguagePackMonitor.java")).s("#getPendingPackages from MDD");
            return jpmVar2.c.c(3);
        }
        Void r52 = (Void) obj;
        return this.a.b.b();
    }
}
