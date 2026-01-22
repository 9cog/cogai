package defpackage;

import android.graphics.Path;
/* compiled from: PG */
/* renamed from: bdf  reason: default package */
/* loaded from: classes.dex */
public final class bdf implements bcw {
    public final Path.FillType a;
    public final String b;
    public final bci c;
    public final bcl d;
    public final boolean e;
    private final boolean f;

    public bdf(String str, boolean z, Path.FillType fillType, bci bciVar, bcl bclVar, boolean z2) {
        this.b = str;
        this.f = z;
        this.a = fillType;
        this.c = bciVar;
        this.d = bclVar;
        this.e = z2;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new bao(azwVar, bdlVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f + "}";
    }
}
