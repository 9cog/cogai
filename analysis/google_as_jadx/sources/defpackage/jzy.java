package defpackage;

import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: jzy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzy implements Callable {
    public final /* synthetic */ kac a;
    private final /* synthetic */ int b;

    public /* synthetic */ jzy(kac kacVar, int i) {
        this.b = i;
        this.a = kacVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.b != 0) {
            kac kacVar = this.a;
            Set<String> keySet = kacVar.e.getAll().keySet();
            SharedPreferences.Editor edit = kacVar.e.edit();
            for (String str : keySet) {
                edit.remove(str);
            }
            if (edit.commit()) {
                return null;
            }
            throw new IOException("Failed to remove migrated SharedPreferences keys: ".concat(String.valueOf(kacVar.c)));
        }
        kac kacVar2 = this.a;
        kacVar2.e = kacVar2.a.getSharedPreferences(kacVar2.c, 0);
        return Boolean.valueOf(!kacVar2.e.getAll().isEmpty());
    }
}
