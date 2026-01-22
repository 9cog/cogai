.class public final Lodp;
.super Lodr;
.source "PG"

# interfaces
.implements Ljava/util/Iterator;
.implements Logz;


# direct methods
.method public constructor <init>(Lodt;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lodr;-><init>(Lodt;)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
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
.method public final bridge synthetic next()Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lodr;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lodr;->a:Lodt;

    .line 5
    .line 6
    iget v1, p0, Lodr;->b:I

    .line 7
    .line 8
    iget v2, v0, Lodt;->e:I

    .line 9
    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    .line 12
    add-int/lit8 v2, v1, 0x1

    .line 13
    .line 14
    iput v2, p0, Lodr;->b:I

    .line 15
    .line 16
    iput v1, p0, Lodr;->c:I

    .line 17
    .line 18
    new-instance v2, Lodq;

    .line 19
    .line 20
    invoke-direct {v2, v0, v1}, Lodq;-><init>(Lodt;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lodr;->b()V

    .line 24
    .line 25
    .line 26
    return-object v2

    .line 27
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p0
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
