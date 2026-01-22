package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mnr  reason: default package */
/* loaded from: classes.dex */
public final class mnr implements mpi {
    public static final mnr a = new mnr();

    private mnr() {
    }

    @Override // defpackage.mpi
    public final mph a(Class cls) {
        if (mnz.class.isAssignableFrom(cls)) {
            try {
                return (mph) mnz.getDefaultInstance(cls.asSubclass(mnz.class)).buildMessageInfo();
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // defpackage.mpi
    public final boolean b(Class cls) {
        return mnz.class.isAssignableFrom(cls);
    }
}
