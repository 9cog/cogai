.class final Lf1/m$g$a;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/m$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/k;",
        "Ly7/p<",
        "Lf1/n<",
        "TT;>;",
        "Lq7/d<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "androidx.datastore.core.SingleProcessDataStore$data$1$1"
    f = "SingleProcessDataStore.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field synthetic f:Ljava/lang/Object;

.field final synthetic g:Lf1/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/n<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lf1/n;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/n<",
            "TT;>;",
            "Lq7/d<",
            "-",
            "Lf1/m$g$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lf1/m$g$a;->g:Lf1/n;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lf1/n;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/n<",
            "TT;>;",
            "Lq7/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lf1/m$g$a;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lf1/m$g$a;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lf1/m$g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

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

    new-instance v0, Lf1/m$g$a;

    iget-object v1, p0, Lf1/m$g$a;->g:Lf1/n;

    invoke-direct {v0, v1, p2}, Lf1/m$g$a;-><init>(Lf1/n;Lq7/d;)V

    iput-object p1, v0, Lf1/m$g$a;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lf1/n;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lf1/m$g$a;->a(Lf1/n;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    iget v0, p0, Lf1/m$g$a;->e:I

    if-nez v0, :cond_2

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lf1/m$g$a;->f:Ljava/lang/Object;

    check-cast p1, Lf1/n;

    iget-object v0, p0, Lf1/m$g$a;->g:Lf1/n;

    instance-of v1, v0, Lf1/c;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    instance-of v1, v0, Lf1/h;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    if-ne p1, v0, :cond_1

    const/4 v2, 0x1

    :cond_1
    :goto_0
    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
