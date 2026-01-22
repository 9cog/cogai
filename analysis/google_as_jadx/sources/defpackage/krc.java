package defpackage;
/* compiled from: PG */
/* renamed from: krc  reason: default package */
/* loaded from: classes.dex */
public enum krc {
    CONFIG_DEFAULT(kpx.CONFIG_PROGRESS_ILLUSTRATION_DEFAULT),
    CONFIG_ACCOUNT(kpx.CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT),
    CONFIG_CONNECTION(kpx.CONFIG_PROGRESS_ILLUSTRATION_CONNECTION),
    CONFIG_UPDATE(kpx.CONFIG_PROGRESS_ILLUSTRATION_UPDATE);

    krc(kpx kpxVar) {
        if (kpxVar.bz == 8) {
            return;
        }
        throw new IllegalArgumentException("Illustration progress only allow illustration resource");
    }
}
