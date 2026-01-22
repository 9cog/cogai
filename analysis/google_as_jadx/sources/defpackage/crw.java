package defpackage;

import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: crw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crw implements lzc {
    public final /* synthetic */ csh a;
    private final /* synthetic */ int b;

    public /* synthetic */ crw(csh cshVar, int i) {
        this.b = i;
        this.a = cshVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            return mgb.E((List) Collection.EL.stream((Set) obj).map(new crn(this.a, 1)).collect(Collectors.toCollection(new crq(0))));
        }
        List list = (List) Collection.EL.stream((Set) Collection.EL.stream(((ijj) obj).h(new csc(1))).filter(new crx(0)).map(new crp(2)).filter(new crx(2)).map(new crp(3)).collect(Collectors.toCollection(new crq(1)))).map(new crp(1)).collect(Collectors.toCollection(new crq(0)));
        list.addAll(lgq.o(ctc.b(cre.BACKGROUND), ctc.b(cre.FOREGROUND), "captions_i18n_v0_mandatory"));
        return this.a.c.f(list);
    }
}
