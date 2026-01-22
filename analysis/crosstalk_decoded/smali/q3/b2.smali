.class final Lq3/b2;
.super Lq3/n1;
.source "SourceFile"


# instance fields
.field private final transient g:Lq3/m1;

.field private final transient h:[Ljava/lang/Object;

.field private final transient i:I


# direct methods
.method constructor <init>(Lq3/m1;[Ljava/lang/Object;II)V
    .locals 0

    invoke-direct {p0}, Lq3/n1;-><init>()V

    iput-object p1, p0, Lq3/b2;->g:Lq3/m1;

    iput-object p2, p0, Lq3/b2;->h:[Ljava/lang/Object;

    iput p4, p0, Lq3/b2;->i:I

    return-void
.end method

.method static bridge synthetic x(Lq3/b2;)I
    .locals 0

    iget p0, p0, Lq3/b2;->i:I

    return p0
.end method

.method static bridge synthetic y(Lq3/b2;)[Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Lq3/b2;->h:[Ljava/lang/Object;

    return-object p0
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Ljava/util/Map$Entry;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v2, p0, Lq3/b2;->g:Lq3/m1;

    invoke-virtual {v2, v0}, Lq3/m1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method final g([Ljava/lang/Object;I)I
    .locals 1

    invoke-virtual {p0}, Lq3/n1;->v()Lq3/k1;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lq3/f1;->g([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 2

    invoke-virtual {p0}, Lq3/n1;->v()Lq3/k1;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lq3/k1;->y(I)Lq3/j2;

    move-result-object v0

    return-object v0
.end method

.method public final s()Lq3/i2;
    .locals 2

    invoke-virtual {p0}, Lq3/n1;->v()Lq3/k1;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lq3/k1;->y(I)Lq3/j2;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lq3/b2;->i:I

    return v0
.end method

.method final w()Lq3/k1;
    .locals 1

    new-instance v0, Lq3/a2;

    invoke-direct {v0, p0}, Lq3/a2;-><init>(Lq3/b2;)V

    return-object v0
.end method
