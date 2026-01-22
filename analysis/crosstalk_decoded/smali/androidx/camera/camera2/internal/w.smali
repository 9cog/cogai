.class public final synthetic Landroidx/camera/camera2/internal/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/h0;

.field public final synthetic f:Landroidx/camera/camera2/internal/w1;

.field public final synthetic g:Landroidx/camera/core/impl/x0;

.field public final synthetic h:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/h0;Landroidx/camera/camera2/internal/w1;Landroidx/camera/core/impl/x0;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/w;->e:Landroidx/camera/camera2/internal/h0;

    iput-object p2, p0, Landroidx/camera/camera2/internal/w;->f:Landroidx/camera/camera2/internal/w1;

    iput-object p3, p0, Landroidx/camera/camera2/internal/w;->g:Landroidx/camera/core/impl/x0;

    iput-object p4, p0, Landroidx/camera/camera2/internal/w;->h:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/camera/camera2/internal/w;->e:Landroidx/camera/camera2/internal/h0;

    iget-object v1, p0, Landroidx/camera/camera2/internal/w;->f:Landroidx/camera/camera2/internal/w1;

    iget-object v2, p0, Landroidx/camera/camera2/internal/w;->g:Landroidx/camera/core/impl/x0;

    iget-object v3, p0, Landroidx/camera/camera2/internal/w;->h:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2, v3}, Landroidx/camera/camera2/internal/h0;->v(Landroidx/camera/camera2/internal/h0;Landroidx/camera/camera2/internal/w1;Landroidx/camera/core/impl/x0;Ljava/lang/Runnable;)V

    return-void
.end method
