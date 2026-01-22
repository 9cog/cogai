.class final Lr3/lc;
.super Lr3/mc;
.source "SourceFile"


# instance fields
.field final transient g:I

.field final transient h:I

.field final synthetic i:Lr3/mc;


# direct methods
.method constructor <init>(Lr3/mc;II)V
    .locals 0

    iput-object p1, p0, Lr3/lc;->i:Lr3/mc;

    invoke-direct {p0}, Lr3/mc;-><init>()V

    iput p2, p0, Lr3/lc;->g:I

    iput p3, p0, Lr3/lc;->h:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lr3/lc;->h:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lr3/f4;->a(IILjava/lang/String;)I

    iget-object v0, p0, Lr3/lc;->i:Lr3/mc;

    iget v1, p0, Lr3/lc;->g:I

    add-int/2addr p1, v1

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method final m()I
    .locals 2

    iget-object v0, p0, Lr3/lc;->i:Lr3/mc;

    invoke-virtual {v0}, Lr3/la;->o()I

    move-result v0

    iget v1, p0, Lr3/lc;->g:I

    add-int/2addr v0, v1

    iget v1, p0, Lr3/lc;->h:I

    add-int/2addr v0, v1

    return v0
.end method

.method final o()I
    .locals 2

    iget-object v0, p0, Lr3/lc;->i:Lr3/mc;

    invoke-virtual {v0}, Lr3/la;->o()I

    move-result v0

    iget v1, p0, Lr3/lc;->g:I

    add-int/2addr v0, v1

    return v0
.end method

.method final s()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lr3/lc;->i:Lr3/mc;

    invoke-virtual {v0}, Lr3/la;->s()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lr3/lc;->h:I

    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lr3/mc;->u(II)Lr3/mc;

    move-result-object p1

    return-object p1
.end method

.method public final u(II)Lr3/mc;
    .locals 2

    iget v0, p0, Lr3/lc;->h:I

    invoke-static {p1, p2, v0}, Lr3/f4;->c(III)V

    iget-object v0, p0, Lr3/lc;->i:Lr3/mc;

    iget v1, p0, Lr3/lc;->g:I

    add-int/2addr p1, v1

    add-int/2addr p2, v1

    invoke-virtual {v0, p1, p2}, Lr3/mc;->u(II)Lr3/mc;

    move-result-object p1

    return-object p1
.end method
