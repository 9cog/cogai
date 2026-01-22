package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ewe  reason: default package */
/* loaded from: classes.dex */
public final class ewe {
    public static final ewe a;
    public static final ewe b;
    public static final ewe c;
    public static final ewe d;
    public static final ewe e;
    public static final ewe f;
    public static final ewe g;
    public static final ewe h;
    public static final ewe i;
    public static final ewe j;
    public static final ewe k;
    public static final ewe l;
    public static final ewe m;
    public static final ewe n;
    public static final ewe o;
    public static final ewe p;
    public static final ewe q;
    public static final ewe r;
    private static final /* synthetic */ ewe[] u;
    public final String s;
    public final String t;

    static {
        ewe eweVar = new ewe("DEFAULT", 0, "0", "default");
        a = eweVar;
        ewe eweVar2 = new ewe("WORKSPACE", 1, "1", "workspace");
        b = eweVar2;
        ewe eweVar3 = new ewe("HOTSEAT_PINNED", 2, "2", "hotseat");
        c = eweVar3;
        ewe eweVar4 = new ewe("FOLDER", 3, "3", "folder");
        d = eweVar4;
        ewe eweVar5 = new ewe("ALLAPPS", 4, "4", "all-apps");
        e = eweVar5;
        ewe eweVar6 = new ewe("WIDGETS", 5, "5", "widgets");
        f = eweVar6;
        ewe eweVar7 = new ewe("OVERVIEW", 6, "6", "overview");
        g = eweVar7;
        ewe eweVar8 = new ewe("PREDICTION", 7, "7", "predictions");
        h = eweVar8;
        ewe eweVar9 = new ewe("SEARCHRESULT", 8, "8", "search-results");
        i = eweVar9;
        ewe eweVar10 = new ewe("DEEPSHORTCUTS", 9, "9", "deep-shortcuts");
        j = eweVar10;
        ewe eweVar11 = new ewe("PINITEM", 10, "10", "pin-item");
        k = eweVar11;
        ewe eweVar12 = new ewe("NAVBAR", 11, "11", "nav-bar");
        l = eweVar12;
        ewe eweVar13 = new ewe("TASKSWITCHER", 12, "12", "task-switcher");
        m = eweVar13;
        ewe eweVar14 = new ewe("APP", 13, "13", "app");
        n = eweVar14;
        ewe eweVar15 = new ewe("TIP", 14, "14", "tip");
        o = eweVar15;
        ewe eweVar16 = new ewe("SIDELOADED_LAUNCHER", 15, "15", "sideloaded-launcher");
        p = eweVar16;
        ewe eweVar17 = new ewe("NOTIFICATION", 16, "1000", "notification");
        q = eweVar17;
        ewe eweVar18 = new ewe("HOTSEAT_PREDICTED", 17, "1001", "predictions/hotseat");
        r = eweVar18;
        ewe[] eweVarArr = {eweVar, eweVar2, eweVar3, eweVar4, eweVar5, eweVar6, eweVar7, eweVar8, eweVar9, eweVar10, eweVar11, eweVar12, eweVar13, eweVar14, eweVar15, eweVar16, eweVar17, eweVar18};
        u = eweVarArr;
        ogl.D(eweVarArr);
    }

    private ewe(String str, int i2, String str2, String str3) {
        this.s = str2;
        this.t = str3;
    }

    public static ewe[] values() {
        return (ewe[]) u.clone();
    }
}
