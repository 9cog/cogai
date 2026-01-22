package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: arp  reason: default package */
/* loaded from: classes.dex */
public final class arp implements arn {
    private final arn a;
    private final Object b = new Object();

    public arp(arn arnVar) {
        this.a = arnVar;
    }

    @Override // defpackage.arn
    public final List a(String str) {
        List a;
        ogo.e(str, "workSpecId");
        synchronized (this.b) {
            a = this.a.a(str);
        }
        return a;
    }

    @Override // defpackage.arn
    public final boolean b(awe aweVar) {
        boolean b;
        synchronized (this.b) {
            b = this.a.b(aweVar);
        }
        return b;
    }

    @Override // defpackage.arn
    public final bdx c(awe aweVar) {
        bdx c;
        ogo.e(aweVar, "id");
        synchronized (this.b) {
            c = this.a.c(aweVar);
        }
        return c;
    }

    @Override // defpackage.arn
    public final bdx d(awe aweVar) {
        bdx d;
        synchronized (this.b) {
            d = this.a.d(aweVar);
        }
        return d;
    }

    @Override // defpackage.arn
    public final /* synthetic */ bdx e(awp awpVar) {
        return abo.h(this, awpVar);
    }
}
