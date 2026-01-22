.class public final synthetic Landroidx/camera/camera2/internal/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/impl/h2$c;

.field public final synthetic f:Landroidx/camera/core/impl/h2;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/impl/h2$c;Landroidx/camera/core/impl/h2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/c0;->e:Landroidx/camera/core/impl/h2$c;

    iput-object p2, p0, Landroidx/camera/camera2/internal/c0;->f:Landroidx/camera/core/impl/h2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/c0;->e:Landroidx/camera/core/impl/h2$c;

    iget-object v1, p0, Landroidx/camera/camera2/internal/c0;->f:Landroidx/camera/core/impl/h2;

    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/h0;->w(Landroidx/camera/core/impl/h2$c;Landroidx/camera/core/impl/h2;)V

    return-void
.end method
