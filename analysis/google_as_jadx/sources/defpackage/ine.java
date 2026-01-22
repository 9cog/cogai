package defpackage;

import java.util.Date;
/* compiled from: PG */
/* renamed from: ine  reason: default package */
/* loaded from: classes.dex */
public final class ine extends ino {
    public final inc a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;
    public final lgq h;
    public final lgq i;
    public final String j;
    public final boolean k;
    public final Date l;
    public final lgy m;
    public volatile transient String n;
    private volatile transient ilx r;
    private volatile transient ily s;

    public ine(inc incVar, String str, String str2, long j, long j2, int i, int i2, lgq lgqVar, lgq lgqVar2, String str3, boolean z, Date date, lgy lgyVar) {
        this.a = incVar;
        if (str != null) {
            this.b = str;
            if (str2 != null) {
                this.c = str2;
                this.d = j;
                this.e = j2;
                this.f = i;
                this.g = i2;
                if (lgqVar != null) {
                    this.h = lgqVar;
                    if (lgqVar2 != null) {
                        this.i = lgqVar2;
                        this.j = str3;
                        this.k = z;
                        if (date != null) {
                            this.l = date;
                            if (lgyVar != null) {
                                this.m = lgyVar;
                                return;
                            }
                            throw new NullPointerException("Null extraMap");
                        }
                        throw new NullPointerException("Null expiryDate");
                    }
                    throw new NullPointerException("Null validationSchemes");
                }
                throw new NullPointerException("Null downloadUrls");
            }
            throw new NullPointerException("Null name");
        }
        throw new NullPointerException("Null namespace");
    }

    @Override // defpackage.ino
    public final int a() {
        return this.g;
    }

    @Override // defpackage.ino
    public final int b() {
        return this.f;
    }

    @Override // defpackage.ino
    public final long c() {
        return this.e;
    }

    @Override // defpackage.ino
    public final long d() {
        return this.d;
    }

    @Override // defpackage.ino
    public final inc e() {
        return this.a;
    }

    @Override // defpackage.ino
    public final inn f() {
        return new inn(this);
    }

    @Override // defpackage.ino
    public final lgq g() {
        return this.h;
    }

    @Override // defpackage.ino
    public final lgq h() {
        return this.i;
    }

    @Override // defpackage.ino
    public final String i() {
        return this.c;
    }

    @Override // defpackage.ino
    public final String j() {
        return this.b;
    }

    @Override // defpackage.ino
    public final String k() {
        return this.j;
    }

    @Override // defpackage.ino
    public final Date l() {
        return this.l;
    }

    @Override // defpackage.ino
    public final boolean m() {
        return this.k;
    }

    @Override // defpackage.ino
    public final ilx n() {
        if (this.r == null) {
            synchronized (this) {
                if (this.r == null) {
                    ilx ilxVar = ilx.a;
                    ilw ilwVar = new ilw();
                    ilwVar.c(this.m);
                    this.r = ilwVar.a();
                    if (this.r == null) {
                        throw new NullPointerException("extras() cannot return null");
                    }
                }
            }
        }
        return this.r;
    }

    @Override // defpackage.ino
    public final ily o() {
        if (this.s == null) {
            synchronized (this) {
                if (this.s == null) {
                    String str = this.b;
                    String str2 = this.c;
                    int i = ily.c;
                    this.s = new ikq(str, str2);
                    if (this.s == null) {
                        throw new NullPointerException("qualifiedName() cannot return null");
                    }
                }
            }
        }
        return this.s;
    }
}
