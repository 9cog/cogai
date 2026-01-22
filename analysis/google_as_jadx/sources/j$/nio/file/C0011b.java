package j$.nio.file;

import java.nio.file.CopyOption;
import java.nio.file.StandardCopyOption;
/* renamed from: j$.nio.file.b  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0011b implements InterfaceC0013d {
    public final /* synthetic */ CopyOption a;

    private /* synthetic */ C0011b(CopyOption copyOption) {
        this.a = copyOption;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v3, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v4, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.nio.file.LinkOption, j$.nio.file.d] */
    public static /* synthetic */ InterfaceC0013d a(CopyOption copyOption) {
        ?? r1;
        ?? r12;
        ?? r13;
        ?? r14;
        if (copyOption == null) {
            return null;
        }
        if (copyOption instanceof C0012c) {
            return ((C0012c) copyOption).a;
        }
        if (copyOption instanceof LinkOption) {
            LinkOption linkOption = (LinkOption) copyOption;
            r14 = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            return r14;
        } else if (copyOption instanceof K) {
            K k = (K) copyOption;
            if (k == K.REPLACE_EXISTING) {
                r13 = StandardCopyOption.REPLACE_EXISTING;
                return r13;
            } else if (k == K.COPY_ATTRIBUTES) {
                r12 = StandardCopyOption.COPY_ATTRIBUTES;
                return r12;
            } else {
                r1 = StandardCopyOption.ATOMIC_MOVE;
                return r1;
            }
        } else {
            return new C0011b(copyOption);
        }
    }

    public final /* synthetic */ boolean equals(Object obj) {
        CopyOption copyOption = this.a;
        if (obj instanceof C0011b) {
            obj = ((C0011b) obj).a;
        }
        return copyOption.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
