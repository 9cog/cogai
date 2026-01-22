.class public final Lniv;
.super Lniu;
.source "PG"


# instance fields
.field private final e:Lnit;


# direct methods
.method public constructor <init>(Lnit;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "writeable-file-bin"

    .line 3
    .line 4
    invoke-direct {p0, v1, v0, p1}, Lniu;-><init>(Ljava/lang/String;ZLjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "Binary header is named %s. It must end with %s"

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const-string v3, "-bin"

    .line 11
    .line 12
    invoke-static {v2, v0, v1, v3}, Lhgz;->ak(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "empty key name"

    .line 16
    .line 17
    invoke-static {v2, v0}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lniv;->e:Lnit;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a([B)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lniv;->e:Lnit;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Lnit;->b(Ljava/io/InputStream;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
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

.method public final b(Ljava/lang/Object;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lniv;->e:Lnit;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lnit;->a(Ljava/lang/Object;)Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lniy;->h(Ljava/io/InputStream;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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

.method public final c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
    .line 3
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
