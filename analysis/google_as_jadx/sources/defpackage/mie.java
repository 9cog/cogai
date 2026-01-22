package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: mie  reason: default package */
/* loaded from: classes.dex */
final class mie extends kyz {
    @Override // defpackage.kyz
    protected final /* bridge */ /* synthetic */ int a(Object obj) {
        tv tvVar = (tv) obj;
        return Arrays.hashCode(new Object[]{tvVar.d, tvVar.a, tvVar.c});
    }

    @Override // defpackage.kyz
    protected final /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        tv tvVar = (tv) obj;
        tv tvVar2 = (tv) obj2;
        if (a.m(tvVar.d, tvVar2.d) && TextUtils.equals(tvVar.a, tvVar2.a) && a.m(tvVar.c, tvVar2.c)) {
            return true;
        }
        return false;
    }
}
