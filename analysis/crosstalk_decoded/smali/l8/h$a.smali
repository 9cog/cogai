.class public final Ll8/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll8/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll8/h;->a(Ll8/b;Ly7/p;)Ll8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ll8/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic e:Ll8/b;

.field final synthetic f:Ly7/p;


# direct methods
.method public constructor <init>(Ll8/b;Ly7/p;)V
    .locals 0

    iput-object p1, p0, Ll8/h$a;->e:Ll8/b;

    iput-object p2, p0, Ll8/h$a;->f:Ly7/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ll8/c;Lq7/d;)Ljava/lang/Object;
    .locals 4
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

    new-instance v0, Lkotlin/jvm/internal/s;

    invoke-direct {v0}, Lkotlin/jvm/internal/s;-><init>()V

    iget-object v1, p0, Ll8/h$a;->e:Ll8/b;

    new-instance v2, Ll8/h$b;

    iget-object v3, p0, Ll8/h$a;->f:Ly7/p;

    invoke-direct {v2, v0, p1, v3}, Ll8/h$b;-><init>(Lkotlin/jvm/internal/s;Ll8/c;Ly7/p;)V

    invoke-interface {v1, v2, p2}, Ll8/b;->a(Ll8/c;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
