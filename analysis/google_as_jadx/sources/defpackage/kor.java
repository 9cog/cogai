package defpackage;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: kor  reason: default package */
/* loaded from: classes.dex */
public final class kor {
    public int a;
    public boolean b;
    public final Object c;

    public kor(FloatingActionButton floatingActionButton) {
        this.b = false;
        this.a = 0;
        this.c = floatingActionButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(pac pacVar) {
        if (pacVar != null && ((WeakReference) this.c).get() == pacVar) {
            return true;
        }
        return false;
    }

    public kor(int i, pac pacVar) {
        this.c = new WeakReference(pacVar);
        this.a = i;
    }
}
