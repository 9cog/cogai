.class public abstract Lt3/b0;
.super Lo3/d;
.source "SourceFile"

# interfaces
.implements Lt3/c0;


# direct methods
.method public static j(Landroid/os/IBinder;)Lt3/c0;
    .locals 2

    const-string v0, "com.google.android.gms.location.ILocationListener"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lt3/c0;

    if-eqz v1, :cond_0

    check-cast v0, Lt3/c0;

    return-object v0

    :cond_0
    new-instance v0, Lt3/a0;

    invoke-direct {v0, p0}, Lt3/a0;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
