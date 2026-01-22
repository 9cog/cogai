.class final Lp3/m;
.super Lp3/n;
.source "SourceFile"


# instance fields
.field final transient h:I

.field final transient i:I

.field final synthetic j:Lp3/n;


# direct methods
.method constructor <init>(Lp3/n;II)V
    .locals 0

    iput-object p1, p0, Lp3/m;->j:Lp3/n;

    invoke-direct {p0}, Lp3/n;-><init>()V

    iput p2, p0, Lp3/m;->h:I

    iput p3, p0, Lp3/m;->i:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lp3/m;->i:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lp3/d;->a(IILjava/lang/String;)I

    iget-object v0, p0, Lp3/m;->j:Lp3/n;

    iget v1, p0, Lp3/m;->h:I

    add-int/2addr p1, v1

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method final m()I
    .locals 2

    iget-object v0, p0, Lp3/m;->j:Lp3/n;

    invoke-virtual {v0}, Lp3/k;->o()I

    move-result v0

    iget v1, p0, Lp3/m;->h:I

    add-int/2addr v0, v1

    iget v1, p0, Lp3/m;->i:I

    add-int/2addr v0, v1

    return v0
.end method

.method final o()I
    .locals 2

    iget-object v0, p0, Lp3/m;->j:Lp3/n;

    invoke-virtual {v0}, Lp3/k;->o()I

    move-result v0

    iget v1, p0, Lp3/m;->h:I

    add-int/2addr v0, v1

    return v0
.end method

.method final s()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp3/m;->j:Lp3/n;

    invoke-virtual {v0}, Lp3/k;->s()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lp3/m;->i:I

    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lp3/n;->u(II)Lp3/n;

    move-result-object p1

    return-object p1
.end method

.method public final u(II)Lp3/n;
    .locals 2

    iget v0, p0, Lp3/m;->i:I

    invoke-static {p1, p2, v0}, Lp3/d;->c(III)V

    iget-object v0, p0, Lp3/m;->j:Lp3/n;

    iget v1, p0, Lp3/m;->h:I

    add-int/2addr p1, v1

    add-int/2addr p2, v1

    invoke-virtual {v0, p1, p2}, Lp3/n;->u(II)Lp3/n;

    move-result-object p1

    return-object p1
.end method
