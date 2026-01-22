.class public final Lbba;
.super Lbaj;
.source "PG"


# instance fields
.field private final d:Lbdl;

.field private final e:Ljava/lang/String;

.field private final f:Z

.field private final g:Lbbh;

.field private h:Lbbh;


# direct methods
.method public constructor <init>(Lazw;Lbdl;Lbdi;)V
    .locals 11

    .line 1
    iget v0, p3, Lbdi;->i:I

    .line 2
    .line 3
    invoke-static {v0}, Lwo;->r(I)Landroid/graphics/Paint$Cap;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    iget v0, p3, Lbdi;->j:I

    .line 8
    .line 9
    invoke-static {v0}, Lwo;->q(I)Landroid/graphics/Paint$Join;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    iget v6, p3, Lbdi;->g:F

    .line 14
    .line 15
    iget-object v7, p3, Lbdi;->e:Lbcl;

    .line 16
    .line 17
    iget-object v8, p3, Lbdi;->f:Lbcj;

    .line 18
    .line 19
    iget-object v9, p3, Lbdi;->c:Ljava/util/List;

    .line 20
    .line 21
    iget-object v10, p3, Lbdi;->b:Lbcj;

    .line 22
    .line 23
    move-object v1, p0

    .line 24
    move-object v2, p1

    .line 25
    move-object v3, p2

    .line 26
    invoke-direct/range {v1 .. v10}, Lbaj;-><init>(Lazw;Lbdl;Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLbcl;Lbcj;Ljava/util/List;Lbcj;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lbba;->d:Lbdl;

    .line 30
    .line 31
    iget-object p1, p3, Lbdi;->a:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p1, p0, Lbba;->e:Ljava/lang/String;

    .line 34
    .line 35
    iget-boolean p1, p3, Lbdi;->h:Z

    .line 36
    .line 37
    iput-boolean p1, p0, Lbba;->f:Z

    .line 38
    .line 39
    iget-object p1, p3, Lbdi;->d:Lbci;

    .line 40
    .line 41
    invoke-virtual {p1}, Lbci;->a()Lbbh;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lbba;->g:Lbbh;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Lbbh;->h(Lbbc;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p1}, Lbdl;->i(Lbbh;)V

    .line 51
    .line 52
    .line 53
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;Lbga;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lbaj;->a(Ljava/lang/Object;Lbga;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lbaa;->b:Ljava/lang/Integer;

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lbba;->g:Lbbh;

    .line 9
    .line 10
    iput-object p2, p0, Lbbh;->d:Lbga;

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v0, Lbaa;->K:Landroid/graphics/ColorFilter;

    .line 14
    .line 15
    if-ne p1, v0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lbba;->h:Lbbh;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lbba;->d:Lbdl;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lbdl;->k(Lbbh;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    new-instance p1, Lbby;

    .line 27
    .line 28
    invoke-direct {p1, p2}, Lbby;-><init>(Lbga;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lbba;->h:Lbbh;

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Lbbh;->h(Lbbc;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lbba;->d:Lbdl;

    .line 37
    .line 38
    iget-object p0, p0, Lbba;->g:Lbbh;

    .line 39
    .line 40
    invoke-virtual {p1, p0}, Lbdl;->i(Lbbh;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final b(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lbba;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lbba;->b:Landroid/graphics/Paint;

    .line 7
    .line 8
    iget-object v1, p0, Lbba;->g:Lbbh;

    .line 9
    .line 10
    check-cast v1, Lbbi;

    .line 11
    .line 12
    invoke-virtual {v1}, Lbbi;->k()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lbba;->h:Lbbh;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lbba;->b:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {v0}, Lbbh;->e()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/graphics/ColorFilter;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lbaj;->b(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lbba;->e:Ljava/lang/String;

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
