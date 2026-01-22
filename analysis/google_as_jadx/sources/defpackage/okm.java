package defpackage;

import kotlinx.coroutines.DefaultExecutor;
/* compiled from: PG */
/* renamed from: okm  reason: default package */
/* loaded from: classes.dex */
public final class okm {
    public static final oko a;

    static {
        oko okoVar;
        if (!okl.A("kotlinx.coroutines.main.delay", false)) {
            okoVar = DefaultExecutor.a;
        } else {
            okd okdVar = oks.a;
            olx olxVar = orl.a;
            olxVar.h();
            if (!(olxVar instanceof oko)) {
                okoVar = DefaultExecutor.a;
            } else {
                okoVar = (oko) olxVar;
            }
        }
        a = okoVar;
    }
}
