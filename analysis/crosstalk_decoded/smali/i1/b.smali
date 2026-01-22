.class public final Li1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf1/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lf1/f<",
        "Li1/d;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lf1/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/f<",
            "Li1/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lf1/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/f<",
            "Li1/d;",
            ">;)V"
        }
    .end annotation

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li1/b;->a:Lf1/f;

    return-void
.end method


# virtual methods
.method public a(Ly7/p;Lq7/d;)Ljava/lang/Object;
    .locals 3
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
            "Li1/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Li1/b;->a:Lf1/f;

    new-instance v1, Li1/b$a;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Li1/b$a;-><init>(Ly7/p;Lq7/d;)V

    invoke-interface {v0, v1, p2}, Lf1/f;->a(Ly7/p;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getData()Ll8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ll8/b<",
            "Li1/d;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Li1/b;->a:Lf1/f;

    invoke-interface {v0}, Lf1/f;->getData()Ll8/b;

    move-result-object v0

    return-object v0
.end method
