.class final Lf1/m$g;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/m;-><init>(Ly7/a;Lf1/k;Ljava/util/List;Lf1/b;Li8/j0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/k;",
        "Ly7/p<",
        "Ll8/c<",
        "-TT;>;",
        "Lq7/d<",
        "-",
        "Lo7/r;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "androidx.datastore.core.SingleProcessDataStore$data$1"
    f = "SingleProcessDataStore.kt"
    l = {
        0x75
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Lf1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/m<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lf1/m;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/m<",
            "TT;>;",
            "Lq7/d<",
            "-",
            "Lf1/m$g;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lf1/m$g;->g:Lf1/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lq7/d;)Lq7/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lq7/d<",
            "*>;)",
            "Lq7/d<",
            "Lo7/r;",
            ">;"
        }
    .end annotation

    new-instance v0, Lf1/m$g;

    iget-object v1, p0, Lf1/m$g;->g:Lf1/m;

    invoke-direct {v0, v1, p2}, Lf1/m$g;-><init>(Lf1/m;Lq7/d;)V

    iput-object p1, v0, Lf1/m$g;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ll8/c;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lf1/m$g;->invoke(Ll8/c;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ll8/c;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll8/c<",
            "-TT;>;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lf1/m$g;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lf1/m$g;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lf1/m$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Lf1/m$g;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lf1/m$g;->f:Ljava/lang/Object;

    check-cast p1, Ll8/c;

    iget-object v1, p0, Lf1/m$g;->g:Lf1/m;

    invoke-static {v1}, Lf1/m;->e(Lf1/m;)Ll8/j;

    move-result-object v1

    invoke-interface {v1}, Ll8/j;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf1/n;

    instance-of v3, v1, Lf1/c;

    if-nez v3, :cond_2

    iget-object v3, p0, Lf1/m$g;->g:Lf1/m;

    invoke-static {v3}, Lf1/m;->d(Lf1/m;)Lf1/l;

    move-result-object v3

    new-instance v4, Lf1/m$b$a;

    invoke-direct {v4, v1}, Lf1/m$b$a;-><init>(Lf1/n;)V

    invoke-virtual {v3, v4}, Lf1/l;->e(Ljava/lang/Object;)V

    :cond_2
    iget-object v3, p0, Lf1/m$g;->g:Lf1/m;

    invoke-static {v3}, Lf1/m;->e(Lf1/m;)Ll8/j;

    move-result-object v3

    new-instance v4, Lf1/m$g$a;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v5}, Lf1/m$g$a;-><init>(Lf1/n;Lq7/d;)V

    invoke-static {v3, v4}, Ll8/d;->a(Ll8/b;Ly7/p;)Ll8/b;

    move-result-object v1

    new-instance v3, Lf1/m$g$b;

    invoke-direct {v3, v1}, Lf1/m$g$b;-><init>(Ll8/b;)V

    iput v2, p0, Lf1/m$g;->e:I

    invoke-static {p1, v3, p0}, Ll8/d;->b(Ll8/c;Ll8/b;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
