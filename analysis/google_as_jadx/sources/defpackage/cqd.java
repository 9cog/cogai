package defpackage;
/* compiled from: PG */
/* renamed from: cqd  reason: default package */
/* loaded from: classes.dex */
final /* synthetic */ class cqd extends ogn implements oga {
    public static final cqd a = new cqd();

    public cqd() {
        super(5, elq.class, "setBoolean", "setBoolean(ILjava/lang/String;ZLcom/google/android/apps/miphone/aiai/common/settings/service/ISettingCallback;)V", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oga
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int intValue = ((Number) obj2).intValue();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        ogo.e(obj, "p0");
        obj.i(intValue, (String) obj3, booleanValue, obj5);
    }
}
