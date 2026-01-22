package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ito  reason: default package */
/* loaded from: classes.dex */
final class ito implements itl {
    private final /* synthetic */ int a;

    public ito(int i) {
        this.a = i;
    }

    @Override // defpackage.itl
    public final /* synthetic */ itk a(Context context, Executor executor, ilm ilmVar) {
        if (this.a != 0) {
            return new iti(context, executor, ilmVar);
        }
        return new itn(executor);
    }
}
