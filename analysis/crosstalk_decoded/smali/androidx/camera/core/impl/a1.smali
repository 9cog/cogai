.class public final synthetic Landroidx/camera/core/impl/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lb5/a;

.field public final synthetic f:Landroidx/concurrent/futures/c$a;

.field public final synthetic g:J


# direct methods
.method public synthetic constructor <init>(Lb5/a;Landroidx/concurrent/futures/c$a;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/impl/a1;->e:Lb5/a;

    iput-object p2, p0, Landroidx/camera/core/impl/a1;->f:Landroidx/concurrent/futures/c$a;

    iput-wide p3, p0, Landroidx/camera/core/impl/a1;->g:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/camera/core/impl/a1;->e:Lb5/a;

    iget-object v1, p0, Landroidx/camera/core/impl/a1;->f:Landroidx/concurrent/futures/c$a;

    iget-wide v2, p0, Landroidx/camera/core/impl/a1;->g:J

    invoke-static {v0, v1, v2, v3}, Landroidx/camera/core/impl/c1;->b(Lb5/a;Landroidx/concurrent/futures/c$a;J)V

    return-void
.end method
