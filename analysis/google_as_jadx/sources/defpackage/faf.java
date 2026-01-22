package defpackage;

import android.net.wifi.SupplicantState;
/* compiled from: PG */
/* renamed from: faf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class faf {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[SupplicantState.values().length];
        try {
            iArr[SupplicantState.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SupplicantState.COMPLETED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
