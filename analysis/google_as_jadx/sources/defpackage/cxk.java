package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cxk  reason: default package */
/* loaded from: classes.dex */
public final class cxk {
    public int a;
    public chv b;
    public Optional c;
    public int d;
    public Optional e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;
    public Optional k;
    public Optional l;

    public cxk() {
        this.c = Optional.empty();
        this.d = -1;
        this.e = Optional.empty();
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = "";
        this.k = Optional.empty();
        this.l = Optional.empty();
    }

    public final void a(String str) {
        this.l = Optional.ofNullable(str);
    }

    public final void b(String str) {
        this.c = Optional.ofNullable(str);
    }

    public final void c(String str) {
        this.k = Optional.empty();
        if (str != null) {
            this.k = Optional.of(str);
        }
    }

    public cxk(cxl cxlVar) {
        this.c = Optional.empty();
        this.d = -1;
        this.e = Optional.empty();
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = "";
        this.k = Optional.empty();
        this.l = Optional.empty();
        this.a = cxlVar.a;
        this.b = cxlVar.b;
        this.c = cxlVar.c;
        this.d = cxlVar.d;
        this.f = cxlVar.f;
        this.g = cxlVar.g;
        this.h = cxlVar.h;
        this.i = cxlVar.i;
        this.e = Optional.of(Long.valueOf(cxlVar.e));
        this.j = cxlVar.j;
        this.k = cxlVar.k;
        this.l = cxlVar.l;
    }
}
