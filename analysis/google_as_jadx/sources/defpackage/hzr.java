package defpackage;
/* compiled from: PG */
/* renamed from: hzr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzr implements kza {
    private final /* synthetic */ int a;

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.a != 0) {
            if (((Boolean) obj).booleanValue()) {
                return hzt.FILE_ALREADY_EXISTS_IN_ANDROID_SHARED_STORAGE;
            }
            return hzt.FILE_NOT_SHARED_IN_ANDROID_SHARED_STORAGE;
        }
        return kzi.g((hvj) obj);
    }
}
