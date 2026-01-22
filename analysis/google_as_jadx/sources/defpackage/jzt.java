package defpackage;

import android.net.Uri;
import com.google.android.libraries.storage.protostore.MappedCounterCacheVersion;
/* compiled from: PG */
/* renamed from: jzt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzt implements lzc {
    public final /* synthetic */ jzx a;
    private final /* synthetic */ int b;

    public /* synthetic */ jzt(jzx jzxVar, int i) {
        this.b = i;
        this.a = jzxVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            jzx jzxVar = this.a;
            jzxVar.f((Uri) mgb.P(jzxVar.a), obj, (MappedCounterCacheVersion) mgb.P(jzxVar.e.c()));
            return mai.a;
        }
        Uri uri = (Uri) obj;
        return this.a.e.c();
    }
}
