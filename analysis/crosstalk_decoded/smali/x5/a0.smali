.class public final synthetic Lx5/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx5/k;

.field public final synthetic f:Lw3/a;

.field public final synthetic g:Lw3/b;

.field public final synthetic h:Ljava/util/concurrent/Callable;

.field public final synthetic i:Lw3/m;


# direct methods
.method public synthetic constructor <init>(Lx5/k;Lw3/a;Lw3/b;Ljava/util/concurrent/Callable;Lw3/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx5/a0;->e:Lx5/k;

    iput-object p2, p0, Lx5/a0;->f:Lw3/a;

    iput-object p3, p0, Lx5/a0;->g:Lw3/b;

    iput-object p4, p0, Lx5/a0;->h:Ljava/util/concurrent/Callable;

    iput-object p5, p0, Lx5/a0;->i:Lw3/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lx5/a0;->e:Lx5/k;

    iget-object v1, p0, Lx5/a0;->f:Lw3/a;

    iget-object v2, p0, Lx5/a0;->g:Lw3/b;

    iget-object v3, p0, Lx5/a0;->h:Ljava/util/concurrent/Callable;

    iget-object v4, p0, Lx5/a0;->i:Lw3/m;

    invoke-virtual {v0, v1, v2, v3, v4}, Lx5/k;->g(Lw3/a;Lw3/b;Ljava/util/concurrent/Callable;Lw3/m;)V

    return-void
.end method
