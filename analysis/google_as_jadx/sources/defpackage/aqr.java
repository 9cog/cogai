package defpackage;
/* compiled from: PG */
/* renamed from: aqr  reason: default package */
/* loaded from: classes.dex */
public final class aqr implements aii {
    @Override // defpackage.aii
    public final void a(ajm ajmVar) {
        ajmVar.g("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}
