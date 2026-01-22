package defpackage;

import j$.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ncw  reason: default package */
/* loaded from: classes.dex */
public final class ncw implements acg {
    final /* synthetic */ bpd a;

    public ncw(bpd bpdVar) {
        this.a = bpdVar;
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace a(Class cls) {
        return wo.f(cls);
    }

    @Override // defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        ace aceVar;
        final ncz nczVar = new ncz();
        bpd bpdVar = this.a;
        bpdVar.a = abw.a(acoVar);
        bpdVar.b = nczVar;
        ogl.T(bpdVar.a, abs.class);
        ogl.T(bpdVar.b, ncp.class);
        bkd bkdVar = new bkd((abs) bpdVar.a);
        obt obtVar = (obt) ((ncx) mic.H(bkdVar, ncx.class)).b().get(cls);
        oft oftVar = (oft) acoVar.a(ncy.a);
        Object obj = ((ncx) mic.H(bkdVar, ncx.class)).a().get(cls);
        if (obj == null) {
            if (oftVar == null) {
                if (obtVar != null) {
                    aceVar = (ace) obtVar.a();
                } else {
                    String name = cls.getName();
                    throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + name + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                }
            } else {
                String name2 = cls.getName();
                throw new IllegalStateException("Found creation callback but class " + name2 + " does not have an assisted factory specified in @HiltViewModel.");
            }
        } else if (obtVar == null) {
            if (oftVar != null) {
                aceVar = (ace) oftVar.a(obj);
            } else {
                String name3 = cls.getName();
                throw new IllegalStateException("Found @HiltViewModel-annotated class " + name3 + " using @AssistedInject but no creation callback was provided in CreationExtras.");
            }
        } else {
            String name4 = cls.getName();
            throw new AssertionError("Found the @HiltViewModel-annotated class " + name4 + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
        }
        Objects.requireNonNull(nczVar);
        AutoCloseable autoCloseable = new AutoCloseable() { // from class: ncv
            @Override // java.lang.AutoCloseable
            public final void close() {
                ncz.this.a();
            }
        };
        acr acrVar = aceVar.h;
        if (acrVar.c) {
            acr.a(autoCloseable);
        } else {
            synchronized (acrVar.d) {
                acrVar.b.add(autoCloseable);
            }
        }
        return aceVar;
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
