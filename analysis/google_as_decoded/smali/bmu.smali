.class final Lbmu;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Lbmv;

.field final synthetic b:J

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lbmv;JLoei;I)V
    .locals 0

    .line 1
    iput p5, p0, Lbmu;->c:I

    iput-object p1, p0, Lbmu;->a:Lbmv;

    iput-wide p2, p0, Lbmu;->b:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lbmv;JLoei;I[B)V
    .locals 0

    .line 2
    iput p5, p0, Lbmu;->c:I

    iput-object p1, p0, Lbmu;->a:Lbmv;

    iput-wide p2, p0, Lbmu;->b:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lbmu;->c:I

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
    check-cast p0, Lbmu;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lbmu;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lbmu;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lbmu;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, Lbmu;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-wide v0, p0, Lbmu;->b:J

    .line 9
    .line 10
    iget-object p0, p0, Lbmu;->a:Lbmv;

    .line 11
    .line 12
    iget-object p0, p0, Lbmv;->a:Lbmc;

    .line 13
    .line 14
    invoke-interface {p0, v0, v1}, Lbmc;->b(J)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Locn;->a:Locn;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-wide v0, p0, Lbmu;->b:J

    .line 24
    .line 25
    iget-object p0, p0, Lbmu;->a:Lbmv;

    .line 26
    .line 27
    iget-object p0, p0, Lbmv;->b:Lbma;

    .line 28
    .line 29
    invoke-interface {p0, v0, v1}, Lbma;->b(J)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Locn;->a:Locn;

    .line 33
    .line 34
    return-object p0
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
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 13

    .line 1
    iget p1, p0, Lbmu;->c:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lbmu;

    .line 6
    .line 7
    iget-object v1, p0, Lbmu;->a:Lbmv;

    .line 8
    .line 9
    iget-wide v2, p0, Lbmu;->b:J

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v0, p1

    .line 14
    move-object v4, p2

    .line 15
    invoke-direct/range {v0 .. v6}, Lbmu;-><init>(Lbmv;JLoei;I[B)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p1, Lbmu;

    .line 20
    .line 21
    iget-object v8, p0, Lbmu;->a:Lbmv;

    .line 22
    .line 23
    iget-wide v9, p0, Lbmu;->b:J

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    move-object v7, p1

    .line 27
    move-object v11, p2

    .line 28
    invoke-direct/range {v7 .. v12}, Lbmu;-><init>(Lbmv;JLoei;I)V

    .line 29
    .line 30
    .line 31
    return-object p1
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
