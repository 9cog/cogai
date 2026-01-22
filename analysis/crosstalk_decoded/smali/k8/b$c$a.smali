.class final Lk8/b$c$a;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/b$c;->a(Lq8/b;Ljava/lang/Object;Ljava/lang/Object;)Ly7/l;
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
.field final synthetic e:Ljava/lang/Object;

.field final synthetic f:Lk8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/b<",
            "TE;>;"
        }
    .end annotation
.end field

.field final synthetic g:Lq8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq8/b<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/lang/Object;Lk8/b;Lq8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lk8/b<",
            "TE;>;",
            "Lq8/b<",
            "*>;)V"
        }
    .end annotation

    iput-object p1, p0, Lk8/b$c$a;->e:Ljava/lang/Object;

    iput-object p2, p0, Lk8/b$c$a;->f:Lk8/b;

    iput-object p3, p0, Lk8/b$c$a;->g:Lq8/b;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, Lk8/b$c$a;->e:Ljava/lang/Object;

    invoke-static {}, Lk8/c;->z()Ln8/h0;

    move-result-object v0

    if-eq p1, v0, :cond_0

    iget-object p1, p0, Lk8/b$c$a;->f:Lk8/b;

    iget-object p1, p1, Lk8/b;->c:Ly7/l;

    iget-object v0, p0, Lk8/b$c$a;->e:Ljava/lang/Object;

    iget-object v1, p0, Lk8/b$c$a;->g:Lq8/b;

    invoke-interface {v1}, Lq8/b;->getContext()Lq7/g;

    move-result-object v1

    invoke-static {p1, v0, v1}, Ln8/z;->b(Ly7/l;Ljava/lang/Object;Lq7/g;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lk8/b$c$a;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
