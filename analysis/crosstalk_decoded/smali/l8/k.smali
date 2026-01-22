.class final Ll8/k;
.super Ll8/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ll8/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final e:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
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
.end field


# direct methods
.method public constructor <init>(Ly7/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/p<",
            "-",
            "Ll8/c<",
            "-TT;>;-",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ll8/a;-><init>()V

    iput-object p1, p0, Ll8/k;->e:Ly7/p;

    return-void
.end method


# virtual methods
.method public b(Ll8/c;Lq7/d;)Ljava/lang/Object;
    .locals 1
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

    iget-object v0, p0, Ll8/k;->e:Ly7/p;

    invoke-interface {v0, p1, p2}, Ly7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
