package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ami  reason: default package */
/* loaded from: classes.dex */
public final class ami {
    public static final ami a;
    public static final ami b;
    public static final ami c;
    private static final /* synthetic */ ami[] d;

    static {
        ami amiVar = new ami("STRICT", 0);
        a = amiVar;
        ami amiVar2 = new ami("LOG", 1);
        b = amiVar2;
        ami amiVar3 = new ami("QUIET", 2);
        c = amiVar3;
        ami[] amiVarArr = {amiVar, amiVar2, amiVar3};
        d = amiVarArr;
        ogl.D(amiVarArr);
    }

    private ami(String str, int i) {
    }

    public static ami[] values() {
        return (ami[]) d.clone();
    }
}
