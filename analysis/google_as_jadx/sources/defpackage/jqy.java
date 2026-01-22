package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.stream.Collectors;
/* compiled from: PG */
/* renamed from: jqy  reason: default package */
/* loaded from: classes.dex */
public final class jqy {
    public static final lob a = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl");
    public final jqb b;
    public final jsr c;
    public final mar d;
    public final Optional e;
    public final Optional f;
    public final Optional g;
    public final jre h;
    public final ggp i;

    public jqy(jqb jqbVar, jsr jsrVar, ggp ggpVar, mar marVar, Optional optional, Optional optional2, Optional optional3, jre jreVar) {
        this.i = ggpVar;
        this.b = jqbVar;
        this.c = jsrVar;
        this.d = marVar;
        this.e = optional;
        this.f = optional2;
        this.g = optional3;
        this.h = jreVar;
    }

    public static lgq a(lhz lhzVar) {
        return ((lhz) Collection.EL.stream(lhzVar).map(new jqm(0)).map(new jqm(2)).collect(led.b)).w();
    }

    public static String b(java.util.Collection collection) {
        return (String) Collection.EL.stream(collection).map(new jqm(1)).collect(Collectors.joining(", "));
    }

    public static final void c(Optional optional) {
        optional.ifPresent(new jqp(0));
    }
}
