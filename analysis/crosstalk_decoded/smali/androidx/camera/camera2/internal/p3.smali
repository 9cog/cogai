.class public final synthetic Landroidx/camera/camera2/internal/p3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/t3;

.field public final synthetic f:Landroidx/concurrent/futures/c$a;

.field public final synthetic g:Lx/n1;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/t3;Landroidx/concurrent/futures/c$a;Lx/n1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/p3;->e:Landroidx/camera/camera2/internal/t3;

    iput-object p2, p0, Landroidx/camera/camera2/internal/p3;->f:Landroidx/concurrent/futures/c$a;

    iput-object p3, p0, Landroidx/camera/camera2/internal/p3;->g:Lx/n1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/p3;->e:Landroidx/camera/camera2/internal/t3;

    iget-object v1, p0, Landroidx/camera/camera2/internal/p3;->f:Landroidx/concurrent/futures/c$a;

    iget-object v2, p0, Landroidx/camera/camera2/internal/p3;->g:Lx/n1;

    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/t3;->d(Landroidx/camera/camera2/internal/t3;Landroidx/concurrent/futures/c$a;Lx/n1;)V

    return-void
.end method
