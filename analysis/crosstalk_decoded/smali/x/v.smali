.class public final synthetic Lx/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx/w;

.field public final synthetic f:Ljava/util/concurrent/Executor;

.field public final synthetic g:J

.field public final synthetic h:Landroidx/concurrent/futures/c$a;


# direct methods
.method public synthetic constructor <init>(Lx/w;Ljava/util/concurrent/Executor;JLandroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/v;->e:Lx/w;

    iput-object p2, p0, Lx/v;->f:Ljava/util/concurrent/Executor;

    iput-wide p3, p0, Lx/v;->g:J

    iput-object p5, p0, Lx/v;->h:Landroidx/concurrent/futures/c$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lx/v;->e:Lx/w;

    iget-object v1, p0, Lx/v;->f:Ljava/util/concurrent/Executor;

    iget-wide v2, p0, Lx/v;->g:J

    iget-object v4, p0, Lx/v;->h:Landroidx/concurrent/futures/c$a;

    invoke-static {v0, v1, v2, v3, v4}, Lx/w;->c(Lx/w;Ljava/util/concurrent/Executor;JLandroidx/concurrent/futures/c$a;)V

    return-void
.end method
