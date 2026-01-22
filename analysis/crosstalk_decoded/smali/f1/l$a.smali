.class final Lf1/l$a;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/l;-><init>(Li8/j0;Ly7/l;Ly7/p;Ly7/p;)V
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
.field final synthetic e:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Lf1/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic g:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "TT;",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ly7/l;Lf1/l;Ly7/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;",
            "Lf1/l<",
            "TT;>;",
            "Ly7/p<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lf1/l$a;->e:Ly7/l;

    iput-object p2, p0, Lf1/l$a;->f:Lf1/l;

    iput-object p3, p0, Lf1/l$a;->g:Ly7/p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lf1/l$a;->e:Ly7/l;

    invoke-interface {v0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lf1/l$a;->f:Lf1/l;

    invoke-static {v0}, Lf1/l;->b(Lf1/l;)Lk8/d;

    move-result-object v0

    invoke-interface {v0, p1}, Lk8/o;->b(Ljava/lang/Throwable;)Z

    :cond_0
    iget-object v0, p0, Lf1/l$a;->f:Lf1/l;

    invoke-static {v0}, Lf1/l;->b(Lf1/l;)Lk8/d;

    move-result-object v0

    invoke-interface {v0}, Lk8/n;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lk8/g;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lf1/l$a;->g:Ly7/p;

    invoke-interface {v1, v0, p1}, Ly7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lo7/r;->a:Lo7/r;

    :goto_0
    if-nez v0, :cond_0

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lf1/l$a;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
