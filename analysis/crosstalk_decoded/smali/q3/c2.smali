.class final Lq3/c2;
.super Lq3/n1;
.source "SourceFile"


# instance fields
.field private final transient g:Lq3/m1;

.field private final transient h:Lq3/k1;


# direct methods
.method constructor <init>(Lq3/m1;Lq3/k1;)V
    .locals 0

    invoke-direct {p0}, Lq3/n1;-><init>()V

    iput-object p1, p0, Lq3/c2;->g:Lq3/m1;

    iput-object p2, p0, Lq3/c2;->h:Lq3/k1;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lq3/c2;->g:Lq3/m1;

    invoke-virtual {v0, p1}, Lq3/m1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method final g([Ljava/lang/Object;I)I
    .locals 1

    iget-object v0, p0, Lq3/c2;->h:Lq3/k1;

    invoke-virtual {v0, p1, p2}, Lq3/f1;->g([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 2

    iget-object v0, p0, Lq3/c2;->h:Lq3/k1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lq3/k1;->y(I)Lq3/j2;

    move-result-object v0

    return-object v0
.end method

.method public final s()Lq3/i2;
    .locals 2

    iget-object v0, p0, Lq3/c2;->h:Lq3/k1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lq3/k1;->y(I)Lq3/j2;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lq3/c2;->g:Lq3/m1;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    return v0
.end method
