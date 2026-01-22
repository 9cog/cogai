package j2;

import java.util.List;
/* loaded from: classes.dex */
final class d extends j {

    /* renamed from: a  reason: collision with root package name */
    private final List<m> f10885a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(List<m> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f10885a = list;
    }

    @Override // j2.j
    public List<m> c() {
        return this.f10885a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f10885a.equals(((j) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f10885a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f10885a + "}";
    }
}
