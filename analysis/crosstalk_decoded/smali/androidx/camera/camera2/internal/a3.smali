.class public final synthetic Landroidx/camera/camera2/internal/a3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/c3;

.field public final synthetic f:Landroidx/camera/camera2/internal/w2;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/c3;Landroidx/camera/camera2/internal/w2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/a3;->e:Landroidx/camera/camera2/internal/c3;

    iput-object p2, p0, Landroidx/camera/camera2/internal/a3;->f:Landroidx/camera/camera2/internal/w2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/a3;->e:Landroidx/camera/camera2/internal/c3;

    iget-object v1, p0, Landroidx/camera/camera2/internal/a3;->f:Landroidx/camera/camera2/internal/w2;

    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/c3;->x(Landroidx/camera/camera2/internal/c3;Landroidx/camera/camera2/internal/w2;)V

    return-void
.end method
