.class public final synthetic Landroidx/camera/core/impl/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ljava/util/concurrent/Executor;

.field public final synthetic f:Lb5/a;

.field public final synthetic g:Landroidx/concurrent/futures/c$a;

.field public final synthetic h:J


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;Lb5/a;Landroidx/concurrent/futures/c$a;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/impl/y0;->e:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Landroidx/camera/core/impl/y0;->f:Lb5/a;

    iput-object p3, p0, Landroidx/camera/core/impl/y0;->g:Landroidx/concurrent/futures/c$a;

    iput-wide p4, p0, Landroidx/camera/core/impl/y0;->h:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Landroidx/camera/core/impl/y0;->e:Ljava/util/concurrent/Executor;

    iget-object v1, p0, Landroidx/camera/core/impl/y0;->f:Lb5/a;

    iget-object v2, p0, Landroidx/camera/core/impl/y0;->g:Landroidx/concurrent/futures/c$a;

    iget-wide v3, p0, Landroidx/camera/core/impl/y0;->h:J

    invoke-static {v0, v1, v2, v3, v4}, Landroidx/camera/core/impl/c1;->d(Ljava/util/concurrent/Executor;Lb5/a;Landroidx/concurrent/futures/c$a;J)V

    return-void
.end method
