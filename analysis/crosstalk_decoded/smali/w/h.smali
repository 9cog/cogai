.class public final Lw/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Landroidx/camera/camera2/internal/l0;


# direct methods
.method public constructor <init>(Landroidx/camera/camera2/internal/l0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw/h;->a:Landroidx/camera/camera2/internal/l0;

    return-void
.end method

.method public static a(Lx/p;)Lw/h;
    .locals 2

    check-cast p0, Landroidx/camera/core/impl/f0;

    invoke-interface {p0}, Landroidx/camera/core/impl/f0;->d()Landroidx/camera/core/impl/f0;

    move-result-object p0

    instance-of v0, p0, Landroidx/camera/camera2/internal/l0;

    const-string v1, "CameraInfo doesn\'t contain Camera2 implementation."

    invoke-static {v0, v1}, Lw0/h;->b(ZLjava/lang/Object;)V

    check-cast p0, Landroidx/camera/camera2/internal/l0;

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/l0;->m()Lw/h;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lw/h;->a:Landroidx/camera/camera2/internal/l0;

    invoke-virtual {v0}, Landroidx/camera/camera2/internal/l0;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
