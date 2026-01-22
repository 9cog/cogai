package defpackage;

import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fio  reason: default package */
/* loaded from: classes.dex */
public final class fio implements ekd {
    public final eyu a;
    public final ofi b;
    public final Set c;
    public final jzm d;
    private final okh e;

    public fio(jzm jzmVar, eyu eyuVar, ofi ofiVar, okh okhVar, Set set) {
        ogo.e(jzmVar, "modelCoordinator");
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(ofiVar, "predictionTrigger");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(set, "privacyDelegateSet");
        this.d = jzmVar;
        this.a = eyuVar;
        this.b = ofiVar;
        this.e = okhVar;
        this.c = set;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return ogy.ag(ogl.r(this.e, new fim(this, null)));
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return ogy.ag(ogl.r(this.e, new fin(this, j, j2, null)));
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        if (i == 2) {
            return true;
        }
        return false;
    }
}
