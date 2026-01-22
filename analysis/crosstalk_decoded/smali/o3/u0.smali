.class final Lo3/u0;
.super Lo3/v0;
.source "SourceFile"


# instance fields
.field final transient g:I

.field final transient h:I

.field final synthetic i:Lo3/v0;


# direct methods
.method constructor <init>(Lo3/v0;II)V
    .locals 0

    iput-object p1, p0, Lo3/u0;->i:Lo3/v0;

    invoke-direct {p0}, Lo3/v0;-><init>()V

    iput p2, p0, Lo3/u0;->g:I

    iput p3, p0, Lo3/u0;->h:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lo3/u0;->h:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lo3/p0;->a(IILjava/lang/String;)I

    iget-object v0, p0, Lo3/u0;->i:Lo3/v0;

    iget v1, p0, Lo3/u0;->g:I

    add-int/2addr p1, v1

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method final m()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo3/u0;->i:Lo3/v0;

    invoke-virtual {v0}, Lo3/s0;->m()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method final o()I
    .locals 2

    iget-object v0, p0, Lo3/u0;->i:Lo3/v0;

    invoke-virtual {v0}, Lo3/s0;->o()I

    move-result v0

    iget v1, p0, Lo3/u0;->g:I

    add-int/2addr v0, v1

    return v0
.end method

.method final s()I
    .locals 2

    iget-object v0, p0, Lo3/u0;->i:Lo3/v0;

    invoke-virtual {v0}, Lo3/s0;->o()I

    move-result v0

    iget v1, p0, Lo3/u0;->g:I

    add-int/2addr v0, v1

    iget v1, p0, Lo3/u0;->h:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lo3/u0;->h:I

    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lo3/v0;->x(II)Lo3/v0;

    move-result-object p1

    return-object p1
.end method

.method final v()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final x(II)Lo3/v0;
    .locals 2

    iget v0, p0, Lo3/u0;->h:I

    invoke-static {p1, p2, v0}, Lo3/p0;->c(III)V

    iget v0, p0, Lo3/u0;->g:I

    iget-object v1, p0, Lo3/u0;->i:Lo3/v0;

    add-int/2addr p1, v0

    add-int/2addr p2, v0

    invoke-virtual {v1, p1, p2}, Lo3/v0;->x(II)Lo3/v0;

    move-result-object p1

    return-object p1
.end method
