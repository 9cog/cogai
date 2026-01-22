package androidx.webkit.internal;

import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
/* loaded from: classes.dex */
public class f1 {

    /* renamed from: a  reason: collision with root package name */
    private final WebSettingsBoundaryInterface f5359a;

    public f1(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f5359a = webSettingsBoundaryInterface;
    }

    public int a() {
        return this.f5359a.getDisabledActionModeMenuItems();
    }

    public boolean b() {
        return this.f5359a.getEnterpriseAuthenticationAppLinkPolicyEnabled();
    }

    public int c() {
        return this.f5359a.getForceDark();
    }

    public boolean d() {
        return this.f5359a.getOffscreenPreRaster();
    }

    public Set<String> e() {
        return this.f5359a.getRequestedWithHeaderOriginAllowList();
    }

    public boolean f() {
        return this.f5359a.getSafeBrowsingEnabled();
    }

    public boolean g() {
        return this.f5359a.isAlgorithmicDarkeningAllowed();
    }

    public void h(boolean z9) {
        this.f5359a.setAlgorithmicDarkeningAllowed(z9);
    }

    public void i(int i10) {
        this.f5359a.setDisabledActionModeMenuItems(i10);
    }

    public void j(boolean z9) {
        this.f5359a.setEnterpriseAuthenticationAppLinkPolicyEnabled(z9);
    }

    public void k(int i10) {
        this.f5359a.setForceDark(i10);
    }

    public void l(int i10) {
        this.f5359a.setForceDarkBehavior(i10);
    }

    public void m(boolean z9) {
        this.f5359a.setOffscreenPreRaster(z9);
    }

    public void n(Set<String> set) {
        this.f5359a.setRequestedWithHeaderOriginAllowList(set);
    }

    public void o(boolean z9) {
        this.f5359a.setSafeBrowsingEnabled(z9);
    }

    public void p(boolean z9) {
        this.f5359a.setWillSuppressErrorPage(z9);
    }

    public boolean q() {
        return this.f5359a.getWillSuppressErrorPage();
    }
}
