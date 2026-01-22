package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ffq  reason: default package */
/* loaded from: classes.dex */
public final class ffq implements fez {
    private final Map a;
    private final hdy b;
    private final ffe c;

    public ffq(Map map, hdy hdyVar) {
        ogo.e(hdyVar, "configReader");
        this.a = map;
        this.b = hdyVar;
        this.c = ffe.c;
    }

    @Override // defpackage.fez
    public final ffe a() {
        return this.c;
    }

    @Override // defpackage.fez
    public final void c(ewx ewxVar, oft oftVar) {
        fft fftVar;
        if (!((exb) this.b.f()).o) {
            oftVar.a(new ewx("share"));
        }
        fft fftVar2 = (fft) this.a.get(((exb) this.b.f()).k);
        if (!ewxVar.b.isEmpty() && fftVar2 != null) {
            if (((exb) this.b.f()).l && (fftVar = (fft) this.a.get(ffu.j)) != null) {
                ewx b = fftVar.b(ewxVar);
                if (!b.b.isEmpty()) {
                    oftVar.a(b);
                    return;
                }
            }
            oftVar.a(fftVar2.b(ewxVar));
            return;
        }
        oftVar.a(ewxVar);
    }

    @Override // defpackage.fez
    public final void d(String str, final oft oftVar) {
        fft fftVar = (fft) this.a.get(((exb) this.b.f()).k);
        if (((exb) this.b.f()).o && fftVar != null) {
            ArrayList<ffu> arrayList = new ArrayList();
            if (((exb) this.b.f()).l) {
                arrayList.add(ffu.j);
            }
            if (((exb) this.b.f()).m) {
                arrayList.add(ffu.N);
            }
            for (ffu ffuVar : arrayList) {
                fft fftVar2 = (fft) this.a.get(ffuVar);
                if (fftVar2 != null) {
                    ewx c = fftVar2.c();
                    if (!c.b.isEmpty()) {
                        oftVar.a(c);
                        return;
                    }
                }
            }
            if (((exb) this.b.f()).s) {
                fftVar.h(new Consumer() { // from class: ffp
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ewx ewxVar = (ewx) obj;
                        ogo.e(ewxVar, "predictionUpdate");
                        oft.this.a(ewxVar);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return;
            } else {
                oftVar.a(fftVar.c());
                return;
            }
        }
        oftVar.a(new ewx("share"));
    }

    @Override // defpackage.fez
    public final void f(String str) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fez
    public final void b() {
    }

    @Override // defpackage.fez
    public final void e() {
    }
}
