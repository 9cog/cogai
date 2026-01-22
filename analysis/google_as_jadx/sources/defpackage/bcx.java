package defpackage;

import android.graphics.Path;
/* compiled from: PG */
/* renamed from: bcx  reason: default package */
/* loaded from: classes.dex */
public final class bcx implements bcw {
    public final Path.FillType a;
    public final bck b;
    public final bcl c;
    public final bcn d;
    public final bcn e;
    public final String f;
    public final boolean g;
    public final int h;

    public bcx(String str, int i, Path.FillType fillType, bck bckVar, bcl bclVar, bcn bcnVar, bcn bcnVar2, boolean z) {
        this.h = i;
        this.a = fillType;
        this.b = bckVar;
        this.c = bclVar;
        this.d = bcnVar;
        this.e = bcnVar2;
        this.f = str;
        this.g = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new bap(azwVar, azjVar, bdlVar, this);
    }
}
