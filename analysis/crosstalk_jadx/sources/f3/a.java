package f3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
/* loaded from: classes.dex */
public class a extends c3.a {
    public static final Parcelable.Creator<a> CREATOR = new f();

    /* renamed from: i  reason: collision with root package name */
    private static final Comparator f8801i = new Comparator() { // from class: f3.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            y2.c cVar = (y2.c) obj;
            y2.c cVar2 = (y2.c) obj2;
            Parcelable.Creator<a> creator = a.CREATOR;
            return !cVar.b().equals(cVar2.b()) ? cVar.b().compareTo(cVar2.b()) : (cVar.c() > cVar2.c() ? 1 : (cVar.c() == cVar2.c() ? 0 : -1));
        }
    };

    /* renamed from: e  reason: collision with root package name */
    private final List f8802e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f8803f;

    /* renamed from: g  reason: collision with root package name */
    private final String f8804g;

    /* renamed from: h  reason: collision with root package name */
    private final String f8805h;

    public a(List list, boolean z9, String str, String str2) {
        b3.r.k(list);
        this.f8802e = list;
        this.f8803f = z9;
        this.f8804g = str;
        this.f8805h = str2;
    }

    public static a b(e3.f fVar) {
        return d(fVar.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(List list, boolean z9) {
        TreeSet treeSet = new TreeSet(f8801i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((z2.g) it.next()).a());
        }
        return new a(new ArrayList(treeSet), z9, null, null);
    }

    public List<y2.c> c() {
        return this.f8802e;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            return this.f8803f == aVar.f8803f && b3.q.a(this.f8802e, aVar.f8802e) && b3.q.a(this.f8804g, aVar.f8804g) && b3.q.a(this.f8805h, aVar.f8805h);
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(Boolean.valueOf(this.f8803f), this.f8802e, this.f8804g, this.f8805h);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int a10 = c3.c.a(parcel);
        c3.c.r(parcel, 1, c(), false);
        c3.c.c(parcel, 2, this.f8803f);
        c3.c.n(parcel, 3, this.f8804g, false);
        c3.c.n(parcel, 4, this.f8805h, false);
        c3.c.b(parcel, a10);
    }
}
