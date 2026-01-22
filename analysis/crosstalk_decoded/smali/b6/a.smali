.class public Lb6/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb6/a$l;,
        Lb6/a$k;,
        Lb6/a$j;,
        Lb6/a$g;,
        Lb6/a$d;,
        Lb6/a$f;,
        Lb6/a$i;,
        Lb6/a$h;,
        Lb6/a$e;,
        Lb6/a$c;,
        Lb6/a$b;,
        Lb6/a$a;
    }
.end annotation


# instance fields
.field private final a:Lc6/a;

.field private final b:Landroid/graphics/Rect;

.field private final c:[Landroid/graphics/Point;


# direct methods
.method public constructor <init>(Lc6/a;Landroid/graphics/Matrix;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc6/a;

    iput-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {p1}, Lc6/a;->c()Landroid/graphics/Rect;

    move-result-object v0

    if-eqz v0, :cond_0

    if-eqz p2, :cond_0

    invoke-static {v0, p2}, Lf6/b;->c(Landroid/graphics/Rect;Landroid/graphics/Matrix;)V

    :cond_0
    iput-object v0, p0, Lb6/a;->b:Landroid/graphics/Rect;

    invoke-interface {p1}, Lc6/a;->k()[Landroid/graphics/Point;

    move-result-object p1

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    invoke-static {p1, p2}, Lf6/b;->b([Landroid/graphics/Point;Landroid/graphics/Matrix;)V

    :cond_1
    iput-object p1, p0, Lb6/a;->c:[Landroid/graphics/Point;

    return-void
.end method


# virtual methods
.method public a()Landroid/graphics/Rect;
    .locals 1

    iget-object v0, p0, Lb6/a;->b:Landroid/graphics/Rect;

    return-object v0
.end method

.method public b()Lb6/a$c;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->e()Lb6/a$c;

    move-result-object v0

    return-object v0
.end method

.method public c()Lb6/a$d;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->h()Lb6/a$d;

    move-result-object v0

    return-object v0
.end method

.method public d()[Landroid/graphics/Point;
    .locals 1

    iget-object v0, p0, Lb6/a;->c:[Landroid/graphics/Point;

    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->i()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public f()Lb6/a$e;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->b()Lb6/a$e;

    move-result-object v0

    return-object v0
.end method

.method public g()Lb6/a$f;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->l()Lb6/a$f;

    move-result-object v0

    return-object v0
.end method

.method public h()I
    .locals 3

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->getFormat()I

    move-result v0

    const/4 v1, -0x1

    const/16 v2, 0x1000

    if-gt v0, v2, :cond_0

    if-nez v0, :cond_1

    return v1

    :cond_0
    const/4 v0, -0x1

    :cond_1
    return v0
.end method

.method public i()Lb6/a$g;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->m()Lb6/a$g;

    move-result-object v0

    return-object v0
.end method

.method public j()Lb6/a$i;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->a()Lb6/a$i;

    move-result-object v0

    return-object v0
.end method

.method public k()[B
    .locals 2

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->j()[B

    move-result-object v0

    if-eqz v0, :cond_0

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->d()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public m()Lb6/a$j;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->g()Lb6/a$j;

    move-result-object v0

    return-object v0
.end method

.method public n()Lb6/a$k;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->getUrl()Lb6/a$k;

    move-result-object v0

    return-object v0
.end method

.method public o()I
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->f()I

    move-result v0

    return v0
.end method

.method public p()Lb6/a$l;
    .locals 1

    iget-object v0, p0, Lb6/a;->a:Lc6/a;

    invoke-interface {v0}, Lc6/a;->n()Lb6/a$l;

    move-result-object v0

    return-object v0
.end method
