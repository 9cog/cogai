.class public Lw3/m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Lw3/l0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    iput-object v0, p0, Lw3/m;->a:Lw3/l0;

    return-void
.end method

.method public constructor <init>(Lw3/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    iput-object v0, p0, Lw3/m;->a:Lw3/l0;

    new-instance v0, Lw3/i0;

    invoke-direct {v0, p0}, Lw3/i0;-><init>(Lw3/m;)V

    invoke-virtual {p1, v0}, Lw3/a;->b(Lw3/i;)Lw3/a;

    return-void
.end method

.method static bridge synthetic f(Lw3/m;)Lw3/l0;
    .locals 0

    iget-object p0, p0, Lw3/m;->a:Lw3/l0;

    return-object p0
.end method


# virtual methods
.method public a()Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    iget-object v0, p0, Lw3/m;->a:Lw3/l0;

    return-object v0
.end method

.method public b(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Lw3/m;->a:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    iget-object v0, p0, Lw3/m;->a:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->p(Ljava/lang/Object;)V

    return-void
.end method

.method public d(Ljava/lang/Exception;)Z
    .locals 1

    iget-object v0, p0, Lw3/m;->a:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->r(Ljava/lang/Exception;)Z

    move-result p1

    return p1
.end method

.method public e(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)Z"
        }
    .end annotation

    iget-object v0, p0, Lw3/m;->a:Lw3/l0;

    invoke-virtual {v0, p1}, Lw3/l0;->s(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
