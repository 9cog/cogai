package defpackage;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: fam  reason: default package */
/* loaded from: classes.dex */
public final class fam extends LauncherApps.Callback {
    private final nco a;
    private final List b;
    private final ReentrantReadWriteLock c;

    public fam(nco ncoVar) {
        ogo.e(ncoVar, "predictionTrigger");
        this.a = ncoVar;
        this.b = new ArrayList();
        this.c = new ReentrantReadWriteLock();
    }

    public final void a(fal falVar) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.c;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.b.add(falVar);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageAdded(String str, UserHandle userHandle) {
        if (userHandle != null && str != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    falVar.a(str, userHandle.getIdentifier());
                }
                readLock.unlock();
                ((ofi) this.a.a()).a();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageChanged(String str, UserHandle userHandle) {
        if (userHandle != null && str != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    falVar.b(str, userHandle.getIdentifier());
                }
            } finally {
                readLock.unlock();
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageRemoved(String str, UserHandle userHandle) {
        ogo.e(str, "packageName");
        ogo.e(userHandle, "user");
        ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
        readLock.lock();
        try {
            for (fal falVar : this.b) {
                falVar.c(str, userHandle.getIdentifier());
            }
            readLock.unlock();
            ((ofi) this.a.a()).a();
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
        if (userHandle != null && strArr != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    userHandle.getIdentifier();
                    falVar.e();
                }
            } finally {
                readLock.unlock();
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesSuspended(String[] strArr, UserHandle userHandle) {
        if (userHandle != null && strArr != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    userHandle.getIdentifier();
                    falVar.g();
                }
                readLock.unlock();
                ((ofi) this.a.a()).a();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
        if (userHandle != null && strArr != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    userHandle.getIdentifier();
                    falVar.f();
                }
            } finally {
                readLock.unlock();
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnsuspended(String[] strArr, UserHandle userHandle) {
        if (userHandle != null && strArr != null) {
            ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
            readLock.lock();
            try {
                for (fal falVar : this.b) {
                    userHandle.getIdentifier();
                    falVar.h();
                }
                readLock.unlock();
                ((ofi) this.a.a()).a();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onShortcutsChanged(String str, List list, UserHandle userHandle) {
        ogo.e(str, "packageName");
        ogo.e(list, "shortcuts");
        ogo.e(userHandle, "user");
        super.onShortcutsChanged(str, list, userHandle);
        ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
        readLock.lock();
        try {
            for (fal falVar : this.b) {
                falVar.d(str, list, userHandle.getIdentifier());
            }
        } finally {
            readLock.unlock();
        }
    }
}
