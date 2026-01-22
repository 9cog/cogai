package defpackage;
/* compiled from: PG */
/* renamed from: aqs  reason: default package */
/* loaded from: classes.dex */
public final class aqs extends xm {
    @Override // defpackage.xm
    public final void c(ajm ajmVar) {
        ajmVar.d();
        try {
            ajmVar.g("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - arx.a) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            ajmVar.h();
        } finally {
            ajmVar.f();
        }
    }
}
