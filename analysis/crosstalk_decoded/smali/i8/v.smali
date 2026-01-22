.class final Li8/v;
.super Li8/x1;
.source "SourceFile"

# interfaces
.implements Li8/u;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li8/x1;",
        "Li8/u<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Li8/q1;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Li8/x1;-><init>(Z)V

    invoke-virtual {p0, p1}, Li8/x1;->d0(Li8/q1;)V

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/Throwable;)Z
    .locals 4

    new-instance v0, Li8/z;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v0, p1, v1, v2, v3}, Li8/z;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/g;)V

    invoke-virtual {p0, v0}, Li8/x1;->h0(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public D(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    invoke-virtual {p0, p1}, Li8/x1;->h0(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public X()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public v(Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Li8/x1;->w(Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    return-object p1
.end method
