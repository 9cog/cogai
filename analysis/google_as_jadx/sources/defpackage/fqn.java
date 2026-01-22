package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fqn  reason: default package */
/* loaded from: classes.dex */
public final class fqn implements fqb {
    private static final lph a = flr.a;

    @Override // defpackage.fqb
    public final String a(List list, mlo mloVar, mlo mloVar2) {
        String str;
        mlk mlkVar;
        mlk mlkVar2;
        mlk mlkVar3;
        if (mloVar != null) {
            mlk mlkVar4 = mloVar.d;
            if (mlkVar4 == null) {
                mlkVar4 = mlk.a;
            }
            double d = mlkVar4.d;
            mlk mlkVar5 = mloVar.d;
            if (mlkVar5 == null) {
                mlkVar = mlk.a;
            } else {
                mlkVar = mlkVar5;
            }
            int i = mlkVar.f;
            if (mlkVar5 == null) {
                mlkVar5 = mlk.a;
            }
            int i2 = i + mlkVar5.d;
            mlk mlkVar6 = mloVar2.d;
            if (mlkVar6 == null) {
                mlkVar2 = mlk.a;
            } else {
                mlkVar2 = mlkVar6;
            }
            double d2 = mlkVar2.d;
            if (mlkVar6 == null) {
                mlkVar3 = mlk.a;
            } else {
                mlkVar3 = mlkVar6;
            }
            int i3 = mlkVar3.f;
            if (mlkVar6 == null) {
                mlkVar6 = mlk.a;
            }
            double d3 = i2;
            double d4 = i3 + mlkVar6.d;
            double abs = Math.abs(d - d3);
            double abs2 = Math.abs(d2 - d4);
            double min = Math.min(Math.abs(d - d4), Math.abs(d2 - d3));
            double d5 = (abs + abs2) / 2.0d;
            if (Math.abs(abs - abs2) / d5 <= 0.5d && Math.abs(min) / d5 <= 1.2d) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/SimpleLineJoiner", "getLineJoiningString", 36, "SimpleLineJoiner.java")).G("SimpleLineJoiner returning SPACE for %s§%s", mloVar.f, mloVar2.f);
                return " ";
            }
        }
        lpe lpeVar = (lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/SimpleLineJoiner", "getLineJoiningString", 41, "SimpleLineJoiner.java");
        if (mloVar == null) {
            str = "null-box";
        } else {
            str = mloVar.f;
        }
        lpeVar.G("SimpleLineJoiner returning NEWLINE for %s§%s", str, mloVar2.f);
        return "\n";
    }
}
