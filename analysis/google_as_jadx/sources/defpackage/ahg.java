package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ahg  reason: default package */
/* loaded from: classes.dex */
public final class ahg extends ogp implements oft {
    public static final ahg a = new ahg();

    public ahg() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ajk ajkVar = (ajk) obj;
        ogo.e(ajkVar, "statement");
        ody odyVar = new ody();
        while (ajkVar.m()) {
            odyVar.add(Integer.valueOf((int) ajkVar.c(0)));
        }
        return obr.x(odyVar);
    }
}
