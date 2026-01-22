.class public final synthetic Landroidx/camera/camera2/internal/compat/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/compat/k$b;

.field public final synthetic f:Landroid/hardware/camera2/CameraCaptureSession;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/compat/k$b;Landroid/hardware/camera2/CameraCaptureSession;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/compat/l;->e:Landroidx/camera/camera2/internal/compat/k$b;

    iput-object p2, p0, Landroidx/camera/camera2/internal/compat/l;->f:Landroid/hardware/camera2/CameraCaptureSession;

    iput p3, p0, Landroidx/camera/camera2/internal/compat/l;->g:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/compat/l;->e:Landroidx/camera/camera2/internal/compat/k$b;

    iget-object v1, p0, Landroidx/camera/camera2/internal/compat/l;->f:Landroid/hardware/camera2/CameraCaptureSession;

    iget v2, p0, Landroidx/camera/camera2/internal/compat/l;->g:I

    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/compat/k$b;->c(Landroidx/camera/camera2/internal/compat/k$b;Landroid/hardware/camera2/CameraCaptureSession;I)V

    return-void
.end method
