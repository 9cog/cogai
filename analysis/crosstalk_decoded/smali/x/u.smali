.class public final synthetic Lx/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx/w;

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Ljava/util/concurrent/Executor;

.field public final synthetic h:Landroidx/concurrent/futures/c$a;

.field public final synthetic i:J


# direct methods
.method public synthetic constructor <init>(Lx/w;Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/concurrent/futures/c$a;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/u;->e:Lx/w;

    iput-object p2, p0, Lx/u;->f:Landroid/content/Context;

    iput-object p3, p0, Lx/u;->g:Ljava/util/concurrent/Executor;

    iput-object p4, p0, Lx/u;->h:Landroidx/concurrent/futures/c$a;

    iput-wide p5, p0, Lx/u;->i:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lx/u;->e:Lx/w;

    iget-object v1, p0, Lx/u;->f:Landroid/content/Context;

    iget-object v2, p0, Lx/u;->g:Ljava/util/concurrent/Executor;

    iget-object v3, p0, Lx/u;->h:Landroidx/concurrent/futures/c$a;

    iget-wide v4, p0, Lx/u;->i:J

    invoke-static/range {v0 .. v5}, Lx/w;->b(Lx/w;Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/concurrent/futures/c$a;J)V

    return-void
.end method
