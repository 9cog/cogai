package defpackage;

import android.content.pm.PackageManager;
import j$.util.OptionalLong;
/* compiled from: PG */
/* renamed from: edd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class edd {
    static {
        OptionalLong optionalLong = ede.b;
    }

    public static boolean a(ede edeVar, String str, long j, long j2) {
        OptionalLong optionalLong;
        try {
            optionalLong = OptionalLong.of(((edw) edeVar).a.d.getPackageManager().getPackageInfo(str, 0).getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
            optionalLong = ede.b;
        }
        if (!optionalLong.isPresent()) {
            return false;
        }
        if (!optionalLong.equals(ede.c)) {
            if (j != 0 && optionalLong.getAsLong() < j) {
                return false;
            }
            if (j2 != 0) {
                if (optionalLong.getAsLong() > j2) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }
}
