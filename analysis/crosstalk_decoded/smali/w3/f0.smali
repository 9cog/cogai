.class final Lw3/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/h;
.implements Lw3/g;
.implements Lw3/e;
.implements Lw3/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        "TContinuationResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lw3/h<",
        "TTContinuationResult;>;",
        "Lw3/g;",
        "Lw3/e;",
        "Lw3/g0;"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:Lw3/k;

.field private final c:Lw3/l0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lw3/k;Lw3/l0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw3/f0;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lw3/f0;->b:Lw3/k;

    iput-object p3, p0, Lw3/f0;->c:Lw3/l0;

    return-void
.end method

.method static bridge synthetic e(Lw3/f0;)Lw3/k;
    .locals 0

    iget-object p0, p0, Lw3/f0;->b:Lw3/k;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTContinuationResult;)V"
        }
    .end annotation

    iget-object v0, p0, Lw3/f0;->c:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->p(Ljava/lang/Object;)V

    return-void
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, Lw3/f0;->c:Lw3/l0;

    invoke-virtual {v0}, Lw3/l0;->q()Z

    return-void
.end method

.method public final c(Lw3/l;)V
    .locals 1

    new-instance v0, Lw3/e0;

    invoke-direct {v0, p0, p1}, Lw3/e0;-><init>(Lw3/f0;Lw3/l;)V

    iget-object p1, p0, Lw3/f0;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final d(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Lw3/f0;->c:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-void
.end method
