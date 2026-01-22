package defpackage;
/* compiled from: PG */
/* renamed from: nii  reason: default package */
/* loaded from: classes.dex */
public abstract class nii {
    public static final nfr a = new nfr("internal:health-checking-config");
    public static final nhw b = new nhw("internal:health-check-consumer-listener", null);
    public static final nhw c = new nhw("internal:disable-subchannel-reconnect", Boolean.FALSE);
    public static final nfr d = new nfr("internal:has-health-check-producer-listener");
    public static final nfr e = new nfr("io.grpc.IS_PETIOLE_POLICY");
    private int f;

    public nkf a(nie nieVar) {
        throw null;
    }

    public abstract void b(nkf nkfVar);

    public void c(nie nieVar) {
        int i = this.f;
        this.f = i + 1;
        if (i == 0) {
            a(nieVar);
        }
        this.f = 0;
    }

    public abstract void e();

    public void d() {
    }
}
