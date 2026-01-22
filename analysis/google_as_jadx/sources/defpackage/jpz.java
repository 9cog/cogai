package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jpz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jpz implements kza {
    public final /* synthetic */ jqb a;
    public final /* synthetic */ Optional b;
    private final /* synthetic */ int c;

    public /* synthetic */ jpz(jqb jqbVar, Optional optional, int i) {
        this.c = i;
        this.a = jqbVar;
        this.b = optional;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                jqb jqbVar = this.a;
                lhz lhzVar = (lhz) obj;
                jqbVar.d.isPresent();
                Optional optional = this.b;
                optional.isPresent();
                jqbVar.d.get();
                optional.get();
                return lhzVar;
            }
            jqb jqbVar2 = this.a;
            lhz lhzVar2 = (lhz) obj;
            jqbVar2.d.isPresent();
            Optional optional2 = this.b;
            optional2.isPresent();
            jqbVar2.d.ifPresent(new jqa(optional2, 0));
            return lhzVar2;
        }
        jqb jqbVar3 = this.a;
        lhz lhzVar3 = (lhz) obj;
        jqbVar3.d.isPresent();
        Optional optional3 = this.b;
        optional3.isPresent();
        jqbVar3.d.ifPresent(new jqa(optional3, 2));
        return lhzVar3;
    }
}
