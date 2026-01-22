.class public final Linp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lima;


# instance fields
.field public final a:Ljava/util/Map;

.field public b:Llgq;

.field public c:[B

.field public d:Z


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lino;->o:Llgq;

    .line 5
    .line 6
    iput-object v0, p0, Linp;->b:Llgq;

    .line 7
    .line 8
    iput-object p1, p0, Linp;->a:Ljava/util/Map;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Lima;
    .locals 1

    .line 1
    iget-boolean v0, p0, Linp;->d:Z

    .line 2
    .line 3
    invoke-static {v0}, Lina;->o(Z)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Linp;

    .line 7
    .line 8
    iget-object p0, p0, Linp;->a:Ljava/util/Map;

    .line 9
    .line 10
    invoke-static {p0}, Linq;->d(Ljava/util/Map;)Llgy;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Linp;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    return-object v0
    .line 18
.end method

.method public final close()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Linp;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Linp;->a:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/util/Map$Entry;

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Linl;

    .line 32
    .line 33
    invoke-virtual {v1}, Linl;->close()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, Linp;->d:Z

    .line 39
    .line 40
    return-void
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
