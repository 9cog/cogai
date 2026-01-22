.class final Lemb;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:I

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Z

.field final synthetic d:Leln;

.field final synthetic e:Lelp;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lelp;ILjava/lang/String;ZLeln;Loei;I)V
    .locals 0

    .line 1
    iput p7, p0, Lemb;->f:I

    iput-object p1, p0, Lemb;->e:Lelp;

    iput p2, p0, Lemb;->a:I

    iput-object p3, p0, Lemb;->b:Ljava/lang/String;

    iput-boolean p4, p0, Lemb;->c:Z

    iput-object p5, p0, Lemb;->d:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lelp;ILjava/lang/String;ZLeln;Loei;I[B)V
    .locals 0

    .line 2
    iput p7, p0, Lemb;->f:I

    iput-object p1, p0, Lemb;->e:Lelp;

    iput p2, p0, Lemb;->a:I

    iput-object p3, p0, Lemb;->b:Ljava/lang/String;

    iput-boolean p4, p0, Lemb;->c:Z

    iput-object p5, p0, Lemb;->d:Leln;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lemb;->f:I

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
    check-cast p0, Lemb;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lemb;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lemb;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lemb;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Lemb;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget p1, Leme;->a:I

    .line 9
    .line 10
    iget-boolean p1, p0, Lemb;->c:Z

    .line 11
    .line 12
    iget-object v0, p0, Lemb;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget v1, p0, Lemb;->a:I

    .line 15
    .line 16
    new-instance v2, Lelr;

    .line 17
    .line 18
    invoke-direct {v2, v1, v0, p1}, Lelr;-><init>(ILjava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lemb;->d:Leln;

    .line 22
    .line 23
    iget-object p0, p0, Lemb;->e:Lelp;

    .line 24
    .line 25
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 26
    .line 27
    invoke-static {p0, v2, p1}, Leme;->a(Lftc;Lelw;Leln;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Locn;->a:Locn;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget p1, Leme;->a:I

    .line 37
    .line 38
    iget-boolean p1, p0, Lemb;->c:Z

    .line 39
    .line 40
    iget-object v0, p0, Lemb;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget v1, p0, Lemb;->a:I

    .line 43
    .line 44
    new-instance v2, Lelr;

    .line 45
    .line 46
    invoke-direct {v2, v1, v0, p1}, Lelr;-><init>(ILjava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lemb;->d:Leln;

    .line 50
    .line 51
    iget-object p0, p0, Lemb;->e:Lelp;

    .line 52
    .line 53
    iget-object p0, p0, Lelp;->b:Lftc;

    .line 54
    .line 55
    invoke-static {p0, v2, p1}, Leme;->b(Lftc;Lelw;Leln;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lemb;->f:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lemb;

    .line 8
    .line 9
    iget-object v3, v0, Lemb;->e:Lelp;

    .line 10
    .line 11
    iget v4, v0, Lemb;->a:I

    .line 12
    .line 13
    iget-object v5, v0, Lemb;->b:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v6, v0, Lemb;->c:Z

    .line 16
    .line 17
    iget-object v7, v0, Lemb;->d:Leln;

    .line 18
    .line 19
    const/4 v9, 0x1

    .line 20
    const/4 v10, 0x0

    .line 21
    move-object v2, v1

    .line 22
    move-object/from16 v8, p2

    .line 23
    .line 24
    invoke-direct/range {v2 .. v10}, Lemb;-><init>(Lelp;ILjava/lang/String;ZLeln;Loei;I[B)V

    .line 25
    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_0
    new-instance v1, Lemb;

    .line 29
    .line 30
    iget-object v12, v0, Lemb;->e:Lelp;

    .line 31
    .line 32
    iget v13, v0, Lemb;->a:I

    .line 33
    .line 34
    iget-object v14, v0, Lemb;->b:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v15, v0, Lemb;->c:Z

    .line 37
    .line 38
    iget-object v0, v0, Lemb;->d:Leln;

    .line 39
    .line 40
    const/16 v18, 0x0

    .line 41
    .line 42
    move-object v11, v1

    .line 43
    move-object/from16 v16, v0

    .line 44
    .line 45
    move-object/from16 v17, p2

    .line 46
    .line 47
    invoke-direct/range {v11 .. v18}, Lemb;-><init>(Lelp;ILjava/lang/String;ZLeln;Loei;I)V

    .line 48
    .line 49
    .line 50
    return-object v1
.end method
