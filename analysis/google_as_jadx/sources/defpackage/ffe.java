package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ffe  reason: default package */
/* loaded from: classes.dex */
public final class ffe {
    public static final ffe a;
    public static final ffe b;
    public static final ffe c;
    public static final ffe d;
    public static final ffe e;
    public static final ffe f;
    private static final /* synthetic */ ffe[] g;

    static {
        ffe ffeVar = new ffe("ECHO_APP_PREDICTION_DEFAULT", 0);
        a = ffeVar;
        ffe ffeVar2 = new ffe("ECHO_APP_PREDICTION_V2", 1);
        b = ffeVar2;
        ffe ffeVar3 = new ffe("ECHO_SHARESHEET_DEFAULT", 2);
        c = ffeVar3;
        ffe ffeVar4 = new ffe("EXPERIMENTAL_SEARCH", 3);
        d = ffeVar4;
        ffe ffeVar5 = new ffe("BC_SMARTSPACE", 4);
        e = ffeVar5;
        ffe ffeVar6 = new ffe("ECHO_WIDGET_PREDICTION", 5);
        f = ffeVar6;
        ffe[] ffeVarArr = {ffeVar, ffeVar2, ffeVar3, ffeVar4, ffeVar5, ffeVar6};
        g = ffeVarArr;
        ogl.D(ffeVarArr);
    }

    private ffe(String str, int i) {
    }

    public static ffe[] values() {
        return (ffe[]) g.clone();
    }
}
