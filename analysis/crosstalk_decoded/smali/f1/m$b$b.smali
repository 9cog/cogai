.class public final Lf1/m$b$b;
.super Lf1/m$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf1/m$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lf1/m$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "TT;",
            "Lq7/d<",
            "-TT;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Li8/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/u<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final c:Lf1/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/n<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final d:Lq7/g;


# direct methods
.method public constructor <init>(Ly7/p;Li8/u;Lf1/n;Lq7/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/p<",
            "-TT;-",
            "Lq7/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Li8/u<",
            "TT;>;",
            "Lf1/n<",
            "TT;>;",
            "Lq7/g;",
            ")V"
        }
    .end annotation

    const-string v0, "transform"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ack"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callerContext"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lf1/m$b;-><init>(Lkotlin/jvm/internal/g;)V

    iput-object p1, p0, Lf1/m$b$b;->a:Ly7/p;

    iput-object p2, p0, Lf1/m$b$b;->b:Li8/u;

    iput-object p3, p0, Lf1/m$b$b;->c:Lf1/n;

    iput-object p4, p0, Lf1/m$b$b;->d:Lq7/g;

    return-void
.end method


# virtual methods
.method public final a()Li8/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li8/u<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lf1/m$b$b;->b:Li8/u;

    return-object v0
.end method

.method public final b()Lq7/g;
    .locals 1

    iget-object v0, p0, Lf1/m$b$b;->d:Lq7/g;

    return-object v0
.end method

.method public c()Lf1/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf1/n<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lf1/m$b$b;->c:Lf1/n;

    return-object v0
.end method

.method public final d()Ly7/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly7/p<",
            "TT;",
            "Lq7/d<",
            "-TT;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf1/m$b$b;->a:Ly7/p;

    return-object v0
.end method
