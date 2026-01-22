package j$.nio.file.attribute;

import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.UserDefinedFileAttributeView;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class q {
    public static /* bridge */ /* synthetic */ AclFileAttributeView g(Object obj) {
        return (AclFileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ FileOwnerAttributeView i(Object obj) {
        return (FileOwnerAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ GroupPrincipal j(Object obj) {
        return (GroupPrincipal) obj;
    }

    public static /* bridge */ /* synthetic */ UserDefinedFileAttributeView m(Object obj) {
        return (UserDefinedFileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ boolean q(Object obj) {
        return obj instanceof FileOwnerAttributeView;
    }

    public static /* bridge */ /* synthetic */ boolean u(Object obj) {
        return obj instanceof UserDefinedFileAttributeView;
    }

    public static /* bridge */ /* synthetic */ boolean w(Object obj) {
        return obj instanceof AclFileAttributeView;
    }

    public static /* bridge */ /* synthetic */ boolean y(Object obj) {
        return obj instanceof GroupPrincipal;
    }
}
