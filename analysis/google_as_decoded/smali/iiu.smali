.class public final Liiu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Linj;


# instance fields
.field private final a:Lnzn;


# direct methods
.method public constructor <init>(Lmaq;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnzn;

    .line 5
    .line 6
    const-string v1, "ManifestInstanceFetcher"

    .line 7
    .line 8
    invoke-direct {v0, p1, v1}, Lnzn;-><init>(Lmaq;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Liiu;->a:Lnzn;

    .line 12
    .line 13
    return-void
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
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "ManifestInstanceFetcher"

    .line 2
    .line 3
    return-object p0
    .line 4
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
.end method

.method public final b(Lino;)Ling;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lino;->n()Lilx;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "manifest_instance"

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lilx;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ling;->c()Ling;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Lily;)Lman;
    .locals 0

    .line 1
    iget-object p0, p0, Liiu;->a:Lnzn;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lnzn;->u(Ljava/lang/Object;)Lman;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final d(Lino;Linh;Ljava/io/File;)Lman;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lino;->o()Lily;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Liit;

    .line 6
    .line 7
    invoke-direct {v0, p1, p3}, Liit;-><init>(Lino;Ljava/io/File;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Liiu;->a:Lnzn;

    .line 11
    .line 12
    invoke-virtual {p0, p2, v0}, Lnzn;->v(Ljava/lang/Object;Limw;)Lman;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method
