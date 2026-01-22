package j$.nio.file;

import java.nio.file.CopyOption;
import java.nio.file.StandardCopyOption;
/* renamed from: j$.nio.file.c  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0012c implements CopyOption {
    public final /* synthetic */ InterfaceC0013d a;

    private /* synthetic */ C0012c(InterfaceC0013d interfaceC0013d) {
        this.a = interfaceC0013d;
    }

    public static /* synthetic */ CopyOption a(InterfaceC0013d interfaceC0013d) {
        StandardCopyOption standardCopyOption;
        StandardCopyOption standardCopyOption2;
        StandardCopyOption standardCopyOption3;
        java.nio.file.LinkOption linkOption;
        if (interfaceC0013d == null) {
            return null;
        }
        if (interfaceC0013d instanceof C0011b) {
            return ((C0011b) interfaceC0013d).a;
        }
        if (interfaceC0013d instanceof LinkOption) {
            LinkOption linkOption2 = (LinkOption) interfaceC0013d;
            linkOption = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            return linkOption;
        } else if (interfaceC0013d instanceof K) {
            K k = (K) interfaceC0013d;
            if (k == K.REPLACE_EXISTING) {
                standardCopyOption3 = StandardCopyOption.REPLACE_EXISTING;
                return standardCopyOption3;
            } else if (k == K.COPY_ATTRIBUTES) {
                standardCopyOption2 = StandardCopyOption.COPY_ATTRIBUTES;
                return standardCopyOption2;
            } else {
                standardCopyOption = StandardCopyOption.ATOMIC_MOVE;
                return standardCopyOption;
            }
        } else {
            return new C0012c(interfaceC0013d);
        }
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC0013d interfaceC0013d = this.a;
        if (obj instanceof C0012c) {
            obj = ((C0012c) obj).a;
        }
        return interfaceC0013d.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
