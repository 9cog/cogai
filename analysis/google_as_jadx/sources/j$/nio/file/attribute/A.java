package j$.nio.file.attribute;

import j$.nio.file.AbstractC0022m;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.UserPrincipal;
import java.util.Set;
/* loaded from: classes2.dex */
public final /* synthetic */ class A implements PosixFileAttributes {
    public final /* synthetic */ java.nio.file.attribute.PosixFileAttributes a;

    private /* synthetic */ A(java.nio.file.attribute.PosixFileAttributes posixFileAttributes) {
        this.a = posixFileAttributes;
    }

    public static /* synthetic */ PosixFileAttributes a(java.nio.file.attribute.PosixFileAttributes posixFileAttributes) {
        if (posixFileAttributes == null) {
            return null;
        }
        return posixFileAttributes instanceof B ? ((B) posixFileAttributes).a : new A(posixFileAttributes);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ x creationTime() {
        FileTime creationTime;
        creationTime = this.a.creationTime();
        return p.b(creationTime);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.nio.file.attribute.PosixFileAttributes posixFileAttributes = this.a;
        if (obj instanceof A) {
            obj = ((A) obj).a;
        }
        return posixFileAttributes.equals(obj);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        Object fileKey;
        fileKey = this.a.fileKey();
        return fileKey;
    }

    @Override // j$.nio.file.attribute.PosixFileAttributes
    public final /* synthetic */ y group() {
        GroupPrincipal group;
        group = this.a.group();
        return y.a(group);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        boolean isDirectory;
        isDirectory = this.a.isDirectory();
        return isDirectory;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        boolean isOther;
        isOther = this.a.isOther();
        return isOther;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        boolean isRegularFile;
        isRegularFile = this.a.isRegularFile();
        return isRegularFile;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        boolean isSymbolicLink;
        isSymbolicLink = this.a.isSymbolicLink();
        return isSymbolicLink;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ x lastAccessTime() {
        FileTime lastAccessTime;
        lastAccessTime = this.a.lastAccessTime();
        return p.b(lastAccessTime);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ x lastModifiedTime() {
        FileTime lastModifiedTime;
        lastModifiedTime = this.a.lastModifiedTime();
        return p.b(lastModifiedTime);
    }

    @Override // j$.nio.file.attribute.PosixFileAttributes
    public final /* synthetic */ F owner() {
        UserPrincipal owner;
        owner = this.a.owner();
        return D.a(owner);
    }

    @Override // j$.nio.file.attribute.PosixFileAttributes
    public final /* synthetic */ Set permissions() {
        Set permissions;
        permissions = this.a.permissions();
        return AbstractC0022m.h(permissions);
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        long size;
        size = this.a.size();
        return size;
    }
}
