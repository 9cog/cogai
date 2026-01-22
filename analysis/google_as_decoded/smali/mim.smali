.class public final Lmim;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Lmkc;

.field public b:Ljava/util/List;

.field public c:Landroid/os/Bundle;

.field private final d:Ljava/util/List;

.field private e:I


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lmim;->e:I

    .line 6
    .line 7
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lmim;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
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
.method public final a()Lmin;
    .locals 8

    .line 1
    iget-object v0, p0, Lmim;->d:Ljava/util/List;

    .line 2
    .line 3
    new-instance v7, Lmin;

    .line 4
    .line 5
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v0, p0, Lmim;->a:Lmkc;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lmkc;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v3, v3, v1}, Lmkc;-><init>(Ljava/util/Collection;Ljava/util/Collection;Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    move-object v3, v0

    .line 21
    iget v4, p0, Lmim;->e:I

    .line 22
    .line 23
    iget-object v0, p0, Lmim;->b:Ljava/util/List;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    sget v0, Llgq;->d:I

    .line 28
    .line 29
    sget-object v0, Llmc;->a:Llgq;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    move-object v5, v0

    .line 37
    iget-object p0, p0, Lmim;->c:Landroid/os/Bundle;

    .line 38
    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 42
    .line 43
    :cond_2
    move-object v6, p0

    .line 44
    move-object v1, v7

    .line 45
    invoke-direct/range {v1 .. v6}, Lmin;-><init>(Ljava/util/List;Lmkc;ILjava/util/List;Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    return-object v7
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

.method public final b(I)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iput p1, p0, Lmim;->e:I

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string p1, "maxSuggestions has to be greater than or equal to -1."

    .line 10
    .line 11
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p0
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
