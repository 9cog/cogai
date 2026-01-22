package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: pap  reason: default package */
/* loaded from: classes.dex */
public final class pap {
    public int a;
    final List b;
    public final List c;
    public int d;

    public pap() {
        this.d = 1;
        this.a = -1;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final List a() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public pap(pap papVar) {
        this.d = 1;
        this.a = -1;
        this.a = papVar.a;
        this.b = new ArrayList(papVar.b);
        this.c = new ArrayList(papVar.c);
        this.d = papVar.d;
    }
}
