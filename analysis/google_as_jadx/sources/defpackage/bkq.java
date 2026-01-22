package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: bkq  reason: default package */
/* loaded from: classes.dex */
public final class bkq {
    public static final Map a;
    public static final bkq b;
    public static final bkq c;
    public static final bkq d;
    public static final bkq e;
    public static final bkq f;
    public static final bkq g;
    public static final bkq h;
    public static final bkq i;
    public static final bkq j;
    public static final bkq k;
    public static final bkq l;
    public static final bkq m;
    public static final bkq n;
    public static final bkq o;
    private static final /* synthetic */ bkq[] p;
    private final String q;

    static {
        bkq bkqVar = new bkq("PASSTHROUGH", 0, "passthrough");
        b = bkqVar;
        bkq bkqVar2 = new bkq("PACKAGE_RECENCY", 1, "package_recency");
        c = bkqVar2;
        bkq bkqVar3 = new bkq("VERB_RECENCY", 2, "verb_recency");
        d = bkqVar3;
        bkq bkqVar4 = new bkq("VERB_PRESERVING_PACKAGE_RECENCY", 3, "verb_preserving_package_recency");
        e = bkqVar4;
        bkq bkqVar5 = new bkq("VERB_PRESERVING_PACKAGE_FREQUENCY", 4, "verb_preserving_package_frequency");
        f = bkqVar5;
        bkq bkqVar6 = new bkq("VERB_FREQUENCY", 5, "verb_frequency");
        g = bkqVar6;
        bkq bkqVar7 = new bkq("VERB_PRESERVING_PACKAGE_FOREGROUND_TIME", 6, "verb_preserving_package_foreground_time");
        h = bkqVar7;
        bkq bkqVar8 = new bkq("VERB_FOREGROUND_TIME", 7, "verb_foreground_time");
        i = bkqVar8;
        bkq bkqVar9 = new bkq("VERB_ACTION_INVOKE_FREQUENCY", 8, "verb_action_invoke_frequency");
        j = bkqVar9;
        bkq bkqVar10 = new bkq("VERB_PRESERVING_ACTION_INVOKE_FREQUENCY", 9, "verb_preserving_action_invoke_frequency");
        k = bkqVar10;
        bkq bkqVar11 = new bkq("VERB_ACTION_INVOKE_RECENCY", 10, "verb_action_invoke_recency");
        l = bkqVar11;
        bkq bkqVar12 = new bkq("VERB_PRESERVING_ACTION_INVOKE_RECENCY", 11, "verb_preserving_action_invoke_recency");
        m = bkqVar12;
        bkq bkqVar13 = new bkq("ALL_RANDOM", 12, "all_random");
        n = bkqVar13;
        bkq bkqVar14 = new bkq("BASE_POPULAR_APP", 13, "base_popular_app");
        o = bkqVar14;
        bkq[] bkqVarArr = {bkqVar, bkqVar2, bkqVar3, bkqVar4, bkqVar5, bkqVar6, bkqVar7, bkqVar8, bkqVar9, bkqVar10, bkqVar11, bkqVar12, bkqVar13, bkqVar14};
        p = bkqVarArr;
        ogl.D(bkqVarArr);
        bkq[] values = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(values.length), 16));
        for (bkq bkqVar15 : values) {
            linkedHashMap.put(bkqVar15.q, bkqVar15);
        }
        a = linkedHashMap;
    }

    private bkq(String str, int i2, String str2) {
        this.q = str2;
    }

    public static bkq[] values() {
        return (bkq[]) p.clone();
    }
}
