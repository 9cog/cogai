.class final Lr8/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li8/l;
.implements Li8/o2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Li8/l<",
        "Lo7/r;",
        ">;",
        "Li8/o2;"
    }
.end annotation


# instance fields
.field public final e:Li8/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/m<",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/lang/Object;

.field final synthetic g:Lr8/b;


# direct methods
.method public constructor <init>(Lr8/b;Li8/m;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/m<",
            "-",
            "Lo7/r;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lr8/b$a;->g:Lr8/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lr8/b$a;->e:Li8/m;

    iput-object p3, p0, Lr8/b$a;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Lo7/r;Ly7/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo7/r;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Lr8/b;->l()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object p2

    iget-object v0, p0, Lr8/b$a;->g:Lr8/b;

    iget-object v1, p0, Lr8/b$a;->f:Ljava/lang/Object;

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p2, p0, Lr8/b$a;->e:Li8/m;

    new-instance v0, Lr8/b$a$a;

    iget-object v1, p0, Lr8/b$a;->g:Lr8/b;

    invoke-direct {v0, v1, p0}, Lr8/b$a$a;-><init>(Lr8/b;Lr8/b$a;)V

    invoke-virtual {p2, p1, v0}, Li8/m;->g(Ljava/lang/Object;Ly7/l;)V

    return-void
.end method

.method public b(Lo7/r;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo7/r;",
            "Ljava/lang/Object;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object p3, p0, Lr8/b$a;->g:Lr8/b;

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    new-instance v1, Lr8/b$a$b;

    invoke-direct {v1, p3, p0}, Lr8/b$a$b;-><init>(Lr8/b;Lr8/b$a;)V

    invoke-virtual {v0, p1, p2, v1}, Li8/m;->d(Ljava/lang/Object;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {}, Lr8/b;->l()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object p2

    iget-object p3, p0, Lr8/b$a;->g:Lr8/b;

    iget-object v0, p0, Lr8/b$a;->f:Ljava/lang/Object;

    invoke-virtual {p2, p3, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method public bridge synthetic d(Ljava/lang/Object;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo7/r;

    invoke-virtual {p0, p1, p2, p3}, Lr8/b$a;->b(Lo7/r;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e(Ln8/e0;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln8/e0<",
            "*>;I)V"
        }
    .end annotation

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    invoke-virtual {v0, p1, p2}, Li8/m;->e(Ln8/e0;I)V

    return-void
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ly7/l;)V
    .locals 0

    check-cast p1, Lo7/r;

    invoke-virtual {p0, p1, p2}, Lr8/b$a;->a(Lo7/r;Ly7/l;)V

    return-void
.end method

.method public getContext()Lq7/g;
    .locals 1

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    invoke-virtual {v0}, Li8/m;->getContext()Lq7/g;

    move-result-object v0

    return-object v0
.end method

.method public j(Ly7/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    invoke-virtual {v0, p1}, Li8/m;->j(Ly7/l;)V

    return-void
.end method

.method public k(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    invoke-virtual {v0, p1}, Li8/m;->k(Ljava/lang/Object;)V

    return-void
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lr8/b$a;->e:Li8/m;

    invoke-virtual {v0, p1}, Li8/m;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
