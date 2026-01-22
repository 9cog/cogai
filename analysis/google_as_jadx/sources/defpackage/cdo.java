package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cdo  reason: default package */
/* loaded from: classes.dex */
public final class cdo implements cdl {
    public static final lgq a = lgq.v("Adoration", "Amusement", "Anger", "Anxiety", "Awe", "Awkwardness", "Boredom", "Calmness", "Concentration", "Confusion", "Contempt", "Craving", "Determination", "Disappointment", "Disgust", "Distress", "Excitement", "Fear", "Horror", "Interest", "Joy", "Realization", "Relief", "Sadness", "Satisfaction", "Surprise (negative)", "Surprise (positive)", "Tiredness");
    public final nce b;

    public cdo(nce nceVar) {
        this.b = nceVar;
    }

    public static cdo d() {
        mns createBuilder = nce.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((nce) mnzVar).b = -1L;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((nce) createBuilder.b).c = -1L;
        return new cdo((nce) createBuilder.m());
    }

    @Override // defpackage.cdl
    public final float a() {
        float f;
        int i = 0;
        float f2 = 0.0f;
        while (true) {
            int i2 = ((lmc) a).c;
            if (i < i2) {
                if (i >= 0 && i < i2) {
                    f = 0.0f;
                    for (int i3 = 0; i3 < this.b.d.size(); i3++) {
                        f = Math.max(f, ((ncd) this.b.d.get(i3)).c.e(i));
                    }
                } else {
                    f = 0.0f;
                }
                f2 = Math.max(f2, f);
                i++;
            } else {
                return f2;
            }
        }
    }

    @Override // defpackage.cdl
    public final Optional b() {
        return Optional.empty();
    }

    public final float c(int i) {
        if (i >= 0 && i < this.b.d.size()) {
            return ((ncd) this.b.d.get(i)).b;
        }
        return 0.0f;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Float.compare(a(), ((cdl) obj).a());
    }
}
