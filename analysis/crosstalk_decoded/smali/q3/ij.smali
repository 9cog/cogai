.class public abstract Lq3/ij;
.super Lq3/t;
.source "SourceFile"

# interfaces
.implements Lq3/jj;


# direct methods
.method public static g(Landroid/os/IBinder;)Lq3/jj;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lq3/jj;

    if-eqz v1, :cond_1

    check-cast v0, Lq3/jj;

    return-object v0

    :cond_1
    new-instance v0, Lq3/hj;

    invoke-direct {v0, p0}, Lq3/hj;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
