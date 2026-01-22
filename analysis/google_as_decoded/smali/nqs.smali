.class public final Lnqs;
.super Lnuc;
.source "PG"


# instance fields
.field private a:Z

.field private final b:Lnkf;

.field private final d:Lnpc;

.field private final e:[Lngc;


# direct methods
.method public constructor <init>(Lnkf;Lnpc;[Lngc;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lnuc;-><init>()V

    invoke-virtual {p1}, Lnkf;->h()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    const-string v1, "error must not be OK"

    invoke-static {v0, v1}, Lhgz;->ab(ZLjava/lang/Object;)V

    iput-object p1, p0, Lnqs;->b:Lnkf;

    iput-object p2, p0, Lnqs;->d:Lnpc;

    iput-object p3, p0, Lnqs;->e:[Lngc;

    return-void
.end method

.method public constructor <init>(Lnkf;[Lngc;)V
    .locals 1

    .line 2
    sget-object v0, Lnpc;->a:Lnpc;

    invoke-direct {p0, p1, v0, p2}, Lnqs;-><init>(Lnkf;Lnpc;[Lngc;)V

    return-void
.end method


# virtual methods
.method public final b(Lnrp;)V
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    iget-object v1, p0, Lnqs;->b:Lnkf;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Lnrp;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "progress"

    .line 9
    .line 10
    iget-object p0, p0, Lnqs;->d:Lnpc;

    .line 11
    .line 12
    invoke-virtual {p1, v0, p0}, Lnrp;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final m(Lnpd;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lnqs;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "already started"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-boolean v1, p0, Lnqs;->a:Z

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object v1, p0, Lnqs;->e:[Lngc;

    .line 14
    .line 15
    array-length v2, v1

    .line 16
    if-ge v0, v2, :cond_0

    .line 17
    .line 18
    aget-object v1, v1, v0

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lnqs;->b:Lnkf;

    .line 24
    .line 25
    iget-object p0, p0, Lnqs;->d:Lnpc;

    .line 26
    .line 27
    new-instance v1, Lniy;

    .line 28
    .line 29
    invoke-direct {v1}, Lniy;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0, p0, v1}, Lnpd;->a(Lnkf;Lnpc;Lniy;)V

    .line 33
    .line 34
    .line 35
    return-void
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
