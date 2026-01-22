.class public final Lb3/y0;
.super Lb3/r0;
.source "SourceFile"


# instance fields
.field private f:Lb3/c;

.field private final g:I


# direct methods
.method public constructor <init>(Lb3/c;I)V
    .locals 0

    invoke-direct {p0}, Lb3/r0;-><init>()V

    iput-object p1, p0, Lb3/y0;->f:Lb3/c;

    iput p2, p0, Lb3/y0;->g:I

    return-void
.end method


# virtual methods
.method public final Y(ILandroid/os/Bundle;)V
    .locals 1

    new-instance p1, Ljava/lang/Exception;

    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    const-string p2, "GmsClient"

    const-string v0, "received deprecated onAccountValidationComplete callback, ignoring"

    invoke-static {p2, v0, p1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method public final p0(ILandroid/os/IBinder;Lb3/c1;)V
    .locals 2

    iget-object v0, p0, Lb3/y0;->f:Lb3/c;

    const-string v1, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService"

    invoke-static {v0, v1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p3}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0, p3}, Lb3/c;->a0(Lb3/c;Lb3/c1;)V

    iget-object p3, p3, Lb3/c1;->e:Landroid/os/Bundle;

    invoke-virtual {p0, p1, p2, p3}, Lb3/y0;->y0(ILandroid/os/IBinder;Landroid/os/Bundle;)V

    return-void
.end method

.method public final y0(ILandroid/os/IBinder;Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lb3/y0;->f:Lb3/c;

    const-string v1, "onPostInitComplete can be called only once per call to getRemoteService"

    invoke-static {v0, v1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lb3/y0;->f:Lb3/c;

    iget v1, p0, Lb3/y0;->g:I

    invoke-virtual {v0, p1, p2, p3, v1}, Lb3/c;->M(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    const/4 p1, 0x0

    iput-object p1, p0, Lb3/y0;->f:Lb3/c;

    return-void
.end method
