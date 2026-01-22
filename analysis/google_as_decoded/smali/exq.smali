.class final Lexq;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Leya;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Z

.field private final synthetic e:I


# direct methods
.method public constructor <init>(Leya;Ljava/lang/String;ZLoei;I)V
    .locals 0

    .line 1
    iput p5, p0, Lexq;->e:I

    iput-object p1, p0, Lexq;->b:Leya;

    iput-object p2, p0, Lexq;->c:Ljava/lang/String;

    iput-boolean p3, p0, Lexq;->d:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Leya;Ljava/lang/String;ZLoei;I[B)V
    .locals 0

    .line 2
    iput p5, p0, Lexq;->e:I

    iput-object p1, p0, Lexq;->b:Leya;

    iput-object p2, p0, Lexq;->c:Ljava/lang/String;

    iput-boolean p3, p0, Lexq;->d:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lexq;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Lexq;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lexq;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Lexq;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lexq;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lexq;->e:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Loeq;->a:Loeq;

    .line 7
    .line 8
    iget v2, p0, Lexq;->a:I

    .line 9
    .line 10
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lexq;->b:Leya;

    .line 17
    .line 18
    iget-object v2, p0, Lexq;->c:Ljava/lang/String;

    .line 19
    .line 20
    iget-boolean v3, p0, Lexq;->d:Z

    .line 21
    .line 22
    iput v1, p0, Lexq;->a:I

    .line 23
    .line 24
    invoke-virtual {p1, v2, v3, p0}, Leya;->c(Ljava/lang/String;ZLoei;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-ne p0, v0, :cond_1

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 35
    .line 36
    iget v2, p0, Lexq;->a:I

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lexq;->b:Leya;

    .line 48
    .line 49
    iget-object v2, p0, Lexq;->c:Ljava/lang/String;

    .line 50
    .line 51
    iget-boolean v3, p0, Lexq;->d:Z

    .line 52
    .line 53
    iput v1, p0, Lexq;->a:I

    .line 54
    .line 55
    invoke-virtual {p1, v2, v3, p0}, Leya;->c(Ljava/lang/String;ZLoei;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_4

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_4
    :goto_1
    sget-object p0, Locn;->a:Locn;

    .line 63
    .line 64
    return-object p0
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 13

    .line 1
    iget p1, p0, Lexq;->e:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lexq;

    .line 6
    .line 7
    iget-object v1, p0, Lexq;->b:Leya;

    .line 8
    .line 9
    iget-object v2, p0, Lexq;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean v3, p0, Lexq;->d:Z

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p1

    .line 16
    move-object v4, p2

    .line 17
    invoke-direct/range {v0 .. v6}, Lexq;-><init>(Leya;Ljava/lang/String;ZLoei;I[B)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, Lexq;

    .line 22
    .line 23
    iget-object v8, p0, Lexq;->b:Leya;

    .line 24
    .line 25
    iget-object v9, p0, Lexq;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-boolean v10, p0, Lexq;->d:Z

    .line 28
    .line 29
    const/4 v12, 0x0

    .line 30
    move-object v7, p1

    .line 31
    move-object v11, p2

    .line 32
    invoke-direct/range {v7 .. v12}, Lexq;-><init>(Leya;Ljava/lang/String;ZLoei;I)V

    .line 33
    .line 34
    .line 35
    return-object p1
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
