.class final Lnty;
.super Ljava/io/OutputStream;
.source "PG"


# instance fields
.field public final a:Ljava/util/List;

.field private b:Lnza;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnty;->a:Ljava/util/List;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final write(I)V
    .locals 3

    int-to-byte p1, p1

    .line 1
    iget-object v0, p0, Lnty;->b:Lnza;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget v2, v0, Lnza;->b:I

    if-lez v2, :cond_0

    iget-object p0, v0, Lnza;->a:Loyj;

    invoke-virtual {p0, p1}, Loyj;->I(I)V

    iget p0, v0, Lnza;->b:I

    add-int/lit8 p0, p0, -0x1

    iput p0, v0, Lnza;->b:I

    iget p0, v0, Lnza;->c:I

    add-int/2addr p0, v1

    iput p0, v0, Lnza;->c:I

    return-void

    :cond_0
    new-array v0, v1, [B

    const/4 v2, 0x0

    aput-byte p1, v0, v2

    .line 2
    invoke-virtual {p0, v0, v2, v1}, Lnty;->write([BII)V

    return-void
.end method

.method public final write([BII)V
    .locals 2

    .line 3
    iget-object v0, p0, Lnty;->b:Lnza;

    if-nez v0, :cond_0

    invoke-static {p3}, Lobr;->e(I)Lnza;

    move-result-object v0

    iput-object v0, p0, Lnty;->b:Lnza;

    iget-object v1, p0, Lnty;->a:Ljava/util/List;

    .line 4
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    :goto_0
    if-lez p3, :cond_2

    iget-object v0, p0, Lnty;->b:Lnza;

    iget v0, v0, Lnza;->b:I

    .line 5
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lnty;->b:Lnza;

    iget v0, v0, Lnza;->c:I

    add-int/2addr v0, v0

    .line 6
    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 7
    invoke-static {v0}, Lobr;->e(I)Lnza;

    move-result-object v0

    iput-object v0, p0, Lnty;->b:Lnza;

    iget-object v1, p0, Lnty;->a:Ljava/util/List;

    .line 8
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lnty;->b:Lnza;

    .line 9
    invoke-virtual {v1, p1, p2, v0}, Lnza;->a([BII)V

    add-int/2addr p2, v0

    sub-int/2addr p3, v0

    goto :goto_0

    :cond_2
    return-void
.end method
