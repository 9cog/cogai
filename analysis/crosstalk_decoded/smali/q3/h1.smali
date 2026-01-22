.class public final Lq3/h1;
.super Lq3/d1;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x4

    invoke-direct {p0, v0}, Lq3/d1;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Lq3/e1;
    .locals 0

    invoke-super {p0, p1}, Lq3/d1;->b(Ljava/lang/Object;)Lq3/d1;

    return-object p0
.end method

.method public final e(Ljava/lang/Object;)Lq3/h1;
    .locals 0

    invoke-super {p0, p1}, Lq3/d1;->b(Ljava/lang/Object;)Lq3/d1;

    return-object p0
.end method

.method public final f(Ljava/lang/Iterable;)Lq3/h1;
    .locals 0

    invoke-super {p0, p1}, Lq3/d1;->c(Ljava/lang/Iterable;)Lq3/e1;

    return-object p0
.end method

.method public final g()Lq3/k1;
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lq3/d1;->c:Z

    iget-object v0, p0, Lq3/d1;->a:[Ljava/lang/Object;

    iget v1, p0, Lq3/d1;->b:I

    invoke-static {v0, v1}, Lq3/k1;->w([Ljava/lang/Object;I)Lq3/k1;

    move-result-object v0

    return-object v0
.end method
