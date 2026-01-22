package j$.nio.file.attribute;

import java.nio.file.attribute.UserPrincipalLookupService;
/* loaded from: classes2.dex */
public final /* synthetic */ class G {
    public final /* synthetic */ UserPrincipalLookupService a;

    private G(UserPrincipalLookupService userPrincipalLookupService) {
        this.a = userPrincipalLookupService;
    }

    public static /* synthetic */ G a(UserPrincipalLookupService userPrincipalLookupService) {
        if (userPrincipalLookupService == null) {
            return null;
        }
        return new G(userPrincipalLookupService);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        UserPrincipalLookupService userPrincipalLookupService = this.a;
        if (obj instanceof G) {
            obj = ((G) obj).a;
        }
        return userPrincipalLookupService.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
