package defpackage;

import j$.util.Optional;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: fdx  reason: default package */
/* loaded from: classes.dex */
public final class fdx implements fdc, eyt {
    public final eyu a;
    private final hdy b;
    private final okh c;
    private final Optional d;
    private ewi e;

    public fdx(eyu eyuVar, hdy hdyVar, okh okhVar, Optional optional) {
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(hdyVar, "configReader");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(optional, "postureManager");
        this.a = eyuVar;
        this.b = hdyVar;
        this.c = okhVar;
        this.d = optional;
        if (((exb) hdyVar.f()).j) {
            f(true);
        }
        hdyVar.g(new hel() { // from class: fdv
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                boolean z = ((exb) obj).j;
                if (z != ((exb) obj2).j) {
                    fdx.this.f(z);
                }
            }
        });
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        ogo.e(ewxVar, "predictionUpdate");
        if (((exb) this.b.f()).j && ((exb) this.b.f()).O && ((fey) ogy.d(this.d, new fey() { // from class: fdu
            @Override // defpackage.fey
            public final eww a() {
                return eww.a;
            }
        })).a() == eww.c) {
            Iterator it = ewxVar.b.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    ewi ewiVar = (ewi) it.next();
                    if ((ewiVar instanceof ewi) && ogo.i(ewiVar, this.e)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                ewxVar.b.remove(i);
            }
        }
        return ewxVar;
    }

    public final void f(boolean z) {
        ogl.s(this.c, null, null, new fdw(z, this, null), 3);
    }

    @Override // defpackage.eyt
    public final void o(ewl ewlVar) {
        if (((exb) this.b.f()).j && (ewlVar instanceof ewk)) {
            ewk ewkVar = (ewk) ewlVar;
            if (ogo.i(ewkVar.c.b, "com.google.android.apps.nexuslauncher")) {
                fli.a.m().s("TaskbarDeduping unsetting active app");
                this.e = null;
                return;
            }
            fli.a.m().s("TaskbarDeduping setting active app");
            this.e = ewkVar.c;
        }
    }

    @Override // defpackage.eyt
    public final void n() {
    }

    @Override // defpackage.eyt
    public final void p() {
    }

    @Override // defpackage.eyt
    public final void q() {
    }
}
