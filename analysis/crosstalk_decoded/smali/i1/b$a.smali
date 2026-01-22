.class final Li1/b$a;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/b;->a(Ly7/p;Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/k;",
        "Ly7/p<",
        "Li1/d;",
        "Lq7/d<",
        "-",
        "Li1/d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2"
    f = "PreferenceDataStoreFactory.kt"
    l = {
        0x55
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field synthetic f:Ljava/lang/Object;

.field final synthetic g:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "Li1/d;",
            "Lq7/d<",
            "-",
            "Li1/d;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ly7/p;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/p<",
            "-",
            "Li1/d;",
            "-",
            "Lq7/d<",
            "-",
            "Li1/d;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lq7/d<",
            "-",
            "Li1/b$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Li1/b$a;->g:Ly7/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final a(Li1/d;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/d;",
            "Lq7/d<",
            "-",
            "Li1/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Li1/b$a;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Li1/b$a;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Li1/b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance v0, Li1/b$a;

    iget-object v1, p0, Li1/b$a;->g:Ly7/p;

    invoke-direct {v0, v1, p2}, Li1/b$a;-><init>(Ly7/p;Lq7/d;)V

    iput-object p1, v0, Li1/b$a;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li1/d;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Li1/b$a;->a(Li1/d;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Li1/b$a;->e:I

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

    iget-object p1, p0, Li1/b$a;->f:Ljava/lang/Object;

    check-cast p1, Li1/d;

    iget-object v1, p0, Li1/b$a;->g:Ly7/p;

    iput v2, p0, Li1/b$a;->e:I

    invoke-interface {v1, p1, p0}, Ly7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Li1/d;

    move-object v0, p1

    check-cast v0, Li1/a;

    invoke-virtual {v0}, Li1/a;->g()V

    return-object p1
.end method
