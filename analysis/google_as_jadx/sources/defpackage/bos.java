package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: bos  reason: default package */
/* loaded from: classes.dex */
public final class bos {
    public static final bos a;
    public static final bos b;
    public static final bos c;
    public static final bos d;
    public static final bos e;
    public static final bos f;
    public static final bos g;
    public static final bos h;
    public static final bos i;
    public static final bos j;
    public static final bos k;
    private static final /* synthetic */ bos[] m;
    public final int l;

    static {
        bos bosVar = new bos("RESPOND_OK", 0, 1);
        a = bosVar;
        bos bosVar2 = new bos("RESPOND_NULL", 1, 2);
        b = bosVar2;
        bos bosVar3 = new bos("AUTOFILL_DISABLED", 2, 3);
        c = bosVar3;
        bos bosVar4 = new bos("INVALID_REQUEST", 3, 4);
        d = bosVar4;
        bos bosVar5 = new bos("RESPOND_TIMEOUT", 4, 5);
        e = bosVar5;
        bos bosVar6 = new bos("EXCEPTION", 5, 6);
        f = bosVar6;
        bos bosVar7 = new bos("H_RESPOND_OK", 6, 11);
        g = bosVar7;
        bos bosVar8 = new bos("H_NO_CANDIDATE_PROVIDER", 7, 12);
        h = bosVar8;
        bos bosVar9 = new bos("H_UNSUPPORTED_UI_MODE", 8, 13);
        i = bosVar9;
        bos bosVar10 = new bos("H_TARGET_SLOT_BLACKLISTED", 9, 14);
        j = bosVar10;
        bos bosVar11 = new bos("HAS_VIEW_NODE_FROM_AUTOFILL_REQUEST", 10, 31);
        k = bosVar11;
        bos[] bosVarArr = {bosVar, bosVar2, bosVar3, bosVar4, bosVar5, bosVar6, bosVar7, bosVar8, bosVar9, bosVar10, bosVar11};
        m = bosVarArr;
        ogl.D(bosVarArr);
    }

    private bos(String str, int i2, int i3) {
        this.l = i3;
    }

    public static bos[] values() {
        return (bos[]) m.clone();
    }
}
