.class final Ljyg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liyk;


# instance fields
.field private final a:Landroid/net/Uri;

.field private final b:Lnzn;


# direct methods
.method public constructor <init>(Lnzn;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljyg;->b:Lnzn;

    .line 5
    .line 6
    iput-object p2, p0, Ljyg;->a:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Ljyg;->b:Lnzn;

    .line 2
    .line 3
    iget-object p0, p0, Ljyg;->a:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lnzn;->h(Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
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

.method public final b(Ljava/io/InputStream;JJ)V
    .locals 1

    .line 1
    iget-object p4, p0, Ljyg;->b:Lnzn;

    .line 2
    .line 3
    iget-object p5, p0, Ljyg;->a:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p4, p5}, Lnzn;->h(Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p4

    .line 9
    cmp-long v0, p2, p4

    .line 10
    .line 11
    if-gtz v0, :cond_3

    .line 12
    .line 13
    const-wide/16 p4, 0x0

    .line 14
    .line 15
    cmp-long p2, p2, p4

    .line 16
    .line 17
    if-lez p2, :cond_0

    .line 18
    .line 19
    new-instance p2, Ljyl;

    .line 20
    .line 21
    invoke-direct {p2}, Ljyl;-><init>()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p2, Ljyw;

    .line 26
    .line 27
    invoke-direct {p2}, Ljyw;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p3, p0, Ljyg;->b:Lnzn;

    .line 31
    .line 32
    iget-object p0, p0, Ljyg;->a:Landroid/net/Uri;

    .line 33
    .line 34
    invoke-virtual {p3, p0, p2}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/io/OutputStream;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p1, p0}, Lltz;->a(Ljava/io/InputStream;Ljava/io/OutputStream;)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    :try_start_1
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catchall_1
    move-exception p0

    .line 57
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_1
    throw p1

    .line 61
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 62
    .line 63
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string p2, "Invalid resumed download; offsetBytes exceeds the existing data size: %d, %d"

    .line 76
    .line 77
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0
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
