.class public final synthetic Landroidx/camera/camera2/internal/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/h0;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Landroidx/camera/core/impl/h2;

.field public final synthetic h:Landroidx/camera/core/impl/u2;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/h0;Ljava/lang/String;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/u2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/d0;->e:Landroidx/camera/camera2/internal/h0;

    iput-object p2, p0, Landroidx/camera/camera2/internal/d0;->f:Ljava/lang/String;

    iput-object p3, p0, Landroidx/camera/camera2/internal/d0;->g:Landroidx/camera/core/impl/h2;

    iput-object p4, p0, Landroidx/camera/camera2/internal/d0;->h:Landroidx/camera/core/impl/u2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/camera/camera2/internal/d0;->e:Landroidx/camera/camera2/internal/h0;

    iget-object v1, p0, Landroidx/camera/camera2/internal/d0;->f:Ljava/lang/String;

    iget-object v2, p0, Landroidx/camera/camera2/internal/d0;->g:Landroidx/camera/core/impl/h2;

    iget-object v3, p0, Landroidx/camera/camera2/internal/d0;->h:Landroidx/camera/core/impl/u2;

    invoke-static {v0, v1, v2, v3}, Landroidx/camera/camera2/internal/h0;->u(Landroidx/camera/camera2/internal/h0;Ljava/lang/String;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/u2;)V

    return-void
.end method
