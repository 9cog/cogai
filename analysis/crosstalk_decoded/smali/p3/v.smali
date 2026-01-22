.class final Lp3/v;
.super Lp3/r;
.source "SourceFile"


# instance fields
.field private final transient g:Lp3/q;

.field private final transient h:[Ljava/lang/Object;

.field private final transient i:I


# direct methods
.method constructor <init>(Lp3/q;[Ljava/lang/Object;II)V
    .locals 0

    invoke-direct {p0}, Lp3/r;-><init>()V

    iput-object p1, p0, Lp3/v;->g:Lp3/q;

    iput-object p2, p0, Lp3/v;->h:[Ljava/lang/Object;

    iput p4, p0, Lp3/v;->i:I

    return-void
.end method

.method static bridge synthetic w(Lp3/v;)I
    .locals 0

    iget p0, p0, Lp3/v;->i:I

    return p0
.end method

.method static bridge synthetic x(Lp3/v;)[Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Lp3/v;->h:[Ljava/lang/Object;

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

    iget-object v2, p0, Lp3/v;->g:Lp3/q;

    invoke-virtual {v2, v0}, Lp3/q;->get(Ljava/lang/Object;)Ljava/lang/Object;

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

    invoke-virtual {p0}, Lp3/r;->u()Lp3/n;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Lp3/k;->g([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 2

    invoke-virtual {p0}, Lp3/r;->u()Lp3/n;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp3/n;->y(I)Lp3/b0;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lp3/v;->i:I

    return v0
.end method

.method final v()Lp3/n;
    .locals 1

    new-instance v0, Lp3/u;

    invoke-direct {v0, p0}, Lp3/u;-><init>(Lp3/v;)V

    return-object v0
.end method
