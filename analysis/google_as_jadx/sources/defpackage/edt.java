package defpackage;
/* compiled from: PG */
/* renamed from: edt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class edt implements ofx {
    public final /* synthetic */ edu a;
    private final /* synthetic */ int b;

    public /* synthetic */ edt(edu eduVar, int i) {
        this.b = i;
        this.a = eduVar;
    }

    @Override // defpackage.ofx
    public final Object a(Object obj, Object obj2) {
        if (this.b != 0) {
            ikn iknVar = (ikn) obj;
            Throwable th = (Throwable) obj2;
            edu eduVar = this.a;
            if (th != null) {
                ((lpe) ((lpe) edu.a.h()).j("com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl", "sync", 105, "ModelSynchronizerImpl.java")).G("Superpacks sync failed for %s [%s]", eduVar.b, th);
                eduVar.e.f(-1);
            } else {
                ((lpe) ((lpe) edu.a.f()).j("com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl", "sync", 111, "ModelSynchronizerImpl.java")).v("Model reader [%s], superpacks sync successful.", eduVar.b);
                eduVar.e.f(Integer.valueOf(eduVar.d));
            }
            return ocn.a;
        }
        ijj ijjVar = (ijj) obj;
        Throwable th2 = (Throwable) obj2;
        edu eduVar2 = this.a;
        if (th2 != null) {
            ((lpe) ((lpe) ((lpe) edu.a.g()).i(th2)).j("com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl", "sync", 'T', "ModelSynchronizerImpl.java")).s("Failed to register model manifest");
            eduVar2.e.f(-1);
            return ocn.a;
        } else if (ijjVar == null) {
            ((lpe) ((lpe) edu.a.g()).j("com/google/android/apps/miphone/aiai/common/config/impl/ModelSynchronizerImpl", "sync", 89, "ModelSynchronizerImpl.java")).s("Model manifest does not exist");
            eduVar2.e.f(-1);
            return ocn.a;
        } else {
            ije e = ijf.e();
            for (ino inoVar : ijjVar.i()) {
                e.b(iny.h(inoVar));
            }
            eduVar2.c.a(eduVar2.b, e.a(), new edt(eduVar2, 1));
            return ocn.a;
        }
    }
}
