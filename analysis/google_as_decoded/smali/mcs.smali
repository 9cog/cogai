.class abstract Lmcs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field a:Lmct;

.field b:Lmct;

.field c:I

.field final synthetic d:Lmcu;


# direct methods
.method public constructor <init>(Lmcu;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lmcs;->d:Lmcu;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lmcu;->e:Lmct;

    .line 7
    .line 8
    iget-object v0, v0, Lmct;->d:Lmct;

    .line 9
    .line 10
    iput-object v0, p0, Lmcs;->a:Lmct;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lmcs;->b:Lmct;

    .line 14
    .line 15
    iget p1, p1, Lmcu;->d:I

    .line 16
    .line 17
    iput p1, p0, Lmcs;->c:I

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lmct;
    .locals 3

    .line 1
    iget-object v0, p0, Lmcs;->d:Lmcu;

    .line 2
    .line 3
    iget-object v1, p0, Lmcs;->a:Lmct;

    .line 4
    .line 5
    iget-object v2, v0, Lmcu;->e:Lmct;

    .line 6
    .line 7
    if-eq v1, v2, :cond_1

    .line 8
    .line 9
    iget v0, v0, Lmcu;->d:I

    .line 10
    .line 11
    iget v2, p0, Lmcs;->c:I

    .line 12
    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, v1, Lmct;->d:Lmct;

    .line 16
    .line 17
    iput-object v0, p0, Lmcs;->a:Lmct;

    .line 18
    .line 19
    iput-object v1, p0, Lmcs;->b:Lmct;

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 29
    .line 30
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p0
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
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

.method public final hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lmcs;->d:Lmcu;

    .line 2
    .line 3
    iget-object p0, p0, Lmcs;->a:Lmct;

    .line 4
    .line 5
    iget-object v0, v0, Lmcu;->e:Lmct;

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final remove()V
    .locals 3

    .line 1
    iget-object v0, p0, Lmcs;->b:Lmct;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lmcs;->d:Lmcu;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v1, v0, v2}, Lmcu;->e(Lmct;Z)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lmcs;->b:Lmct;

    .line 13
    .line 14
    iget-object v0, p0, Lmcs;->d:Lmcu;

    .line 15
    .line 16
    iget v0, v0, Lmcu;->d:I

    .line 17
    .line 18
    iput v0, p0, Lmcs;->c:I

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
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
