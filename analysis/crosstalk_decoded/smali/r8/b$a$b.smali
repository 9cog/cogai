.class final Lr8/b$a$b;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr8/b$a;->b(Lo7/r;Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/lang/Throwable;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lr8/b;

.field final synthetic f:Lr8/b$a;


# direct methods
.method constructor <init>(Lr8/b;Lr8/b$a;)V
    .locals 0

    iput-object p1, p0, Lr8/b$a$b;->e:Lr8/b;

    iput-object p2, p0, Lr8/b$a$b;->f:Lr8/b$a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    invoke-static {}, Lr8/b;->l()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object p1

    iget-object v0, p0, Lr8/b$a$b;->e:Lr8/b;

    iget-object v1, p0, Lr8/b$a$b;->f:Lr8/b$a;

    iget-object v1, v1, Lr8/b$a;->f:Ljava/lang/Object;

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lr8/b$a$b;->e:Lr8/b;

    iget-object v0, p0, Lr8/b$a$b;->f:Lr8/b$a;

    iget-object v0, v0, Lr8/b$a;->f:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Lr8/b;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lr8/b$a$b;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
