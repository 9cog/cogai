.class public final synthetic Landroidx/camera/camera2/internal/compat/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/compat/k$c;

.field public final synthetic f:Landroid/hardware/camera2/CameraCaptureSession;

.field public final synthetic g:Landroid/view/Surface;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/compat/k$c;Landroid/hardware/camera2/CameraCaptureSession;Landroid/view/Surface;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/compat/y;->e:Landroidx/camera/camera2/internal/compat/k$c;

    iput-object p2, p0, Landroidx/camera/camera2/internal/compat/y;->f:Landroid/hardware/camera2/CameraCaptureSession;

    iput-object p3, p0, Landroidx/camera/camera2/internal/compat/y;->g:Landroid/view/Surface;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/compat/y;->e:Landroidx/camera/camera2/internal/compat/k$c;

    iget-object v1, p0, Landroidx/camera/camera2/internal/compat/y;->f:Landroid/hardware/camera2/CameraCaptureSession;

    iget-object v2, p0, Landroidx/camera/camera2/internal/compat/y;->g:Landroid/view/Surface;

    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/compat/k$c;->a(Landroidx/camera/camera2/internal/compat/k$c;Landroid/hardware/camera2/CameraCaptureSession;Landroid/view/Surface;)V

    return-void
.end method
