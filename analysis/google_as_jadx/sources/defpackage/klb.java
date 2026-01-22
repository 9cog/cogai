package defpackage;

import android.view.View;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: klb  reason: default package */
/* loaded from: classes.dex */
final class klb implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return ((View) obj).getTop() - ((View) obj2).getTop();
    }
}
