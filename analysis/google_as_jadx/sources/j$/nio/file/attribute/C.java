package j$.nio.file.attribute;

import java.nio.file.attribute.UserDefinedFileAttributeView;
/* loaded from: classes2.dex */
public final /* synthetic */ class C implements FileAttributeView {
    public final /* synthetic */ UserDefinedFileAttributeView a;

    private /* synthetic */ C(UserDefinedFileAttributeView userDefinedFileAttributeView) {
        this.a = userDefinedFileAttributeView;
    }

    public static /* synthetic */ C c(UserDefinedFileAttributeView userDefinedFileAttributeView) {
        if (userDefinedFileAttributeView == null) {
            return null;
        }
        return new C(userDefinedFileAttributeView);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        UserDefinedFileAttributeView userDefinedFileAttributeView = this.a;
        if (obj instanceof C) {
            obj = ((C) obj).a;
        }
        return userDefinedFileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.attribute.FileAttributeView
    public final /* synthetic */ String name() {
        String name;
        name = this.a.name();
        return name;
    }
}
