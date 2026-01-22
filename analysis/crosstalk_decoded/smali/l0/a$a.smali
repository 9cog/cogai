.class Ll0/a$a;
.super Ll0/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll0/a;->n()Ll0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll0/f<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field final synthetic d:Ll0/a;


# direct methods
.method constructor <init>(Ll0/a;)V
    .locals 0

    iput-object p1, p0, Ll0/a$a;->d:Ll0/a;

    invoke-direct {p0}, Ll0/f;-><init>()V

    return-void
.end method


# virtual methods
.method protected a()V
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0}, Ll0/g;->clear()V

    return-void
.end method

.method protected b(II)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    iget-object v0, v0, Ll0/g;->f:[Ljava/lang/Object;

    shl-int/lit8 p1, p1, 0x1

    add-int/2addr p1, p2

    aget-object p1, v0, p1

    return-object p1
.end method

.method protected c()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "TK;TV;>;"
        }
    .end annotation

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    return-object v0
.end method

.method protected d()I
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    iget v0, v0, Ll0/g;->g:I

    return v0
.end method

.method protected e(Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0, p1}, Ll0/g;->f(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method protected f(Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0, p1}, Ll0/g;->h(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method protected g(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)V"
        }
    .end annotation

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0, p1, p2}, Ll0/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method protected h(I)V
    .locals 1

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0, p1}, Ll0/g;->k(I)Ljava/lang/Object;

    return-void
.end method

.method protected i(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)TV;"
        }
    .end annotation

    iget-object v0, p0, Ll0/a$a;->d:Ll0/a;

    invoke-virtual {v0, p1, p2}, Ll0/g;->l(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
