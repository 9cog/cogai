package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: kcx  reason: default package */
/* loaded from: classes.dex */
public final class kcx {
    public static final kcx a;
    public static final kcx b;
    public static final kcx c;
    public static final kcx d;
    private static final /* synthetic */ kcx[] e;

    static {
        kcx kcxVar = new kcx("LEFT", 0);
        a = kcxVar;
        kcx kcxVar2 = new kcx("RIGHT", 1);
        b = kcxVar2;
        kcx kcxVar3 = new kcx("TOP", 2);
        c = kcxVar3;
        kcx kcxVar4 = new kcx("BOTTOM", 3);
        d = kcxVar4;
        kcx[] kcxVarArr = {kcxVar, kcxVar2, kcxVar3, kcxVar4};
        e = kcxVarArr;
        ogl.D(kcxVarArr);
    }

    private kcx(String str, int i) {
    }

    public static kcx[] values() {
        return (kcx[]) e.clone();
    }
}
