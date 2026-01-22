package defpackage;

import java.util.RandomAccess;
/* compiled from: PG */
/* renamed from: oyu  reason: default package */
/* loaded from: classes.dex */
public final class oyu extends ocu implements RandomAccess {
    public static final obr c = new obr();
    public final oym[] a;
    public final int[] b;

    public oyu(oym[] oymVarArr, int[] iArr) {
        this.a = oymVarArr;
        this.b = iArr;
    }

    @Override // defpackage.ocq
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.ocq, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof oym)) {
            return false;
        }
        return super.contains((oym) obj);
    }

    @Override // defpackage.ocu, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.a[i];
    }

    @Override // defpackage.ocu, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof oym)) {
            return -1;
        }
        return super.indexOf((oym) obj);
    }

    @Override // defpackage.ocu, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof oym)) {
            return -1;
        }
        return super.lastIndexOf((oym) obj);
    }
}
