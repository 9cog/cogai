package defpackage;

import android.graphics.Typeface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kmz  reason: default package */
/* loaded from: classes.dex */
public final class kmz extends ui {
    final /* synthetic */ knb a;
    final /* synthetic */ kna b;

    public kmz(kna knaVar, knb knbVar) {
        this.a = knbVar;
        this.b = knaVar;
    }

    @Override // defpackage.ui
    public final void a(Typeface typeface) {
        kna knaVar = this.b;
        knaVar.k = Typeface.create(typeface, knaVar.c);
        this.b.m = true;
        this.a.b(this.b.k);
    }

    @Override // defpackage.ui
    public final void b() {
        this.b.m = true;
        this.a.c();
    }
}
