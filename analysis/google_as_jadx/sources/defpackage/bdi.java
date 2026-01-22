package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bdi  reason: default package */
/* loaded from: classes.dex */
public final class bdi implements bcw {
    public final String a;
    public final bcj b;
    public final List c;
    public final bci d;
    public final bcl e;
    public final bcj f;
    public final float g;
    public final boolean h;
    public final int i;
    public final int j;

    public bdi(String str, bcj bcjVar, List list, bci bciVar, bcl bclVar, bcj bcjVar2, int i, int i2, float f, boolean z) {
        this.a = str;
        this.b = bcjVar;
        this.c = list;
        this.d = bciVar;
        this.e = bclVar;
        this.f = bcjVar2;
        this.i = i;
        this.j = i2;
        this.g = f;
        this.h = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new bba(azwVar, bdlVar, this);
    }
}
